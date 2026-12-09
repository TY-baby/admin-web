<template>
  <div class="stage" ref="stage">
    <div class="page-wrap" :style="wrapStyle">
      <canvas ref="cv"></canvas>
    </div>
    <slot></slot>
  </div>
</template>

<script>
import { state, currentPage, saveDraft } from '../store'
import { engine } from '../editor/engine'
import { bus } from '../bus'

export default {
  name: 'CanvasStage',
  data () {
    return { state, zoom: 1 }
  },
  computed: {
    wrapStyle () {
      return {
        width: 600 * this.zoom + 'px',
        height: 756 * this.zoom + 'px'
      }
    }
  },
  mounted () {
    engine.init(this.$refs.cv)
    engine.onSelect = t => bus.$emit('select', t)
    engine.onModified = () => {
      saveDraft()
      bus.$emit('refresh-thumbs')
    }
    this.resize()
    this._ro = new ResizeObserver(() => this.resize())
    this._ro.observe(this.$refs.stage)
    bus.$on('doc-change', this.refresh)
    bus.$on('page-change', this.refresh)
    this.refresh()
  },
  beforeDestroy () {
    bus.$off('doc-change', this.refresh)
    bus.$off('page-change', this.refresh)
    if (this._ro) this._ro.disconnect()
    engine.dispose()
  },
  methods: {
    resize () {
      const el = this.$refs.stage
      if (!el) return
      engine.fit(el.clientWidth, el.clientHeight)
      this.zoom = engine.zoom
    },
    async refresh (reselectId) {
      await engine.render(currentPage())
      this.zoom = engine.zoom
      if (reselectId) {
        const ob = engine.canvas.getObjects().find(o => o.diyId === reselectId)
        if (ob) {
          engine.canvas.setActiveObject(ob)
          engine.canvas.requestRenderAll()
        }
      }
      saveDraft()
      bus.$emit('refresh-thumbs')
    }
  }
}
</script>

<style scoped>
.stage {
  position: relative;
  flex: 1;
  background: #808080;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
}
.page-wrap {
  position: relative;
  outline: 2px dashed #e64545;
  outline-offset: 2px;
  background: #fff;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.35);
}
.page-wrap canvas { display: block; }
</style>
