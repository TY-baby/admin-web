import Vue from 'vue'

// 页面逻辑尺寸：摆台 20 x 25.2 cm，按 30px/cm 换算
export const PAGE_W = 600
export const PAGE_H = 756

let uid = 1
export const nextId = (p = 'o') => p + '_' + (uid++) + '_' + Date.now().toString(36)

export function blankPage () {
  return {
    id: nextId('page'),
    bg: { type: 'color', value: '#ffffff' },
    slots: [],
    objects: []
  }
}

export const state = Vue.observable({
  product: { name: '摆台20×25.2-全', w: PAGE_W, h: PAGE_H },
  pages: [blankPage()],
  pageIndex: 0,
  photos: [],          // { id, src, w, h, orient }
  hideUsed: false,
  activeTab: 'photo',
  sortMode: false,
  workId: null,
  workName: '我的摆台作品',
  templateId: null,
  selectedId: null,
  toast: ''
})

export function currentPage () {
  return state.pages[state.pageIndex]
}

export function toast (msg) {
  state.toast = msg
  clearTimeout(toast._t)
  toast._t = setTimeout(() => { state.toast = '' }, 2200)
}

// 某张照片在所有页中被使用的次数
export function usedCount (photoId) {
  let n = 0
  state.pages.forEach(p => p.objects.forEach(o => {
    if (o.kind === 'photo' && o.photoId === photoId) n++
  }))
  return n
}

// 当前页空槽统计（按横竖版）
export function slotStats () {
  const page = currentPage()
  const filled = new Set(page.objects.filter(o => o.kind === 'photo' && o.slotIndex != null).map(o => o.slotIndex))
  let h = 0
  let v = 0
  page.slots.forEach((s, i) => {
    if (filled.has(i)) return
    if (s.w >= s.h) h++
    else v++
  })
  return { h, v, total: h + v }
}

export function photoStats () {
  let h = 0
  let v = 0
  state.photos.forEach(p => { if (p.orient === 'h') h++; else v++ })
  return { h, v, total: h + v }
}

// 读取本地图片文件 -> dataURL + 尺寸
export function readPhotoFile (file) {
  return new Promise((resolve, reject) => {
    const reader = new FileReader()
    reader.onload = () => {
      const img = new Image()
      img.onload = () => resolve({
        id: nextId('ph'),
        src: reader.result,
        w: img.naturalWidth,
        h: img.naturalHeight,
        orient: img.naturalWidth >= img.naturalHeight ? 'h' : 'v'
      })
      img.onerror = reject
      img.src = reader.result
    }
    reader.onerror = reject
    reader.readAsDataURL(file)
  })
}

// 草稿自动暂存（刷新不丢）；超出配额时返回 false 由调用方降级
const DRAFT_KEY = 'diy_draft_v1'
export function saveDraft () {
  try {
    localStorage.setItem(DRAFT_KEY, JSON.stringify({
      pages: state.pages,
      pageIndex: state.pageIndex,
      photos: state.photos,
      workId: state.workId,
      workName: state.workName,
      templateId: state.templateId
    }))
    return true
  } catch (e) { /* 超出配额时忽略 */ }
  return false
}
export function clearDraft () {
  try { localStorage.removeItem(DRAFT_KEY) } catch (e) { /* 忽略 */ }
}
export function loadDraft () {
  try {
    const raw = localStorage.getItem(DRAFT_KEY)
    if (!raw) return false
    const d = JSON.parse(raw)
    if (!d.pages || !d.pages.length) return false
    state.pages = d.pages
    state.pageIndex = Math.min(d.pageIndex || 0, d.pages.length - 1)
    state.photos = d.photos || []
    state.workId = d.workId || null
    state.workName = d.workName || state.workName
    state.templateId = d.templateId || null
    return true
  } catch (e) {
    return false
  }
}
