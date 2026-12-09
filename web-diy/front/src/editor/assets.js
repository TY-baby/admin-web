// 原创素材库：蒙版 / 边框 / 背景 / 装饰 / 艺术字
// 所有图形均为本程序自行绘制的 SVG path 或 fabric 基本图形，不含第三方素材。

// ---------- 蒙版（裁剪形状，归一化到 0~100 坐标） ----------
export const MASKS = [
  { id: 'rect', name: '矩形' },
  { id: 'round', name: '圆角' },
  { id: 'circle', name: '圆形' },
  { id: 'ellipse', name: '椭圆' },
  { id: 'heart', name: '爱心' },
  { id: 'star', name: '星形' },
  { id: 'diamond', name: '菱形' },
  { id: 'hex', name: '六边形' },
  { id: 'arch', name: '拱门' },
  { id: 'blob', name: '云朵' }
]

// 返回归一化(0~100)的 SVG path，供 fabric clipPath 使用
export function maskPath (id) {
  switch (id) {
    case 'heart':
      return 'M50 88 C20 62 6 44 6 28 C6 14 17 6 28 6 C38 6 46 12 50 20 C54 12 62 6 72 6 C83 6 94 14 94 28 C94 44 80 62 50 88 Z'
    case 'star':
      return 'M50 4 L61 36 L96 36 L68 57 L79 92 L50 71 L21 92 L32 57 L4 36 L39 36 Z'
    case 'diamond':
      return 'M50 2 L98 50 L50 98 L2 50 Z'
    case 'hex':
      return 'M50 2 L93 26 L93 74 L50 98 L7 74 L7 26 Z'
    case 'arch':
      return 'M8 98 L8 40 C8 16 26 4 50 4 C74 4 92 16 92 40 L92 98 Z'
    case 'blob':
      return 'M25 70 C8 70 4 56 12 48 C6 36 16 26 28 30 C32 16 50 12 58 22 C70 12 88 20 88 34 C98 40 96 56 84 60 C84 72 70 78 60 72 C52 82 34 82 25 70 Z'
    default:
      return null
  }
}

// ---------- 边框（描边样式 + 角花） ----------
export const FRAMES = [
  { id: 'none', name: '无边框' },
  { id: 'red', name: '中国红', color: '#c8322b', width: 6 },
  { id: 'gold', name: '香槟金', color: '#c9a86a', width: 6 },
  { id: 'black', name: '经典黑', color: '#222222', width: 4 },
  { id: 'white', name: '留白边', color: '#ffffff', width: 14 },
  { id: 'blue', name: '天空蓝', color: '#2196f3', width: 5 },
  { id: 'pink', name: '樱花粉', color: '#f2a0b5', width: 6 },
  { id: 'double', name: '双线框', color: '#c9a86a', width: 3, double: true },
  { id: 'dashed', name: '虚线框', color: '#e64545', width: 3, dashed: true },
  { id: 'corner', name: '角花框', color: '#c9a86a', width: 3, corner: true }
]

// ---------- 背景 ----------
export const BGS = [
  { id: 'white', name: '纯白', type: 'color', value: '#ffffff' },
  { id: 'cream', name: '米白', type: 'color', value: '#faf5ea' },
  { id: 'pink', name: '淡粉', type: 'color', value: '#fdeef9' },
  { id: 'blue', name: '淡蓝', type: 'color', value: '#eaf4fd' },
  { id: 'green', name: '淡绿', type: 'color', value: '#eef8ee' },
  { id: 'gray', name: '浅灰', type: 'color', value: '#f2f2f2' },
  { id: 'kraft', name: '牛皮纸', type: 'color', value: '#e8d5b5' },
  { id: 'dots', name: '圆点', type: 'pattern', pattern: 'dots', base: '#fff8f0', dot: '#f2c9c9' },
  { id: 'stripe', name: '条纹', type: 'pattern', pattern: 'stripe', base: '#f4f9ff', dot: '#d8e8f8' },
  { id: 'grid', name: '格纹', type: 'pattern', pattern: 'grid', base: '#fbfbf4', dot: '#e4e4d4' },
  { id: 'stars', name: '星点', type: 'pattern', pattern: 'stars', base: '#2b3a67', dot: '#f5d76e' }
]

// 生成背景 pattern 的小画布
export function patternCanvas (kind, base, dot) {
  const c = document.createElement('canvas')
  c.width = 40
  c.height = 40
  const g = c.getContext('2d')
  g.fillStyle = base
  g.fillRect(0, 0, 40, 40)
  g.fillStyle = dot
  g.strokeStyle = dot
  if (kind === 'dots') {
    g.beginPath(); g.arc(10, 10, 3, 0, Math.PI * 2); g.fill()
    g.beginPath(); g.arc(30, 30, 3, 0, Math.PI * 2); g.fill()
  } else if (kind === 'stripe') {
    g.lineWidth = 6
    g.beginPath(); g.moveTo(-10, 50); g.lineTo(50, -10); g.stroke()
    g.beginPath(); g.moveTo(-10, 90); g.lineTo(90, -10); g.stroke()
  } else if (kind === 'grid') {
    g.lineWidth = 2
    g.beginPath(); g.moveTo(0, 20); g.lineTo(40, 20); g.stroke()
    g.beginPath(); g.moveTo(20, 0); g.lineTo(20, 40); g.stroke()
  } else if (kind === 'stars') {
    const star = (x, y, r) => {
      g.beginPath()
      for (let i = 0; i < 10; i++) {
        const rr = i % 2 === 0 ? r : r / 2.4
        const a = Math.PI / 5 * i - Math.PI / 2
        g[i === 0 ? 'moveTo' : 'lineTo'](x + rr * Math.cos(a), y + rr * Math.sin(a))
      }
      g.closePath(); g.fill()
    }
    star(10, 12, 4); star(30, 30, 3)
  }
  return c
}

// ---------- 装饰（原创 SVG，viewBox 0 0 100 100） ----------
export const DECORS = [
  { id: 'flower', name: '小花', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><g fill="#f2a0b5"><circle cx="50" cy="26" r="16"/><circle cx="74" cy="44" r="16"/><circle cx="64" cy="72" r="16"/><circle cx="36" cy="72" r="16"/><circle cx="26" cy="44" r="16"/></g><circle cx="50" cy="50" r="14" fill="#f5d76e"/></svg>' },
  { id: 'heart', name: '红心', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><path d="M50 88 C20 62 6 44 6 28 C6 14 17 6 28 6 C38 6 46 12 50 20 C54 12 62 6 72 6 C83 6 94 14 94 28 C94 44 80 62 50 88 Z" fill="#e64545"/></svg>' },
  { id: 'ribbon', name: '蝴蝶结', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><path d="M50 50 L14 26 C6 40 6 60 14 74 Z" fill="#dd8f8f"/><path d="M50 50 L86 26 C94 40 94 60 86 74 Z" fill="#dd8f8f"/><circle cx="50" cy="50" r="10" fill="#c86a6a"/><path d="M44 58 L36 88 L48 80 Z" fill="#dd8f8f"/><path d="M56 58 L64 88 L52 80 Z" fill="#dd8f8f"/></svg>' },
  { id: 'leaf', name: '枝叶', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><path d="M50 96 C50 60 50 30 50 6" stroke="#6a9955" stroke-width="4" fill="none"/><g fill="#8fbf7f"><ellipse cx="34" cy="26" rx="16" ry="8" transform="rotate(-30 34 26)"/><ellipse cx="66" cy="40" rx="16" ry="8" transform="rotate(30 66 40)"/><ellipse cx="34" cy="56" rx="16" ry="8" transform="rotate(-30 34 56)"/><ellipse cx="66" cy="70" rx="16" ry="8" transform="rotate(30 66 70)"/></g></svg>' },
  { id: 'sun', name: '太阳', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><circle cx="50" cy="50" r="22" fill="#f5d76e"/><g stroke="#f5d76e" stroke-width="6" stroke-linecap="round"><line x1="50" y1="6" x2="50" y2="18"/><line x1="50" y1="82" x2="50" y2="94"/><line x1="6" y1="50" x2="18" y2="50"/><line x1="82" y1="50" x2="94" y2="50"/><line x1="19" y1="19" x2="27" y2="27"/><line x1="73" y1="73" x2="81" y2="81"/><line x1="19" y1="81" x2="27" y2="73"/><line x1="73" y1="27" x2="81" y2="19"/></g></svg>' },
  { id: 'cloud', name: '云朵', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><path d="M25 70 C8 70 4 56 12 48 C6 36 16 26 28 30 C32 16 50 12 58 22 C70 12 88 20 88 34 C98 40 96 56 84 60 C84 72 70 78 60 72 C52 82 34 82 25 70 Z" fill="#cfe6f8"/></svg>' },
  { id: 'crown', name: '皇冠', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><path d="M14 74 L10 30 L32 48 L50 18 L68 48 L90 30 L86 74 Z" fill="#f5d76e"/><rect x="14" y="76" width="72" height="10" rx="4" fill="#e0b93f"/></svg>' },
  { id: 'balloon', name: '气球', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><ellipse cx="50" cy="36" rx="26" ry="32" fill="#e6899f"/><path d="M46 66 L54 66 L50 76 Z" fill="#c86a80"/><path d="M50 76 C44 84 56 90 50 98" stroke="#999" stroke-width="2" fill="none"/></svg>' },
  { id: 'stamp', name: '印章', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><rect x="14" y="14" width="72" height="72" rx="8" fill="#c8322b"/><text x="50" y="62" font-size="34" text-anchor="middle" fill="#fff" font-family="KaiTi,STKaiti,serif">福</text></svg>' },
  { id: 'corner', name: '角花', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><path d="M6 6 L60 6 C36 10 10 36 6 60 Z" fill="#c9a86a"/><path d="M6 6 L34 6 C20 10 10 20 6 34 Z" fill="#e0c9a0"/><circle cx="20" cy="20" r="5" fill="#c8322b"/></svg>' },
  { id: 'wave', name: '波浪线', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><path d="M4 50 C14 34 24 34 34 50 C44 66 54 66 64 50 C74 34 84 34 96 50" stroke="#2196f3" stroke-width="6" fill="none" stroke-linecap="round"/></svg>' },
  { id: 'frame-line', name: '分隔线', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><line x1="4" y1="50" x2="96" y2="50" stroke="#c9a86a" stroke-width="3"/><circle cx="50" cy="50" r="6" fill="#c8322b"/><circle cx="24" cy="50" r="3" fill="#c9a86a"/><circle cx="76" cy="50" r="3" fill="#c9a86a"/></svg>' },
  { id: 'couple', name: '情侣线稿', svg: '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><g fill="none" stroke="#555555" stroke-width="2" stroke-linecap="round"><circle cx="30" cy="38" r="13"/><path d="M17 36 C18 24 40 22 43 34"/><path d="M17 74 C19 58 41 58 43 74"/><circle cx="70" cy="36" r="12"/><path d="M58 34 C60 22 82 22 82 34"/><path d="M58 74 C60 56 80 56 82 74"/><path d="M43 44 C46 46 46 48 43 50"/><path d="M58 42 C55 44 55 46 58 48"/></g><path d="M50 56 C46 52 44 49 46 47 C48 45 50 47 50 48 C50 47 52 45 54 47 C56 49 54 52 50 56 Z" fill="#e64545"/><g fill="#e64545"><circle cx="14" cy="20" r="1.6"/><circle cx="86" cy="18" r="1.6"/><circle cx="90" cy="52" r="1.6"/></g></svg>' }
]

// ---------- 文字字体 ----------
export const FONTS = [
  { id: 'yahei', name: '微软雅黑', css: '"Microsoft YaHei", sans-serif' },
  { id: 'kai', name: '楷体', css: 'KaiTi, STKaiti, serif' },
  { id: 'song', name: '宋体', css: 'SimSun, serif' },
  { id: 'hei', name: '黑体', css: 'SimHei, sans-serif' },
  { id: 'round', name: '圆体', css: '"Yuanti SC", YouYuan, "Microsoft YaHei", sans-serif' }
]

export const TEXT_COLORS = ['#222222', '#c8322b', '#c9a86a', '#2196f3', '#6a9955', '#f2a0b5', '#ffffff', '#8e44ad']

// ---------- 艺术字预设 ----------
export const ART_TEXTS = [
  { id: 'shufa', name: '竖排书法', text: '幸福安康\n笑口常开', vertical: true, fontFamily: 'KaiTi, STKaiti, serif', fontSize: 56, color: '#1a1a1a', bold: true },
  { id: 'luokuan', name: '落款小字', text: '岁月静好 现世安稳', vertical: true, fontFamily: 'KaiTi, STKaiti, serif', fontSize: 18, color: '#444444' },
  { id: 'hongyun', name: '红运当头', text: '好运连连', vertical: false, fontFamily: 'KaiTi, STKaiti, serif', fontSize: 48, color: '#c8322b', bold: true },
  { id: 'jinse', name: '金色年华', text: '金色年华', vertical: false, fontFamily: 'SimSun, serif', fontSize: 44, color: '#c9a86a', bold: true, stroke: '#8a6d3b' },
  { id: 'love', name: 'LOVE', text: 'LOVE', vertical: false, fontFamily: 'Arial, sans-serif', fontSize: 52, color: '#e64545', bold: true, stroke: '#ffffff' },
  { id: 'birthday', name: '生日快乐', text: '生日快乐', vertical: false, fontFamily: '"Yuanti SC", YouYuan, "Microsoft YaHei", sans-serif', fontSize: 44, color: '#f2a0b5', bold: true, stroke: '#c86a80' },
  { id: 'mengxiang', name: '梦想起航', text: '梦想起航', vertical: false, fontFamily: 'SimHei, sans-serif', fontSize: 44, color: '#2196f3', bold: true },
  { id: 'ganen', name: '感恩有你', text: '感恩有你', vertical: true, fontFamily: 'KaiTi, STKaiti, serif', fontSize: 40, color: '#6a9955' }
]
