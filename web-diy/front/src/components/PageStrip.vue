<template>
  <div class="page-strip">
    <div
      v-for="(pg, i) in state.pages"
      :key="pg.id"
      class="strip-item"
      :class="{ current: i === state.pageIndex, sortable: state.sortMode }"
      :draggable="state.sortMode"
      @dragstart="dragStart(i, $event)"
      @dragover.prevent
      @drop="drop(i)"
      @click="switchTo(i)"
    >
      <div v-if="i === state.pageIndex" class="arrow"></div>
      <div class="frame">
        <img v-if="thumbs[pg.id]" :src="thumbs[pg.id]" />
      </div>
      <div class="label">{{ i + 1 }}_0</div>
    </div>
  </div>
</template>

<script>
import { state, saveDraft } from '../store'
import { engine } from '../editor/engine'
import { bus } from '../bus'

export default {
  name: 'PageStrip',
  data () {
    return { state, thumbs: {}, dragIndex: null }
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
      this._t = setTimeout(this.makeThumbs, 250)
    },
    async makeThumbs () {
      for (const pg of state.pages) {
        const url = await engine.thumb(pg, 72)
        this.$set(this.thumbs, pg.id, url)
      }
    },
    switchTo (i) {
      if (state.sortMode) return
      if (i === state.pageIndex) return
      state.pageIndex = i
      state.selectedId = null
      bus.$emit('page-change')
      saveDraft()
    },
    dragStart (i, e) {
      this.dragIndex = i
      e.dataTransfer.effectAllowed = 'move'
    },
    drop (i) {
      const from = this.dragIndex
      this.dragIndex = null
      if (from == null || from === i) return
      const cur = state.pages[state.pageIndex]
      const [moved] = state.pages.splice(from, 1)
      state.pages.splice(i, 0, moved)
      state.pageIndex = state.pages.indexOf(cur)
      bus.$emit('page-change')
      saveDraft()
    }
  }
}
</script>

<style scoped>
.page-strip {
  position: absolute;
  left: 50%;
  bottom: 8px;
  transform: translateX(-50%);
  display: flex;
  gap: 14px;
  align-items: flex-end;
  z-index: 20;
  max-width: 90%;
  overflow-x: auto;
  padding: 14px 6px 2px;
}
.strip-item { text-align: center; cursor: pointer; flex: none; }
.strip-item.sortable { cursor: grab; }
.arrow {
  width: 0;
  height: 0;
  margin: 0 auto 2px;
  border-left: 9px solid transparent;
  border-right: 9px solid transparent;
  border-bottom: 10px solid #ff9800;
}
.frame {
  border: 4px solid #cfcfcf;
  background: #fff;
  padding: 2px;
}
.strip-item.current .frame { border-color: #ff9800; box-shadow: 0 0 0 2px #ffd54f; }
.frame img { display: block; width: 60px; height: 76px; object-fit: cover; }
.label { color: #eee; font-size: 11px; margin-top: 3px; text-shadow: 0 1px 2px #000; }
</style>
