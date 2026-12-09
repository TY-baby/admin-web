<template>
  <div class="editor">
    <TopBar />
    <div class="editor-body">
      <SideTabs />
      <div class="panel-area">
        <PhotoPanel v-if="state.activeTab === 'photo'" />
        <MaskPanel v-else-if="state.activeTab === 'mask'" />
        <FramePanel v-else-if="state.activeTab === 'frame'" />
        <BgPanel v-else-if="state.activeTab === 'bg'" />
        <TextPanel v-else-if="state.activeTab === 'text'" />
        <DecorPanel v-else-if="state.activeTab === 'decor'" />
        <ArtPanel v-else-if="state.activeTab === 'art'" />
      </div>
      <CanvasStage>
        <PhotoToolbar @crop="cropId = $event" />
        <PageStrip />
      </CanvasStage>
      <div class="right-rail">
        <button class="rail-btn" @click="pagePanelOpen = !pagePanelOpen">换页</button>
        <div class="rail-rest"></div>
      </div>
      <PagePanel :open="pagePanelOpen" @close="pagePanelOpen = false" />
    </div>
    <CropOverlay v-if="cropId" :obj-id="cropId" @close="cropId = null" />
    <div v-if="state.toast" class="diy-toast">{{ state.toast }}</div>
  </div>
</template>

<script>
import { state, loadDraft, nextId } from '../store'
import { defaultPage } from '../editor/templates'
import { addPhotoObj } from '../editor/engine'
import TopBar from '../components/TopBar.vue'
import SideTabs from '../components/SideTabs.vue'
import CanvasStage from '../components/CanvasStage.vue'
import PhotoToolbar from '../components/PhotoToolbar.vue'
import PageStrip from '../components/PageStrip.vue'
import PagePanel from '../components/PagePanel.vue'
import CropOverlay from '../components/CropOverlay.vue'
import PhotoPanel from '../components/panels/PhotoPanel.vue'
import MaskPanel from '../components/panels/MaskPanel.vue'
import FramePanel from '../components/panels/FramePanel.vue'
import BgPanel from '../components/panels/BgPanel.vue'
import TextPanel from '../components/panels/TextPanel.vue'
import DecorPanel from '../components/panels/DecorPanel.vue'
import ArtPanel from '../components/panels/ArtPanel.vue'

let bootstrapped = false

export default {
  name: 'EditorView',
  components: {
    TopBar, SideTabs, CanvasStage, PhotoToolbar, PageStrip, PagePanel, CropOverlay,
    PhotoPanel, MaskPanel, FramePanel, BgPanel, TextPanel, DecorPanel, ArtPanel
  },
  data () {
    return { state, cropId: null, pagePanelOpen: false }
  },
  created () {
    if (!bootstrapped) {
      bootstrapped = true
      if (!loadDraft()) {
        state.pages = [defaultPage()]
        state.pageIndex = 0
      }
    }
    // 仅开发环境的自动化验证钩子：?diytest=1 注入一张程序生成的示例照片（槽 0 已有照片则跳过，避免叠图）
    if (process.env.NODE_ENV !== 'production' && /[?&]diytest=1/.test(window.location.search)) {
      const page = state.pages[state.pageIndex]
      const slotTaken = page.objects.some(o => o.kind === 'photo' && o.slotIndex === 0)
      if (!slotTaken) {
        const c = document.createElement('canvas')
        c.width = 800
        c.height = 1000
        const g = c.getContext('2d')
        g.fillStyle = '#87ceeb'
        g.fillRect(0, 0, 800, 1000)
        g.fillStyle = '#ffa500'
        g.beginPath()
        g.arc(400, 500, 200, 0, Math.PI * 2)
        g.fill()
        g.fillStyle = '#008000'
        g.fillRect(0, 800, 800, 200)
        const photo = { id: nextId('ph'), src: c.toDataURL('image/png'), w: 800, h: 1000, orient: 'v' }
        state.photos.push(photo)
        addPhotoObj(page, photo, 0)
      }
    }
  }
}
</script>

<style scoped>
.editor { height: 100%; display: flex; flex-direction: column; }
.editor-body { flex: 1; display: flex; position: relative; overflow: hidden; }
.panel-area { width: 250px; flex: none; border-right: 1px solid #ddd; overflow: hidden; }
.right-rail { width: 36px; flex: none; display: flex; flex-direction: column; }
.rail-btn {
  background: #2196f3;
  color: #fff;
  writing-mode: vertical-rl;
  letter-spacing: 6px;
  padding: 14px 0;
  font-size: 14px;
  font-weight: bold;
  width: 100%;
}
.rail-btn:hover { background: #1e88e5; }
.rail-rest { flex: 1; background: #d9d9d9; }
</style>
