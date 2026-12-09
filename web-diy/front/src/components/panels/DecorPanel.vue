<template>
  <div class="panel">
    <div class="panel-title">装饰贴纸（点击添加到页面）</div>
    <div class="grid thin-scroll">
      <div v-for="d in decors" :key="d.id" class="cell" @click="add(d)">
        <img class="preview" :src="url(d)" />
        <div class="name">{{ d.name }}</div>
      </div>
    </div>
  </div>
</template>

<script>
import { currentPage, nextId, PAGE_W, PAGE_H } from '../../store'
import { DECORS } from '../../editor/assets'
import { docChange } from '../../bus'

export default {
  name: 'DecorPanel',
  data () {
    return { decors: DECORS }
  },
  methods: {
    url (d) {
      return 'data:image/svg+xml;utf8,' + encodeURIComponent(d.svg)
    },
    add (d) {
      const w = 90
      currentPage().objects.push({
        id: nextId('dc'), kind: 'decor', assetId: d.id,
        x: (PAGE_W - w) / 2 + (Math.random() * 60 - 30),
        y: (PAGE_H - w) / 2 + (Math.random() * 60 - 30),
        w, h: w, angle: 0
      })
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
.preview { width: 64px; height: 64px; background: #fff; border: 1px solid #ddd; padding: 6px; }
.cell:hover .preview { border-color: #2196f3; }
.name { font-size: 12px; color: #555; margin-top: 2px; }
</style>
