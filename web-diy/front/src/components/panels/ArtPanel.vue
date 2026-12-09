<template>
  <div class="panel">
    <div class="panel-title">艺术字（点击添加到页面）</div>
    <div class="list thin-scroll">
      <div v-for="a in arts" :key="a.id" class="item" @click="add(a)">
        <div class="preview" :style="style(a)">{{ a.vertical ? a.text.split('\n')[0] : a.text }}</div>
        <div class="name">{{ a.name }}</div>
      </div>
    </div>
  </div>
</template>

<script>
import { currentPage, nextId, PAGE_W, PAGE_H } from '../../store'
import { ART_TEXTS } from '../../editor/assets'
import { docChange } from '../../bus'

export default {
  name: 'ArtPanel',
  data () {
    return { arts: ART_TEXTS }
  },
  methods: {
    style (a) {
      return {
        fontFamily: a.fontFamily,
        color: a.color,
        fontWeight: a.bold ? 'bold' : 'normal',
        writingMode: a.vertical ? 'vertical-rl' : 'horizontal-tb',
        textShadow: a.stroke ? '1px 1px 0 ' + a.stroke : 'none',
        fontSize: '20px'
      }
    },
    add (a) {
      const o = {
        id: nextId('tx'), kind: 'text',
        text: a.text,
        x: PAGE_W * 0.3, y: PAGE_H * 0.35,
        fontSize: a.fontSize, color: a.color,
        fontFamily: a.fontFamily,
        vertical: !!a.vertical, bold: !!a.bold,
        stroke: a.stroke || null, angle: 0
      }
      currentPage().objects.push(o)
      docChange(o.id)
    }
  }
}
</script>

<style scoped>
.panel { height: 100%; background: #f2f2f2; display: flex; flex-direction: column; }
.panel-title { padding: 10px; color: #666; background: #fff; }
.list { flex: 1; overflow-y: auto; padding: 10px; }
.item {
  background: #fff;
  border: 1px solid #ddd;
  margin-bottom: 8px;
  padding: 10px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: space-between;
  min-height: 64px;
}
.item:hover { border-color: #2196f3; }
.preview { max-height: 80px; overflow: hidden; line-height: 1.2; }
.name { color: #999; font-size: 12px; flex: none; margin-left: 8px; }
</style>
