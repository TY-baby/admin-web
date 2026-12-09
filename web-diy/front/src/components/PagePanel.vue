<template>
  <div class="page-panel" :class="{ open: open }">
    <div class="pp-head">
      内页管理
      <button class="pp-close" @click="$emit('close')">×</button>
    </div>
    <div class="pp-actions">
      <button class="btn-salmon" @click="addPage">添加页</button>
      <button class="btn-salmon" @click="dupPage">复制页</button>
      <button class="btn-line" @click="delPage">删除页</button>
    </div>
    <div class="pp-list thin-scroll">
      <div
        v-for="(pg, i) in state.pages"
        :key="pg.id"
        class="pp-item"
        :class="{ on: i === state.pageIndex }"
        @click="switchTo(i)"
      >
        <img v-if="thumbs[pg.id]" :src="thumbs[pg.id]" />
        <span>第 {{ i + 1 }} 页</span>
      </div>
    </div>
  </div>
</template>

<script>
import { state, currentPage, blankPage, nextId, saveDraft, toast } from '../store'
import { engine } from '../editor/engine'
import { bus } from '../bus'

export default {
  name: 'PagePanel',
  props: { open: Boolean },
  data () {
    return { state, thumbs: {} }
  },
  mounted () {
    bus.$on('refresh-thumbs', this.schedule)
    this.schedule()
  },
  beforeDestroy () {
    bus.$off('refresh-thumbs', this.schedule)
    clearTimeout(this._t)
  },
  methods: {
    schedule () {
      clearTimeout(this._t)
      this._t = setTimeout(this.makeThumbs, 300)
    },
    async makeThumbs () {
      for (const pg of state.pages) {
        const url = await engine.thumb(pg, 60)
        this.$set(this.thumbs, pg.id, url)
      }
    },
    switchTo (i) {
      state.pageIndex = i
      bus.$emit('page-change')
      saveDraft()
    },
    addPage () {
      state.pages.push(blankPage())
      state.pageIndex = state.pages.length - 1
      bus.$emit('page-change')
      saveDraft()
    },
    dupPage () {
      const copy = JSON.parse(JSON.stringify(currentPage()))
      copy.id = nextId('page')
      copy.objects.forEach(o => { o.id = nextId('cp') })
      state.pages.splice(state.pageIndex + 1, 0, copy)
      state.pageIndex++
      bus.$emit('page-change')
      saveDraft()
    },
    delPage () {
      if (state.pages.length <= 1) return toast('至少保留一页')
      state.pages.splice(state.pageIndex, 1)
      state.pageIndex = Math.min(state.pageIndex, state.pages.length - 1)
      bus.$emit('page-change')
      saveDraft()
    }
  }
}
</script>

<style scoped>
.page-panel {
  position: absolute;
  top: 0;
  right: 36px;
  bottom: 0;
  width: 200px;
  background: #ececec;
  border-left: 1px solid #ccc;
  transform: translateX(100%);
  visibility: hidden;
  transition: transform 0.2s, visibility 0.2s;
  z-index: 40;
  display: flex;
  flex-direction: column;
}
.page-panel.open { transform: translateX(0); visibility: visible; }
.pp-head {
  background: #2196f3;
  color: #fff;
  padding: 10px;
  font-size: 13px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.pp-close { color: #fff; font-size: 16px; }
.pp-actions { padding: 8px; display: flex; flex-wrap: wrap; gap: 6px; background: #fff; }
.pp-actions .btn-salmon { padding: 5px 10px; font-size: 12px; }
.pp-actions .btn-line { padding: 5px 10px; font-size: 12px; }
.pp-list { flex: 1; overflow-y: auto; padding: 8px; }
.pp-item {
  display: flex;
  align-items: center;
  gap: 8px;
  background: #fff;
  border: 2px solid transparent;
  padding: 4px;
  margin-bottom: 6px;
  cursor: pointer;
}
.pp-item.on { border-color: #ff9800; }
.pp-item img { width: 40px; height: 50px; object-fit: cover; border: 1px solid #ddd; }
</style>
