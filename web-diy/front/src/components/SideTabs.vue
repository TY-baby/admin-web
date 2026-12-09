<template>
  <div class="side-tabs">
    <div
      v-for="t in tabs"
      :key="t.id"
      class="tab"
      :class="{ active: state.activeTab === t.id }"
      @click="state.activeTab = t.id"
    >{{ t.name }}</div>
    <div class="tab-rest"></div>
  </div>
</template>

<script>
import { state } from '../store'

export default {
  name: 'SideTabs',
  data () {
    return {
      state,
      tabs: [
        { id: 'photo', name: '照片' },
        { id: 'mask', name: '蒙版' },
        { id: 'frame', name: '边框' },
        { id: 'bg', name: '背景' },
        { id: 'text', name: '文字' },
        { id: 'decor', name: '装饰' },
        { id: 'art', name: '艺术字' }
      ]
    }
  }
}
</script>

<style scoped>
.side-tabs {
  width: 64px;
  flex: none;
  background: #2196f3;
  display: flex;
  flex-direction: column;
}
.tab {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 14px;
  font-weight: bold;
  cursor: pointer;
  border-bottom: 1px solid rgba(255, 255, 255, 0.25);
}
.tab:hover { background: #1e88e5; }
.tab.active { background: #f2f2f2; color: #2196f3; }
.tab-rest { flex: 1; background: #d9d9d9; }
</style>
