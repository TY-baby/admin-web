<template>
  <div class="panel">
    <div class="panel-title">边框（先选中照片再点击）</div>
    <div class="grid thin-scroll">
      <div v-for="f in frames" :key="f.id" class="cell" @click="apply(f.id)">
        <svg viewBox="0 0 100 100" class="preview">
          <rect x="10" y="10" width="80" height="80" fill="#e8e8e8" />
          <template v-if="f.id !== 'none'">
            <rect v-if="!f.double && !f.corner" x="10" y="10" width="80" height="80" fill="none"
              :stroke="f.color" :stroke-width="f.width" :stroke-dasharray="f.dashed ? '8 5' : null" />
            <template v-if="f.double">
              <rect x="10" y="10" width="80" height="80" fill="none" :stroke="f.color" stroke-width="3" />
              <rect x="18" y="18" width="64" height="64" fill="none" :stroke="f.color" stroke-width="3" />
            </template>
            <template v-if="f.corner">
              <rect x="10" y="10" width="80" height="80" fill="none" :stroke="f.color" stroke-width="2" />
              <path d="M10 30 L10 10 L30 10 M70 10 L90 10 L90 30 M90 70 L90 90 L70 90 M30 90 L10 90 L10 70"
                fill="none" :stroke="f.color" stroke-width="5" />
            </template>
          </template>
        </svg>
        <div class="name">{{ f.name }}</div>
      </div>
    </div>
  </div>
</template>

<script>
import { currentPage, toast, state } from '../../store'
import { FRAMES } from '../../editor/assets'
import { docChange } from '../../bus'

export default {
  name: 'FramePanel',
  data () {
    return { frames: FRAMES }
  },
  methods: {
    apply (id) {
      const o = currentPage().objects.find(x => x.id === state.selectedId)
      if (!o || o.kind !== 'photo') return toast('请先在画布中选中一张照片')
      o.frameId = id === 'none' ? null : id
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
