<template>
  <div class="panel">
    <div class="panel-title">页面背景</div>
    <div class="grid thin-scroll">
      <div v-for="b in bgs" :key="b.id" class="cell" @click="apply(b)">
        <div class="preview" :style="previewStyle(b)"></div>
        <div class="name">{{ b.name }}</div>
      </div>
    </div>
  </div>
</template>

<script>
import { currentPage } from '../../store'
import { BGS, patternCanvas } from '../../editor/assets'
import { docChange } from '../../bus'

const urlCache = {}
function patternUrl (b) {
  if (!urlCache[b.id]) {
    urlCache[b.id] = patternCanvas(b.pattern, b.base, b.dot).toDataURL()
  }
  return urlCache[b.id]
}

export default {
  name: 'BgPanel',
  data () {
    return { bgs: BGS }
  },
  methods: {
    previewStyle (b) {
      if (b.type === 'pattern') {
        return { backgroundImage: 'url(' + patternUrl(b) + ')', backgroundSize: '20px 20px' }
      }
      return { background: b.value }
    },
    apply (b) {
      currentPage().bg = b.type === 'pattern'
        ? { type: 'pattern', pattern: b.pattern, base: b.base, dot: b.dot }
        : { type: 'color', value: b.value }
      docChange()
    }
  }
}
</script>

<style scoped>
.panel { height: 100%; background: #f2f2f2; display: flex; flex-direction: column; }
.panel-title { padding: 10px; color: #666; background: #fff; }
.grid { flex: 1; overflow-y: auto; padding: 10px; display: flex; flex-wrap: wrap; gap: 8px; align-content: flex-start; }
.cell { width: 72px; cursor: pointer; text-align: center; }
.preview { width: 64px; height: 64px; border: 1px solid #ddd; }
.cell:hover .preview { border-color: #2196f3; }
.name { font-size: 12px; color: #555; margin-top: 2px; }
</style>
