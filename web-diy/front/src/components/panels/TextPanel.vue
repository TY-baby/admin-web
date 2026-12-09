<template>
  <div class="panel">
    <div class="panel-head">
      <button class="btn-salmon" @click="add(false)">添加横排文字</button>
      <button class="btn-salmon" @click="add(true)">添加竖排文字</button>
    </div>
    <div v-if="sel" class="edit-box thin-scroll">
      <div class="row-label">文字内容（竖排按行分列）</div>
      <textarea v-model="sel.text" rows="3" @input="commit"></textarea>
      <div class="row-label">字号</div>
      <input type="range" min="12" max="120" v-model.number="sel.fontSize" @input="commit" />
      <span class="val">{{ sel.fontSize }}</span>
      <div class="row-label">字体</div>
      <select v-model="sel.fontFamily" @change="commit">
        <option v-for="f in fonts" :key="f.id" :value="f.css">{{ f.name }}</option>
      </select>
      <div class="row-label">颜色</div>
      <div class="colors">
        <span v-for="c in colors" :key="c" class="color" :style="{ background: c }"
          :class="{ on: sel.color === c }" @click="sel.color = c; commit()"></span>
      </div>
      <label class="chk"><input type="checkbox" v-model="sel.bold" @change="commit" /> 加粗</label>
      <button class="btn-line del" @click="del">删除文字</button>
    </div>
    <div v-else class="hint">选中画布中的文字后可编辑属性</div>
  </div>
</template>

<script>
import { currentPage, state, nextId, PAGE_W, PAGE_H } from '../../store'
import { FONTS, TEXT_COLORS } from '../../editor/assets'
import { bus, docChange } from '../../bus'

export default {
  name: 'TextPanel',
  data () {
    return { fonts: FONTS, colors: TEXT_COLORS, sel: null }
  },
  mounted () {
    bus.$on('select', this.onSelect)
    bus.$on('doc-change', this.sync)
  },
  beforeDestroy () {
    bus.$off('select', this.onSelect)
    bus.$off('doc-change', this.sync)
  },
  methods: {
    onSelect (t) {
      this.sel = t && t.diyKind === 'text'
        ? currentPage().objects.find(o => o.id === t.diyId)
        : null
    },
    sync () {
      if (this.sel && !currentPage().objects.includes(this.sel)) this.sel = null
    },
    add (vertical) {
      const o = {
        id: nextId('tx'), kind: 'text',
        text: vertical ? '双击编辑\n竖排文字' : '双击编辑文字',
        x: PAGE_W * 0.25, y: PAGE_H * 0.4,
        fontSize: vertical ? 36 : 28,
        color: '#222222',
        fontFamily: '"Microsoft YaHei", sans-serif',
        vertical, bold: false, angle: 0
      }
      currentPage().objects.push(o)
      docChange(o.id)
      this.sel = o
    },
    commit () {
      docChange(this.sel && this.sel.id)
    },
    del () {
      const page = currentPage()
      const i = page.objects.findIndex(o => o.id === this.sel.id)
      if (i >= 0) page.objects.splice(i, 1)
      this.sel = null
      docChange()
    }
  }
}
</script>

<style scoped>
.panel { height: 100%; background: #f2f2f2; display: flex; flex-direction: column; }
.panel-head { background: #fff; padding: 12px 10px; text-align: center; }
.panel-head .btn-salmon { margin: 0 4px; }
.edit-box { flex: 1; overflow-y: auto; padding: 10px; }
.row-label { color: #666; margin: 8px 0 4px; }
textarea { width: 100%; resize: vertical; padding: 4px; }
select { width: 100%; padding: 3px; }
.val { color: #999; margin-left: 6px; }
.colors { display: flex; flex-wrap: wrap; gap: 6px; }
.color { width: 22px; height: 22px; border: 1px solid #ccc; cursor: pointer; }
.color.on { outline: 2px solid #2196f3; }
.chk { display: inline-flex; align-items: center; gap: 4px; margin: 10px 0; color: #555; }
.del { display: block; margin-top: 6px; }
.hint { color: #999; padding: 14px 10px; line-height: 1.8; }
</style>
