<template>
  <div v-if="photo" class="photo-toolbar" :style="pos">
    <button class="tool yellow" @click="$emit('crop', photo.diyId)">
      <span class="ico">✂</span>裁剪照片
    </button>
    <button class="tool red" @click="removeMaskFrame">
      <span class="ico">▣</span>移除蒙版&amp;边框
    </button>
    <button class="tool red" @click="remove">
      <span class="ico">🗑</span>删除
    </button>
  </div>
</template>

<script>
import { currentPage, toast } from '../store'
import { engine } from '../editor/engine'
import { bus, docChange } from '../bus'

export default {
  name: 'PhotoToolbar',
  data () {
    return { photo: null, pos: { left: '0px', top: '0px' } }
  },
  mounted () {
    bus.$on('select', this.onSelect)
    bus.$on('doc-change', this.hide)
    this._tick = () => {
      if (this.photo) this.place()
      this._raf = requestAnimationFrame(this._tick)
    }
    this._raf = requestAnimationFrame(this._tick)
  },
  beforeDestroy () {
    bus.$off('select', this.onSelect)
    bus.$off('doc-change', this.hide)
    cancelAnimationFrame(this._raf)
  },
  methods: {
    hide () {
      this.photo = null
    },
    onSelect (t) {
      this.photo = t && t.diyKind === 'photo' ? t : null
      if (this.photo) this.place()
    },
    place () {
      const t = this.photo
      if (!t || !engine.canvas) return
      const stage = this.$el.parentElement
      if (!stage) return
      const z = engine.zoom
      const br = t.getBoundingRect(true, true)
      const canvasEl = engine.canvas.lowerCanvasEl
      const cr = canvasEl.getBoundingClientRect()
      const sr = stage.getBoundingClientRect()
      const left = cr.left - sr.left + br.left * z + br.width * z / 2
      const top = cr.top - sr.top + (br.top + br.height) * z + 10
      this.pos = {
        left: Math.max(130, left) + 'px',
        top: Math.min(top, sr.height - 46) + 'px',
        transform: 'translateX(-50%)'
      }
    },
    removeMaskFrame () {
      const o = currentPage().objects.find(x => x.id === this.photo.diyId)
      if (!o) return
      o.maskId = null
      o.frameId = null
      docChange(o.id)
      toast('已移除蒙版与边框')
    },
    remove () {
      const page = currentPage()
      const i = page.objects.findIndex(x => x.id === this.photo.diyId)
      if (i >= 0) page.objects.splice(i, 1)
      this.photo = null
      docChange()
    }
  }
}
</script>

<style scoped>
.photo-toolbar {
  position: absolute;
  z-index: 30;
  display: flex;
  gap: 2px;
  background: #4a4a4a;
  border-radius: 3px;
  padding: 4px 6px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.4);
}
.tool {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 12px;
  padding: 4px 8px;
  border-radius: 2px;
}
.tool:hover { background: rgba(255, 255, 255, 0.12); }
.tool.yellow { color: #f5d76e; }
.tool.red { color: #ff6b6b; }
.ico { font-size: 12px; }
</style>
