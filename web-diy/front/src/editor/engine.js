// Fabric 画布引擎：页面文档 <-> fabric 对象 双向同步
import { fabric } from 'fabric'
import { PAGE_W, PAGE_H, state, currentPage, nextId } from '../store'
import { maskPath, FRAMES, DECORS, patternCanvas } from './assets'

const RES = 2 // 裁剪烘焙分辨率倍数

// ---------- 图片缓存 ----------
const imgCache = new Map()
export function loadImage (src) {
  if (imgCache.has(src)) return imgCache.get(src)
  const p = new Promise((resolve, reject) => {
    const img = new Image()
    img.onload = () => resolve(img)
    img.onerror = reject
    img.src = src
  })
  imgCache.set(src, p)
  return p
}

// SVG 装饰先光栅化为 400x400 PNG，避免 fabric 对 SVG 在缩放下的渲染缺陷
const decorCache = new Map()
function loadDecorPng (assetId) {
  if (decorCache.has(assetId)) return decorCache.get(assetId)
  const d = DECORS.find(x => x.id === assetId)
  if (!d) return Promise.resolve(null)
  const p = new Promise(resolve => {
    const img = new Image()
    img.onload = () => {
      const c = document.createElement('canvas')
      c.width = 400
      c.height = 400
      c.getContext('2d').drawImage(img, 0, 0, 400, 400)
      loadImage(c.toDataURL('image/png')).then(resolve)
    }
    img.onerror = () => resolve(null)
    img.src = 'data:image/svg+xml;utf8,' + encodeURIComponent(d.svg)
  })
  decorCache.set(assetId, p)
  return p
}

// ---------- 裁剪烘焙：把 zoom/rotate/offset 烧进一张槽位比例的图 ----------
export function bakePhoto (o, img) {
  const w = Math.max(2, Math.round(o.w))
  const h = Math.max(2, Math.round(o.h))
  const c = document.createElement('canvas')
  c.width = w * RES
  c.height = h * RES
  const g = c.getContext('2d')
  g.fillStyle = '#ffffff'
  g.fillRect(0, 0, c.width, c.height)
  const rot = ((o.rotate || 0) % 360 + 360) % 360
  const swap = rot === 90 || rot === 270
  const nw = swap ? img.naturalHeight : img.naturalWidth
  const nh = swap ? img.naturalWidth : img.naturalHeight
  const base = o.fit === 'contain' ? Math.min(w / nw, h / nh) : Math.max(w / nw, h / nh)
  const s = base * (o.zoom || 1) * RES
  g.save()
  g.translate(c.width / 2 + (o.dx || 0) * RES, c.height / 2 + (o.dy || 0) * RES)
  g.rotate(rot * Math.PI / 180)
  g.scale(s, s)
  g.drawImage(img, -img.naturalWidth / 2, -img.naturalHeight / 2)
  g.restore()
  return c.toDataURL('image/jpeg', 0.92)
}

// ---------- 蒙版 clipPath（相对对象中心） ----------
function buildClip (maskId, w, h) {
  if (!maskId || maskId === 'rect') return null
  const opt = { originX: 'center', originY: 'center', left: 0, top: 0 }
  if (maskId === 'round') {
    return new fabric.Rect({ ...opt, width: w, height: h, rx: w * 0.08, ry: h * 0.08 })
  }
  if (maskId === 'circle') {
    const r = Math.min(w, h) / 2
    return new fabric.Ellipse({ ...opt, rx: r, ry: r })
  }
  if (maskId === 'ellipse') {
    return new fabric.Ellipse({ ...opt, rx: w / 2, ry: h / 2 })
  }
  const path = maskPath(maskId)
  if (!path) return null
  const p = new fabric.Path(path, { ...opt })
  p.scaleX = w / 100
  p.scaleY = h / 100
  return p
}

// ---------- 边框子对象 ----------
function buildFrame (frameId, w, h) {
  const f = FRAMES.find(x => x.id === frameId)
  if (!f || f.id === 'none') return []
  const out = []
  const rect = (stroke, sw, extra = {}) => new fabric.Rect({
    left: -w / 2 + sw / 2, top: -h / 2 + sw / 2,
    width: w - sw, height: h - sw,
    fill: '', stroke, strokeWidth: sw, ...extra
  })
  if (f.double) {
    out.push(rect(f.color, f.width))
    out.push(rect(f.color, f.width, { left: -w / 2 + 10, top: -h / 2 + 10, width: w - 20, height: h - 20 }))
  } else if (f.dashed) {
    out.push(rect(f.color, f.width, { strokeDashArray: [8, 5] }))
  } else if (f.corner) {
    out.push(rect(f.color, 2))
    const L = Math.min(w, h) * 0.18
    const corner = (cx, cy, sx, sy) => new fabric.Path(
      `M ${cx} ${cy + sy * L} L ${cx} ${cy} L ${cx + sx * L} ${cy}`,
      { stroke: f.color, strokeWidth: 5, fill: '', strokeLineCap: 'round' }
    )
    out.push(corner(-w / 2, -h / 2, 1, 1), corner(w / 2, -h / 2, -1, 1),
      corner(-w / 2, h / 2, 1, -1), corner(w / 2, h / 2, -1, -1))
  } else {
    out.push(rect(f.color, f.width))
  }
  return out
}

// ---------- 竖排文字显示串（列从右到左） ----------
export function verticalDisplay (lines) {
  const cols = lines.slice().reverse()
  const rows = Math.max(...cols.map(c => c.length))
  const out = []
  for (let i = 0; i < rows; i++) {
    out.push(cols.map(c => c[i] || '　').join(''))
  }
  return out.join('\n')
}

// 空槽占位：相机图标 + 「照片」小字；大槽额外保留虚线框
function slotPlaceholder (s) {
  const objs = []
  if (Math.min(s.w, s.h) >= 120) {
    objs.push(new fabric.Rect({
      left: 0, top: 0, width: s.w, height: s.h,
      fill: 'rgba(0,0,0,0.03)', stroke: '#bbbbbb', strokeWidth: 1.5,
      strokeDashArray: [7, 5]
    }))
  }
  const k = Math.max(0.6, Math.min(s.w, s.h) / 46)
  const cx = s.w / 2
  const cy = s.h / 2
  objs.push(new fabric.Rect({ left: cx - 15 * k, top: cy - 10 * k, width: 30 * k, height: 20 * k, rx: 3 * k, ry: 3 * k, fill: '#8a8a8a' }))
  objs.push(new fabric.Rect({ left: cx - 5 * k, top: cy - 14 * k, width: 10 * k, height: 5 * k, rx: 1.5 * k, ry: 1.5 * k, fill: '#8a8a8a' }))
  objs.push(new fabric.Ellipse({ left: cx, top: cy, rx: 6.5 * k, ry: 6.5 * k, fill: '#e8e8e8', originX: 'center', originY: 'center' }))
  objs.push(new fabric.Ellipse({ left: cx, top: cy, rx: 3.5 * k, ry: 3.5 * k, fill: '#8a8a8a', originX: 'center', originY: 'center' }))
  objs.push(new fabric.Text('照片', {
    left: cx, top: cy + 12 * k, fontSize: 9 * k, fill: '#999999',
    originX: 'center', originY: 'top', fontFamily: '"Microsoft YaHei", sans-serif'
  }))
  return new fabric.Group(objs, {
    left: s.x, top: s.y, originX: 'left', originY: 'top',
    selectable: false, evented: false
  })
}

// doc 级蒙版（数字轮廓）：absolutePositioned 使裁剪固定在页面坐标，不随对象移动
function maskClip (img) {
  return new fabric.Image(img, {
    left: 0, top: 0, absolutePositioned: true, selectable: false, evented: false
  })
}

const SELECT_STYLE = {
  borderColor: '#e64545',
  cornerColor: '#e64545',
  cornerStrokeColor: '#e64545',
  cornerSize: 8,
  transparentCorners: false,
  borderScaleFactor: 1.5,
  padding: 2
}

class Engine {
  constructor () {
    this.canvas = null
    this.zoom = 1
    this.onSelect = null
    this.onModified = null
    this._renderToken = 0
  }

  init (el) {
    this.canvas = new fabric.Canvas(el, {
      preserveObjectStacking: true,
      selection: false,
      stopContextMenu: true,
      fireRightClick: true
    })
    this.canvas.on('selection:created', e => this._sel(e))
    this.canvas.on('selection:updated', e => this._sel(e))
    this.canvas.on('selection:cleared', () => {
      state.selectedId = null
      this.onSelect && this.onSelect(null)
    })
    this.canvas.on('object:modified', e => {
      const t = e.target
      if (!t || !t.diyId) return
      this.writeBack(t)
      this.onModified && this.onModified(t.diyId)
    })
    this.canvas.on('text:changed', e => {
      const t = e.target
      if (t && t.diyId && t.diyKind === 'text' && !t.diyVertical) {
        const o = this.findObj(t.diyId)
        if (o) o.text = t.text
      }
    })
  }

  _sel (e) {
    const t = e.selected && e.selected[0]
    state.selectedId = t ? t.diyId : null
    this.onSelect && this.onSelect(t || null)
  }

  findObj (id) {
    return currentPage().objects.find(o => o.id === id)
  }

  // 画布尺寸自适应工作区
  fit (availW, availH) {
    if (!this.canvas) return
    const z = Math.min((availW - 60) / PAGE_W, (availH - 60) / PAGE_H, 1.2)
    this.zoom = Math.max(0.2, z)
    this.canvas.setZoom(this.zoom)
    this.canvas.setDimensions({ width: PAGE_W * this.zoom, height: PAGE_H * this.zoom })
    this.canvas.requestRenderAll()
  }

  // fabric 对象 -> 文档
  writeBack (t) {
    const o = this.findObj(t.diyId)
    if (!o) return
    if (o.kind === 'photo') {
      o.x = t.left
      o.y = t.top
      o.w = t.width * t.scaleX
      o.h = t.height * t.scaleY
      o.angle = t.angle || 0
      t.scaleX = 1
      t.scaleY = 1
      t.width = o.w
      t.height = o.h
    } else if (o.kind === 'decor') {
      o.x = t.left
      o.y = t.top
      o.w = t.width * t.scaleX
      o.h = t.height * t.scaleY
      o.angle = t.angle || 0
    } else if (o.kind === 'text') {
      o.x = t.left
      o.y = t.top
      o.angle = t.angle || 0
      if (!o.vertical) {
        o.fontSize = Math.round(t.fontSize * t.scaleX)
        t.scaleX = 1
        t.scaleY = 1
      } else {
        // 竖排缩放等效改字号，宽度下次渲染时按字号重算
        o.fontSize = Math.max(8, Math.round(t.fontSize * t.scaleX))
        t.scaleX = 1
        t.scaleY = 1
      }
    }
  }

  // ---------- 整页渲染 ----------
  // target 传入时为离屏渲染（缩略图/导出），不占用主画布与渲染令牌
  // opts.hidePlaceholder：导出成品图时隐藏空槽相机占位（仅编辑引导，不属于设计内容）
  async render (doc, target, opts = {}) {
    const canvas = target || this.canvas
    if (!canvas) return
    const isMain = !target
    const token = isMain ? ++this._renderToken : 0
    canvas.clear()
    canvas.backgroundColor = '#ffffff'

    // 背景
    const bg = doc.bg || { type: 'color', value: '#ffffff' }
    let bgFill = bg.value || '#ffffff'
    if (bg.type === 'pattern') {
      bgFill = new fabric.Pattern({
        source: patternCanvas(bg.pattern, bg.base, bg.dot),
        repeat: 'repeat'
      })
    }
    canvas.add(new fabric.Rect({
      left: 0, top: 0, width: PAGE_W, height: PAGE_H,
      fill: bgFill, selectable: false, evented: false
    }))

    // 固定背景图（如数字轮廓）：先于空槽占位绘制；top:true 的描边图最后绘制压在照片之上
    const imageAll = doc.objects.filter(o => o.kind === 'image')
    const bottomObjs = await Promise.all(imageAll.filter(o => !o.top).map(o => this._imageObj(o)))
    if (isMain && token !== this._renderToken) return
    bottomObjs.filter(Boolean).forEach(ob => canvas.add(ob))

    // 空槽占位：相机图标 + 照片小字（大槽保留虚线框）；数字模板沿轮廓裁剪
    if (!opts.hidePlaceholder) {
      const filled = new Set(doc.objects.filter(o => o.kind === 'photo' && o.slotIndex != null).map(o => o.slotIndex))
      const maskImg = doc.digitMask ? await loadImage(doc.digitMask) : null
      if (isMain && token !== this._renderToken) return
      doc.slots.forEach((s, i) => {
        if (filled.has(i)) return
        const ph = slotPlaceholder(s)
        if (maskImg) ph.clipPath = maskClip(maskImg)
        canvas.add(ph)
      })
    }

    // 对象（异步加载图片）
    const jobs = doc.objects.filter(o => o.kind !== 'image').map(async o => {
      if (o.kind === 'photo') return this._photoObj(o, doc)
      if (o.kind === 'decor') return this._decorObj(o)
      return this._textObj(o)
    })
    const objs = await Promise.all(jobs)
    if (isMain && token !== this._renderToken) return
    objs.filter(Boolean).forEach(ob => canvas.add(ob))
    const topObjs = await Promise.all(imageAll.filter(o => o.top).map(o => this._imageObj(o)))
    if (isMain && token !== this._renderToken) return
    topObjs.filter(Boolean).forEach(ob => canvas.add(ob))
    canvas.requestRenderAll()
  }

  async _photoObj (o, doc) {
    const img = await loadImage(o.src)
    const baked = bakePhoto(o, img)
    const bImg = await loadImage(baked)
    // 注意：fabric.Image 的 width/height 是源图裁切矩形，不能传槽位尺寸；
    // 显示尺寸只靠 scaleX/scaleY 缩放烘焙图
    const photoChild = new fabric.Image(bImg, {
      left: -o.w / 2, top: -o.h / 2, originX: 'left', originY: 'top'
    })
    photoChild.scaleX = o.w / bImg.naturalWidth
    photoChild.scaleY = o.h / bImg.naturalHeight
    // 蒙版只作用于照片子对象，边框保持在蒙版之外不被裁切；
    // clipPath 会随子对象 scaleX/scaleY 缩放，需反向补偿烘焙分辨率倍数
    const maskId = o.maskId || doc.mask
    const clip = buildClip(maskId, o.w / photoChild.scaleX, o.h / photoChild.scaleY)
    if (clip) photoChild.clipPath = clip
    const children = [photoChild, ...buildFrame(o.frameId || doc.frame, o.w, o.h)]
    const group = new fabric.Group(children, {
      left: o.x, top: o.y, originX: 'left', originY: 'top',
      angle: o.angle || 0, ...SELECT_STYLE
    })
    group.diyId = o.id
    group.diyKind = 'photo'
    // 数字模板：照片马赛克沿数字轮廓裁剪，边界槽不露出笔画外
    if (doc.digitMask) {
      const m = await loadImage(doc.digitMask)
      group.clipPath = maskClip(m)
    }
    return group
  }

  async _imageObj (o) {
    const img = await loadImage(o.src)
    const ob = new fabric.Image(img, {
      left: o.x, top: o.y, originX: 'left', originY: 'top',
      selectable: false, evented: false
    })
    ob.scaleX = o.w / img.naturalWidth
    ob.scaleY = o.h / img.naturalHeight
    return ob
  }

  async _decorObj (o) {
    const img = await loadDecorPng(o.assetId)
    if (!img) return null
    const ob = new fabric.Image(img, {
      left: o.x, top: o.y, originX: 'left', originY: 'top',
      angle: o.angle || 0, ...SELECT_STYLE
    })
    ob.scaleX = o.w / img.naturalWidth
    ob.scaleY = o.h / img.naturalHeight
    ob.diyId = o.id
    ob.diyKind = 'decor'
    return ob
  }

  _textObj (o) {
    const display = o.vertical ? verticalDisplay(o.text.split('\n')) : o.text
    // 竖排：宽度 = 列数 x 字号，Textbox 必须有显式宽度否则零尺寸
    const cols = o.text.split('\n').length
    const width = o.vertical
      ? cols * (o.fontSize || 24) + 8
      : (o.w || PAGE_W * 0.6)
    const ob = new fabric.Textbox(display, {
      left: o.x, top: o.y, originX: 'left', originY: 'top',
      width,
      fontSize: o.fontSize || 24,
      fill: o.color || '#222222',
      fontFamily: o.fontFamily || '"Microsoft YaHei", sans-serif',
      fontWeight: o.bold ? 'bold' : 'normal',
      stroke: o.stroke || null,
      strokeWidth: o.stroke ? 1.5 : 0,
      angle: o.angle || 0,
      editable: !o.vertical,
      textAlign: o.align || (o.vertical ? 'center' : 'left'),
      lineHeight: 1.15,
      charSpacing: o.vertical ? 0 : 20,
      ...SELECT_STYLE
    })
    ob.diyId = o.id
    ob.diyKind = 'text'
    ob.diyVertical = !!o.vertical
    return ob
  }

  // ---------- 缩略图 ----------
  async thumb (doc, width = 96) {
    const staticCanvas = new fabric.StaticCanvas(null, {
      width: PAGE_W, height: PAGE_H, backgroundColor: '#fff'
    })
    await this.render(doc, staticCanvas)
    const url = staticCanvas.toDataURL({ format: 'jpeg', quality: 0.8, multiplier: width / PAGE_W })
    staticCanvas.dispose()
    return url
  }

  // ---------- 成品 PNG 导出 ----------
  // multiplier=2 与照片烘焙分辨率 RES 一致，导出即照片原生清晰度
  async exportPng (doc, multiplier = 2) {
    const staticCanvas = new fabric.StaticCanvas(null, {
      width: PAGE_W, height: PAGE_H, backgroundColor: '#fff'
    })
    await this.render(doc, staticCanvas, { hidePlaceholder: true })
    const url = staticCanvas.toDataURL({ format: 'png', multiplier })
    staticCanvas.dispose()
    return url
  }

  dispose () {
    if (this.canvas) this.canvas.dispose()
    this.canvas = null
  }
}

export const engine = new Engine()

// 触发浏览器下载：dataURL 转 Blob objectURL，避免 Chrome 对 data: URL 下载报不安全警告
export function downloadDataUrl (url, filename) {
  const mime = url.slice(5, url.indexOf(';'))
  const bin = atob(url.split(',')[1])
  const arr = new Uint8Array(bin.length)
  for (let i = 0; i < bin.length; i++) arr[i] = bin.charCodeAt(i)
  const objUrl = URL.createObjectURL(new Blob([arr], { type: mime }))
  const a = document.createElement('a')
  a.href = objUrl
  a.download = filename
  document.body.appendChild(a)
  a.click()
  document.body.removeChild(a)
  setTimeout(() => URL.revokeObjectURL(objUrl), 1000)
}

// ---------- 文档级操作 ----------
export function addPhotoObj (doc, photo, slotIndex) {
  let box
  if (slotIndex != null && doc.slots[slotIndex]) {
    box = { ...doc.slots[slotIndex] }
  } else {
    const w = PAGE_W * 0.5
    const h = w * photo.h / photo.w
    box = { x: (PAGE_W - w) / 2, y: (PAGE_H - h) / 2, w, h: Math.min(h, PAGE_H * 0.6) }
  }
  const o = {
    id: nextId('pho'), kind: 'photo', photoId: photo.id, src: photo.src,
    slotIndex: slotIndex != null ? slotIndex : null,
    x: box.x, y: box.y, w: box.w, h: box.h,
    fit: 'cover', zoom: 1, rotate: 0, dx: 0, dy: 0, angle: 0,
    maskId: null, frameId: null
  }
  doc.objects.push(o)
  return o
}

export function smartLayout (doc, photos) {
  const filled = new Set(doc.objects.filter(o => o.kind === 'photo' && o.slotIndex != null).map(o => o.slotIndex))
  const empty = doc.slots.map((s, i) => ({ s, i })).filter(x => !filled.has(x.i))
  let pool = photos.slice()
  let n = 0
  empty.forEach(({ s, i }) => {
    // 照片不够时循环复用，保证马赛克每个缝隙都填满
    if (!pool.length) {
      if (!photos.length) return
      pool = photos.slice()
    }
    const wantH = s.w >= s.h
    let idx = pool.findIndex(p => (p.orient === 'h') === wantH)
    if (idx < 0) idx = 0
    const photo = pool.splice(idx, 1)[0]
    addPhotoObj(doc, photo, i)
    n++
  })
  return n
}

export function fitAll (doc) {
  doc.objects.forEach(o => {
    if (o.kind !== 'photo') return
    o.fit = 'contain'
    o.zoom = 1
    o.dx = 0
    o.dy = 0
    o.rotate = 0
  })
}
