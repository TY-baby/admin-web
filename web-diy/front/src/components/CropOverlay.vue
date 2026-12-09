<template>
  <div class="crop-mask">
    <div class="crop-top">
      <button class="c-btn" @click="$emit('close')">取消</button>
      <button class="c-btn ok" @click="confirm">确定</button>
    </div>
    <div class="crop-body">
      <div
        class="crop-window"
        :style="winStyle"
        @mousedown="panStart"
        @touchstart="panStart"
      >
        <img v-if="imgSrc" :src="imgSrc" :style="imgStyle" draggable="false" />
      </div>
    </div>
    <div class="crop-bottom">
      <input type="range" min="0.2" max="3" step="0.01" v-model.number="p.zoom" class="slider" />
      <div class="c-tools">
        <button class="c-tool" @click="fitAll">全显</button>
        <button class="c-tool" @click="fitCover">充满</button>
        <button class="c-tool" @click="p.rotate -= 90">左转</button>
        <button class="c-tool" @click="p.rotate += 90">右转</button>
      </div>
    </div>
  </div>
</template>

<script>
import { currentPage } from '../store'
import { loadImage } from '../editor/engine'
import { docChange } from '../bus'

export default {
  name: 'CropOverlay',
  props: { objId: { type: String, required: true } },
  data () {
    return {
      p: { fit: 'cover', zoom: 1, rotate: 0, dx: 0, dy: 0 },
      imgSrc: '',
      nw: 1,
      nh: 1,
      winW: 300,
      winH: 380
    }
  },
  computed: {
    obj () {
      return currentPage().objects.find(o => o.id === this.objId)
    },
    k () {
      return this.obj ? this.winW / this.obj.w : 1
    },
    winStyle () {
      return { width: this.winW + 'px', height: this.winH + 'px' }
    },
    imgStyle () {
      const rot = ((this.p.rotate % 360) + 360) % 360
      const swap = rot === 90 || rot === 270
      const nw = swap ? this.nh : this.nw
      const nh = swap ? this.nw : this.nh
      const base = this.p.fit === 'contain'
        ? Math.min(this.winW / nw, this.winH / nh)
        : Math.max(this.winW / nw, this.winH / nh)
      const s = base * this.p.zoom
      return {
        width: this.nw + 'px',
        height: this.nh + 'px',
        left: '50%',
        top: '50%',
        marginLeft: -this.nw / 2 + 'px',
        marginTop: -this.nh / 2 + 'px',
        transform: `translate(${this.p.dx * this.k}px, ${this.p.dy * this.k}px) rotate(${this.p.rotate}deg) scale(${s})`
      }
    }
  },
  async mounted () {
    const o = this.obj
    if (!o) return this.$emit('close')
    this.p = { fit: o.fit || 'cover', zoom: o.zoom || 1, rotate: o.rotate || 0, dx: o.dx || 0, dy: o.dy || 0 }
    const maxH = window.innerHeight * 0.62
    const maxW = window.innerWidth * 0.7
    const ratio = o.w / o.h
    this.winH = Math.min(maxH, maxW / ratio)
    this.winW = this.winH * ratio
    const img = await loadImage(o.src)
    this.nw = img.naturalWidth
    this.nh = img.naturalHeight
    this.imgSrc = o.src
    this._move = e => this.panMove(e)
    this._up = () => this.panEnd()
    window.addEventListener('mousemove', this._move)
    window.addEventListener('mouseup', this._up)
    window.addEventListener('touchmove', this._move)
    window.addEventListener('touchend', this._up)
  },
  beforeDestroy () {
    window.removeEventListener('mousemove', this._move)
    window.removeEventListener('mouseup', this._up)
    window.removeEventListener('touchmove', this._move)
    window.removeEventListener('touchend', this._up)
  },
  methods: {
    fitAll () {
      this.p.fit = 'contain'
      this.p.zoom = 1
      this.p.dx = 0
      this.p.dy = 0
    },
    fitCover () {
      this.p.fit = 'cover'
      this.p.zoom = 1
      this.p.dx = 0
      this.p.dy = 0
    },
    panStart (e) {
      const pt = e.touches ? e.touches[0] : e
      this._pan = { x: pt.clientX, y: pt.clientY }
    },
    panMove (e) {
      if (!this._pan) return
      const pt = e.touches ? e.touches[0] : e
      this.p.dx += (pt.clientX - this._pan.x) / this.k
      this.p.dy += (pt.clientY - this._pan.y) / this.k
      this._pan = { x: pt.clientX, y: pt.clientY }
    },
    panEnd () {
      this._pan = null
    },
    confirm () {
      const o = this.obj
      if (o) {
        o.fit = this.p.fit
        o.zoom = this.p.zoom
        o.rotate = ((this.p.rotate % 360) + 360) % 360
        o.dx = this.p.dx
        o.dy = this.p.dy
        docChange(o.id)
      }
      this.$emit('close')
    }
  }
}
</script>

<style scoped>
.crop-mask {
  position: fixed;
  inset: 0;
  background: #000;
  z-index: 100;
  display: flex;
  flex-direction: column;
}
.crop-top {
  height: 48px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 16px;
  flex: none;
}
.c-btn { color: #fff; font-size: 14px; padding: 6px 14px; }
.c-btn.ok { color: #f5d76e; }
.crop-body { flex: 1; display: flex; align-items: center; justify-content: center; overflow: hidden; }
.crop-window {
  position: relative;
  overflow: hidden;
  outline: 1px solid #666;
  cursor: move;
  background: #111;
}
.crop-window img { position: absolute; transform-origin: center center; user-select: none; }
.crop-bottom {
  flex: none;
  background: #3a3a3a;
  padding: 12px 20px 16px;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
}
.slider { width: min(520px, 80vw); }
.c-tools { display: flex; gap: 26px; }
.c-tool { color: #fff; font-size: 13px; padding: 4px 10px; }
.c-tool:hover { color: #f5d76e; }
</style>
