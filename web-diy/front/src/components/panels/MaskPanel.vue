<template>
  <div class="panel">
    <div class="panel-title">蒙版（先选中照片再点击）</div>
    <div class="grid thin-scroll">
      <div v-for="m in masks" :key="m.id" class="cell" @click="apply(m.id)">
        <svg viewBox="0 0 100 100" class="preview">
          <rect v-if="m.id === 'rect'" x="6" y="6" width="88" height="88" fill="#8fbf7f" />
          <rect v-else-if="m.id === 'round'" x="6" y="6" width="88" height="88" rx="14" fill="#8fbf7f" />
          <circle v-else-if="m.id === 'circle'" cx="50" cy="50" r="44" fill="#8fbf7f" />
          <ellipse v-else-if="m.id === 'ellipse'" cx="50" cy="50" rx="44" ry="32" fill="#8fbf7f" />
          <path v-else :d="path(m.id)" fill="#8fbf7f" />
        </svg>
        <div class="name">{{ m.name }}</div>
      </div>
    </div>
  </div>
</template>

<script>
import { currentPage, toast, state } from '../../store'
import { MASKS, maskPath } from '../../editor/assets'
import { docChange } from '../../bus'

export default {
  name: 'MaskPanel',
  data () {
    return { masks: MASKS }
  },
  methods: {
    path: maskPath,
    apply (id) {
      const o = currentPage().objects.find(x => x.id === state.selectedId)
      if (!o || o.kind !== 'photo') return toast('请先在画布中选中一张照片')
      o.maskId = id === 'rect' ? null : id
      docChange(o.id)
    }
  }
}
</script>

<style scoped>
.panel { height: 100%; background: #f2f2f2; display: flex; flex-direction: column; }
.panel-title { padding: 10px; color: #666; background: #fff; }
.grid { flex: 1; overflow-y: auto; padding: 10px; display: flex; flex-wrap: wrap; gap: 8px; align-content: flex-start; }
.cell { width: 72px; cursor: pointer; text-align: center; }
.preview { width: 64px; height: 64px; background: #fff; border: 1px solid #ddd; }
.cell:hover .preview { border-color: #2196f3; }
.name { font-size: 12px; color: #555; margin-top: 2px; }
</style>
