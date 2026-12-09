// 模板库：分类 + 版式（槽位/文字/装饰均为程序化原创定义）
import { PAGE_W, PAGE_H, nextId } from '../store'

export const CATEGORIES = [
  '2寸16张', '成长记录', '母亲节', '父亲节', '周年纪念', '毕业纪念',
  '宝宝手足印', '宝宝手足印-横', '宝宝手足印-竖', '宝宝-横', '亲子家庭',
  '文字-情侣', '考试-励志', '文字-闺蜜', '文字-好运', 'Love-520',
  '爱心-横版', '生日-横版', '剪影-横版', '地图-横版', '宫格-横版',
  '爱心-竖版', '生日-竖版', '宫格-竖版', '贴纸风格', '电影海报', '纯照片',
  '教师节', '圣诞节', '新年快乐', '宠物', '奖状',
  '0-9', '10-29', '30-49', '50-79', '80-100', '数字-其他'
]

const M = 40 // 页边距

// 槽位工厂：x/y/w/h 均为逻辑像素
const slot = (x, y, w, h) => ({ x, y, w, h })

// 均分网格槽位
function grid (cols, rows, gap = 16, top = M, bottom = M) {
  const w = (PAGE_W - M * 2 - gap * (cols - 1)) / cols
  const h = (PAGE_H - top - bottom - gap * (rows - 1)) / rows
  const out = []
  for (let r = 0; r < rows; r++) {
    for (let c = 0; c < cols; c++) {
      out.push(slot(M + c * (w + gap), top + r * (h + gap), w, h))
    }
  }
  return out
}

const txt = (text, x, y, fontSize, color, extra = {}) => ({
  kind: 'text', text, x, y, fontSize, color,
  fontFamily: 'KaiTi, STKaiti, serif', vertical: false, ...extra
})

// 每个分类的版式生成器：返回 { slots, texts, decors, bg }
function layoutFor (cat, variant) {
  const W = PAGE_W
  const H = PAGE_H
  switch (cat) {
    case '2寸16张':
      return { slots: grid(4, 4, 10), texts: [], decors: [] }
    case '宫格-横版':
      return { slots: grid(3, 2, 14), texts: [], decors: [] }
    case '宫格-竖版':
      return { slots: grid(2, 3, 14), texts: [], decors: [] }
    case '纯照片':
      return variant === 0
        ? { slots: [slot(M, M, W - M * 2, H - M * 2)], texts: [], decors: [] }
        : { slots: [slot(M, M, W - M * 2, (H - M * 2) * 0.62), slot(M, M + (H - M * 2) * 0.62 + 14, (W - M * 2 - 14) / 2, (H - M * 2) * 0.38 - 14), slot(M + (W - M * 2 - 14) / 2 + 14, M + (H - M * 2) * 0.62 + 14, (W - M * 2 - 14) / 2, (H - M * 2) * 0.38 - 14)], texts: [], decors: [] }
    case '爱心-横版':
    case '爱心-竖版':
      return {
        slots: [slot(W * 0.2, H * 0.16, W * 0.6, H * 0.5)],
        texts: [txt('爱', W * 0.46, H * 0.74, 60, '#c8322b', { bold: true })],
        decors: [{ assetId: 'heart', x: W * 0.1, y: H * 0.1, w: 60, h: 60 }, { assetId: 'heart', x: W * 0.78, y: H * 0.62, w: 46, h: 46 }],
        mask: 'heart'
      }
    case '母亲节':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.55)],
        texts: [txt('母爱如水', W * 0.3, H * 0.66, 46, '#c86a80', { bold: true }), txt('感谢您陪我长大', W * 0.32, H * 0.76, 22, '#888888')],
        decors: [{ assetId: 'flower', x: W * 0.72, y: H * 0.64, w: 90, h: 90 }]
      }
    case '父亲节':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.55)],
        texts: [txt('父爱如山', W * 0.3, H * 0.66, 46, '#2b3a67', { bold: true }), txt('您是我的超级英雄', W * 0.3, H * 0.76, 22, '#888888')],
        decors: [{ assetId: 'crown', x: W * 0.72, y: H * 0.64, w: 80, h: 80 }]
      }
    case '周年纪念':
      return {
        slots: [slot(M, M, (W - M * 2 - 14) / 2, H * 0.5), slot(M + (W - M * 2 - 14) / 2 + 14, M, (W - M * 2 - 14) / 2, H * 0.5)],
        texts: [txt('我们的故事', W * 0.28, H * 0.62, 40, '#c9a86a', { bold: true }), txt('始于初见 止于终老', W * 0.3, H * 0.72, 22, '#888888')],
        decors: [{ assetId: 'ribbon', x: W * 0.42, y: H * 0.8, w: 90, h: 90 }]
      }
    case '毕业纪念':
      return {
        slots: grid(2, 2, 14, M, H * 0.24),
        texts: [txt('青春不散场', W * 0.26, H * 0.8, 42, '#2196f3', { bold: true })],
        decors: [{ assetId: 'sun', x: W * 0.76, y: H * 0.78, w: 70, h: 70 }]
      }
    case '成长记录':
    case '宝宝-横':
    case '亲子家庭':
      return {
        slots: [slot(M, M, W * 0.55, H * 0.42), slot(M + W * 0.55 + 12, M, W - M * 2 - W * 0.55 - 12, H * 0.42), slot(M, M + H * 0.42 + 12, W - M * 2, H * 0.3)],
        texts: [txt('慢慢长大', W * 0.34, H * 0.8, 36, '#f2a0b5', { bold: true })],
        decors: [{ assetId: 'balloon', x: W * 0.74, y: H * 0.76, w: 70, h: 90 }, { assetId: 'cloud', x: W * 0.1, y: H * 0.78, w: 80, h: 60 }]
      }
    case '宝宝手足印':
    case '宝宝手足印-横':
    case '宝宝手足印-竖':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.5)],
        texts: [txt('小手小脚 大世界', W * 0.24, H * 0.62, 34, '#8fbf7f', { bold: true }), txt('出生纪念', W * 0.4, H * 0.72, 22, '#888888')],
        decors: [{ assetId: 'star', x: 0, y: 0, w: 0, h: 0 }].filter(d => d.w)
      }
    case '文字-情侣':
    case 'Love-520':
      return {
        slots: [slot(W * 0.25, H * 0.1, W * 0.5, H * 0.42)],
        texts: [txt('LOVE', W * 0.32, H * 0.6, 64, '#e64545', { bold: true, fontFamily: 'Arial, sans-serif' }), txt('余生请多指教', W * 0.3, H * 0.74, 26, '#c86a80')],
        decors: [{ assetId: 'heart', x: W * 0.14, y: H * 0.58, w: 50, h: 50 }, { assetId: 'heart', x: W * 0.74, y: H * 0.58, w: 50, h: 50 }],
        mask: 'heart'
      }
    case '文字-闺蜜':
      return {
        slots: grid(2, 1, 14, M, H * 0.4),
        texts: [txt('时光不老 我们不散', W * 0.18, H * 0.68, 34, '#8e44ad', { bold: true })],
        decors: [{ assetId: 'flower', x: W * 0.42, y: H * 0.78, w: 80, h: 80 }]
      }
    case '文字-好运':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.52)],
        texts: [txt('好运连连', W * 0.28, H * 0.64, 52, '#c8322b', { bold: true }), txt('心想事成 万事如意', W * 0.28, H * 0.76, 24, '#c9a86a')],
        decors: [{ assetId: 'stamp', x: W * 0.76, y: H * 0.8, w: 60, h: 60 }]
      }
    case '考试-励志':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.5)],
        texts: [txt('金榜题名', W * 0.28, H * 0.62, 52, '#c8322b', { bold: true }), txt('全力以赴 未来可期', W * 0.28, H * 0.74, 24, '#2b3a67')],
        decors: [{ assetId: 'sun', x: W * 0.74, y: H * 0.6, w: 70, h: 70 }]
      }
    case '生日-横版':
    case '生日-竖版':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.55)],
        texts: [txt('生日快乐', W * 0.28, H * 0.66, 50, '#f2a0b5', { bold: true, stroke: '#c86a80' }), txt('HAPPY BIRTHDAY', W * 0.26, H * 0.78, 22, '#c9a86a', { fontFamily: 'Arial, sans-serif' })],
        decors: [{ assetId: 'balloon', x: W * 0.08, y: H * 0.62, w: 60, h: 80 }, { assetId: 'crown', x: W * 0.78, y: H * 0.62, w: 70, h: 70 }]
      }
    case '剪影-横版':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.6)],
        texts: [txt('光影之间', W * 0.34, H * 0.72, 40, '#222222', { bold: true })],
        decors: [], bg: { type: 'color', value: '#f2f2f2' }, mask: 'arch'
      }
    case '地图-横版':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.6)],
        texts: [txt('走过的路 都是风景', W * 0.2, H * 0.72, 32, '#2b3a67', { bold: true })],
        decors: [{ assetId: 'wave', x: W * 0.3, y: H * 0.82, w: 240, h: 60 }]
      }
    case '贴纸风格':
      return {
        slots: grid(2, 2, 20),
        texts: [],
        decors: [{ assetId: 'flower', x: W * 0.44, y: H * 0.44, w: 70, h: 70 }, { assetId: 'star', x: 0, y: 0, w: 0, h: 0 }].filter(d => d.w),
        mask: 'round'
      }
    case '电影海报':
      return {
        slots: [slot(0, 0, W, H * 0.72)],
        texts: [txt('我们的电影', W * 0.26, H * 0.78, 44, '#ffffff', { bold: true }), txt('DIRECTED BY LOVE', W * 0.28, H * 0.88, 18, '#c9a86a', { fontFamily: 'Arial, sans-serif' })],
        decors: [], bg: { type: 'color', value: '#1a1a1a' }
      }
    case '教师节':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.5)],
        texts: [txt('师恩难忘', W * 0.28, H * 0.62, 50, '#6a9955', { bold: true }), txt('桃李满天下', W * 0.34, H * 0.74, 24, '#888888')],
        decors: [{ assetId: 'leaf', x: W * 0.74, y: H * 0.6, w: 80, h: 90 }]
      }
    case '圣诞节':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.55)],
        texts: [txt('Merry Christmas', W * 0.16, H * 0.66, 36, '#c8322b', { bold: true, fontFamily: 'Arial, sans-serif' })],
        decors: [{ assetId: 'star', x: 0, y: 0, w: 0, h: 0 }].filter(d => d.w),
        bg: { type: 'pattern', pattern: 'stars', base: '#2b3a67', dot: '#f5d76e' }
      }
    case '新年快乐':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.52)],
        texts: [txt('新年快乐', W * 0.28, H * 0.64, 54, '#c8322b', { bold: true }), txt('岁岁常欢愉 年年皆胜意', W * 0.22, H * 0.76, 22, '#c9a86a')],
        decors: [{ assetId: 'stamp', x: W * 0.78, y: H * 0.8, w: 60, h: 60 }],
        bg: { type: 'color', value: '#faf5ea' }
      }
    case '宠物':
      return {
        slots: [slot(M, M, W - M * 2, H * 0.55)],
        texts: [txt('我家的小可爱', W * 0.26, H * 0.66, 38, '#c9a86a', { bold: true })],
        decors: [{ assetId: 'heart', x: W * 0.76, y: H * 0.64, w: 56, h: 56 }],
        mask: 'circle'
      }
    case '奖状':
      return {
        slots: [slot(W * 0.3, H * 0.12, W * 0.4, H * 0.3)],
        texts: [txt('奖 状', W * 0.4, H * 0.5, 56, '#c8322b', { bold: true }), txt('表现优异 特发此证', W * 0.28, H * 0.64, 24, '#222222')],
        decors: [{ assetId: 'corner', x: M * 0.5, y: M * 0.5, w: 80, h: 80 }, { assetId: 'corner', x: W - M * 0.5 - 80, y: H - M * 0.5 - 80, w: 80, h: 80, angle: 180 }],
        bg: { type: 'color', value: '#faf5ea' }, frame: 'double'
      }
    default:
      // 数字类：0-9 / 10-29 / ... 用大数字 + 照片槽
      return {
        slots: [slot(M, H * 0.3, W - M * 2, H * 0.5)],
        texts: [txt(cat === '数字-其他' ? '纪念数字' : cat.split('-')[0], W * 0.3, H * 0.08, 72, '#c9a86a', { bold: true, fontFamily: 'Arial, sans-serif' })],
        decors: []
      }
  }
}

// ---------- 数字轮廓模板（周年纪念 1~12） ----------
const CN = ['一', '二', '三', '四', '五', '六', '七', '八', '九', '十', '十一', '十二']

// 可复现随机数：同一数字每次生成的槽位布局一致
function mulberry (a) {
  return function () {
    a |= 0; a = a + 0x6D2B79F5 | 0
    let t = Math.imul(a ^ a >>> 15, 1 | a)
    t = t + Math.imul(t ^ t >>> 7, 61 | t) ^ t
    return ((t ^ t >>> 14) >>> 0) / 4294967296
  }
}

const digitCache = {}
// 绘制灰色胖体数字位图：复刻参考站体态（宽高比≈0.65~0.74、笔画肥厚）——
// Segoe UI Black 自然比例最接近，双向独立缩放 fit 到胖盒（单 340×500 / 双 396×430）；
// 先量墨迹包围盒再平移居中；槽位行密铺填满笔画，边界槽由 doc 级蒙版沿轮廓裁剪
const DIGIT_FONT = '900 880px "Segoe UI Black", "Arial Black", Arial, sans-serif'
function digitArt (n) {
  if (digitCache[n]) return digitCache[n]
  const c = document.createElement('canvas')
  c.width = PAGE_W
  c.height = PAGE_H
  const g = c.getContext('2d', { willReadFrequently: true })
  // 先以自然比例在大试绘布上量墨迹原始宽高（双数字 880px 超页宽，小布会量到裁切后的假宽度）
  const pc = document.createElement('canvas')
  pc.width = 2000
  pc.height = 1200
  const pg = pc.getContext('2d', { willReadFrequently: true })
  pg.font = DIGIT_FONT
  pg.textAlign = 'center'
  pg.textBaseline = 'middle'
  pg.fillStyle = '#c9c9c9'
  pg.fillText(String(n), 1000, 600)
  const pre = (() => {
    const d = pg.getImageData(0, 0, 2000, 1200).data
    let minX = 2000, maxX = 0, minY = 1200, maxY = 0
    for (let y = 0; y < 1200; y++) {
      for (let x = 0; x < 2000; x++) {
        if (d[(y * 2000 + x) * 4 + 3] > 128) {
          if (x < minX) minX = x
          if (x > maxX) maxX = x
          if (y < minY) minY = y
          if (y > maxY) maxY = y
        }
      }
    }
    return { w: maxX - minX + 1, h: maxY - minY + 1 }
  })()
  const small = n >= 10
  const boxW = small ? 396 : 340
  const boxH = small ? 430 : 500
  const sx = Math.min(1.35, boxW / pre.w)
  const sy = boxH / pre.h
  const draw = (tx, ty, stroke) => {
    g.save()
    g.font = DIGIT_FONT
    g.textAlign = 'center'
    g.textBaseline = 'middle'
    g.translate(tx, ty)
    g.scale(sx, sy)
    if (stroke) {
      g.strokeStyle = '#d9b36a'
      g.lineWidth = 4 / sx
      g.strokeText(String(n), 0, 0)
    } else {
      g.fillStyle = '#c9c9c9'
      g.fillText(String(n), 0, 0)
    }
    g.restore()
  }
  const scan = () => {
    const data = g.getImageData(0, 0, PAGE_W, PAGE_H).data
    let minX = PAGE_W, maxX = 0, minY = PAGE_H, maxY = 0, area = 0
    for (let y = 0; y < PAGE_H; y++) {
      for (let x = 0; x < PAGE_W; x++) {
        if (data[(y * PAGE_W + x) * 4 + 3] > 128) {
          area++
          if (x < minX) minX = x
          if (x > maxX) maxX = x
          if (y < minY) minY = y
          if (y > maxY) maxY = y
        }
      }
    }
    return { minX, maxX, minY, maxY, area, data }
  }
  draw(215, 385, false)
  let box = scan()
  // 墨迹中心迭代对齐到数字区中心（215, PAGE_H/2），消除字体基线/光栅化带来的偏移
  let tx = 215, ty = 385
  for (let pass = 0; pass < 3; pass++) {
    tx += 215 - (box.minX + box.maxX) / 2
    ty += PAGE_H / 2 - (box.minY + box.maxY) / 2
    g.clearRect(0, 0, PAGE_W, PAGE_H)
    draw(tx, ty, false)
    box = scan()
  }
  const inside = (x, y) => {
    const xi = Math.round(x)
    const yi = Math.round(y)
    if (xi < 0 || yi < 0 || xi >= PAGE_W || yi >= PAGE_H) return false
    return box.data[(yi * PAGE_W + xi) * 4 + 3] > 128
  }
  const src = c.toDataURL('image/png')
  // 顶层金色描边：照片马赛克之外的轮廓线
  const oc = document.createElement('canvas')
  oc.width = PAGE_W
  oc.height = PAGE_H
  const og = oc.getContext('2d')
  og.save()
  og.font = DIGIT_FONT
  og.textAlign = 'center'
  og.textBaseline = 'middle'
  og.translate(tx, ty)
  og.scale(sx, sy)
  og.strokeStyle = '#d9b36a'
  og.lineWidth = 4 / sx
  og.strokeText(String(n), 0, 0)
  og.restore()
  const outline = oc.toDataURL('image/png')
  // 行密铺：行高固定，行内横/竖版单元格无缝拼接，覆盖率达标即入槽；
  // 迭代调整单元格面积使槽位数精确等于 want（单数字 16 张填满，人像够大）
  const rndSeed = n * 7919 + 13
  const want = small ? 20 : 16
  const overlap = (x, y, w, h) => {
    let hit = 0
    for (let iy = 0; iy < 5; iy++) {
      for (let ix = 0; ix < 5; ix++) {
        if (inside(x + w * (ix + 0.5) / 5, y + h * (iy + 0.5) / 5)) hit++
      }
    }
    return hit / 25
  }
  const tile = (cw, ch) => {
    const rnd = mulberry(rndSeed)
    const out = []
    for (let y = box.minY; y < box.maxY; y += ch) {
      let x = box.minX - rnd() * cw * 0.6
      while (x < box.maxX) {
        const w = rnd() < 0.38 ? cw * 0.62 : cw
        if (overlap(x, y, w, ch) >= 0.15) {
          out.push({ x: Math.round(x), y: Math.round(y), w: Math.round(w), h: Math.round(ch) })
        }
        x += w
      }
    }
    return out
  }
  let cellArea = box.area / want
  let cw = Math.sqrt(cellArea * 1.28)
  let slots = tile(cw, cw / 1.28)
  // 阻尼迭代收敛槽位数到精确 want（避免 15/17 振荡不命中 16）
  for (let attempt = 0; attempt < 10 && slots.length !== want; attempt++) {
    cellArea *= 1 + (slots.length - want) / want * 0.6
    cw = Math.sqrt(cellArea * 1.28)
    slots = tile(cw, cw / 1.28)
  }
  // 微调步长兜底：阻尼迭代后仍差 1 槽时试小步长取更近者
  for (const f of [1.02, 1.04, 1.06, 1.08, 1.1, 1.12, 0.98, 0.96, 0.94, 0.92, 0.9]) {
    if (slots.length === want) break
    const ca = cellArea * f
    const w2 = Math.sqrt(ca * 1.28)
    const s2 = tile(w2, w2 / 1.28)
    if (Math.abs(s2.length - want) < Math.abs(slots.length - want)) {
      cellArea = ca
      cw = w2
      slots = s2
    }
  }
  const art = { src, outline, slots }
  digitCache[n] = art
  return art
}

// 数字版式：左侧数字轮廓 + 内部散槽，右侧纪念日文案列（文案原创）
function digitLayout (n) {
  const art = digitArt(n)
  const col = (text, y, fontSize, extra = {}) => txt(text, 415, y, fontSize, '#333333', { w: 180, align: 'center', ...extra })
  return {
    slots: art.slots,
    images: [
      { src: art.src, x: 0, y: 0, w: PAGE_W, h: PAGE_H },
      { src: art.outline, x: 0, y: 0, w: PAGE_W, h: PAGE_H, top: true }
    ],
    digitMask: art.src,
    texts: [
      col(CN[n - 1] + '周年纪念日', 60, 28, { bold: true, color: '#1a1a1a' }),
      col('牵手走过第' + n + '年\n粗茶淡饭也香甜\n平平淡淡亦浪漫', 150, 16),
      col('愿往后的日子\n温柔且坚定', 268, 16),
      col('慢慢走 慢慢爱\n把日子过成诗\n最初的心不变\n最远的路一起', 452, 16)
    ],
    decors: [
      { assetId: 'crown', x: 330, y: 96, w: 62, h: 62, angle: 18 },
      { assetId: 'heart', x: 488, y: 104, w: 34, h: 34 },
      { assetId: 'frame-line', x: 435, y: 232, w: 140, h: 26 },
      { assetId: 'couple', x: 448, y: 330, w: 110, h: 110 },
      { assetId: 'heart', x: 416, y: 470, w: 20, h: 20 },
      { assetId: 'heart', x: 560, y: 452, w: 26, h: 26, angle: -12 },
      { assetId: 'heart', x: 420, y: 500, w: 16, h: 16 }
    ]
  }
}

// 生成全部模板：周年纪念为 12 个数字模板，其余每分类 2 个变体
export const TEMPLATES = []
CATEGORIES.forEach((cat, ci) => {
  if (cat === '周年纪念') {
    for (let n = 1; n <= 12; n++) {
      const lay = digitLayout(n)
      TEMPLATES.push({
        id: 'tpl_' + ci + '_' + n,
        name: CN[n - 1] + '周年',
        cat,
        bg: { type: 'color', value: '#ffffff' },
        slots: lay.slots,
        texts: lay.texts,
        decors: lay.decors,
        images: lay.images,
        digitMask: lay.digitMask || null,
        mask: null,
        frame: null
      })
    }
    return
  }
  for (let v = 0; v < 2; v++) {
    const lay = layoutFor(cat, v)
    TEMPLATES.push({
      id: 'tpl_' + ci + '_' + v,
      name: cat + (v === 0 ? ' A' : ' B'),
      cat,
      bg: lay.bg || { type: 'color', value: '#ffffff' },
      slots: lay.slots,
      texts: lay.texts,
      decors: lay.decors,
      images: lay.images || [],
      mask: lay.mask || null,
      frame: lay.frame || null
    })
  }
})

// 首次进入的默认页：左侧竖版照片槽 + 右侧竖排书法字 + 落款 + 印章
export function defaultPage () {
  return {
    id: nextId('page'),
    bg: { type: 'color', value: '#ffffff' },
    slots: [{ x: 40, y: 40, w: 300, h: 380 }],
    objects: [
      { id: nextId('tx'), kind: 'text', text: '幸福安康\n笑口常开', x: 390, y: 60, fontSize: 56, color: '#1a1a1a', fontFamily: 'KaiTi, STKaiti, serif', vertical: true, bold: true, angle: 0 },
      { id: nextId('tx'), kind: 'text', text: '岁月静好 现世安稳', x: 352, y: 70, fontSize: 16, color: '#444444', fontFamily: 'KaiTi, STKaiti, serif', vertical: true, bold: false, angle: 0 },
      { id: nextId('dc'), kind: 'decor', assetId: 'stamp', x: 348, y: 250, w: 34, h: 34, angle: 0 }
    ]
  }
}

// 模板 -> 页面文档
export function templateToPage (tpl) {
  return {
    id: nextId('page'),
    bg: JSON.parse(JSON.stringify(tpl.bg)),
    slots: tpl.slots.map(s => ({ ...s })),
    digitMask: tpl.digitMask || null,
    mask: tpl.mask || null,
    frame: tpl.frame || null,
    objects: [
      ...(tpl.images || []).map(im => ({ ...im, kind: 'image', id: nextId('img') })),
      ...tpl.texts.map(t => ({ ...t, id: nextId('tx') })),
      ...tpl.decors.map(d => ({ ...d, kind: 'decor', id: nextId('dc') }))
    ]
  }
}
