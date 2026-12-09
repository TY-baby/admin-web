<template>
  <div class="works-view">
    <div class="tpl-top">
      <button class="btn-line" @click="$router.push('/2')">返回</button>
      <div class="tpl-title">我的作品</div>
      <span class="spacer"></span>
    </div>
    <div class="works-body thin-scroll">
      <div v-if="loading" class="empty">加载中...</div>
      <div v-else-if="!list.length" class="empty">
        暂无保存的作品，去编辑器点击「没设计完，保存」试试
      </div>
      <div v-else class="works-grid">
        <div v-for="w in list" :key="w.id" class="work-card">
          <img :src="w.thumb" />
          <div class="work-name">{{ w.name }}</div>
          <div class="work-time">{{ w.updated_at }}</div>
          <div class="work-ops">
            <button class="btn-line green" @click="open(w)">继续编辑</button>
            <button class="btn-line" @click="del(w)">删除</button>
          </div>
        </div>
      </div>
    </div>
    <div v-if="state.toast" class="diy-toast">{{ state.toast }}</div>
  </div>
</template>

<script>
import { state, toast, saveDraft, clearDraft } from '../store'
import { api } from '../api'
import { bus } from '../bus'

export default {
  name: 'WorksView',
  data () {
    return { state, list: [], loading: true }
  },
  async mounted () {
    try {
      this.list = await api.listWorks()
    } catch (e) {
      toast('加载作品失败：' + e.message)
    }
    this.loading = false
  },
  methods: {
    async open (w) {
      try {
        const full = await api.getWork(w.id)
        const d = full.data
        state.pages = d.pages
        state.photos = d.photos || []
        state.pageIndex = 0
        state.workId = full.id
        state.workName = full.name
        state.templateId = d.templateId || null
        state.selectedId = null
        // 大作品超出 localStorage 配额时草稿存不下：清掉旧草稿，
        // 避免 Editor 首开 loadDraft 用旧布局覆盖刚加载的作品
        if (!saveDraft()) clearDraft()
        bus.$emit('page-change')
        this.$router.push('/2')
      } catch (e) {
        toast('打开作品失败：' + e.message)
      }
    },
    async del (w) {
      if (!window.confirm('删除作品「' + w.name + '」？')) return
      try {
        await api.deleteWork(w.id)
        this.list = this.list.filter(x => x.id !== w.id)
        if (state.workId === w.id) state.workId = null
        toast('已删除')
      } catch (e) {
        toast('删除失败：' + e.message)
      }
    }
  }
}
</script>

<style scoped>
.works-view { height: 100%; display: flex; flex-direction: column; background: #f7f8fa; }
.tpl-top {
  height: 52px;
  background: #fff;
  border-bottom: 1px solid #e5e5e5;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 12px;
  flex: none;
}
.tpl-title { font-size: 14px; }
.spacer { width: 64px; }
.works-body { flex: 1; overflow-y: auto; padding: 20px; }
.empty { color: #999; text-align: center; padding: 60px 0; line-height: 2; }
.works-grid { display: flex; flex-wrap: wrap; gap: 18px; }
.work-card {
  width: 180px;
  background: #fff;
  border: 1px solid #ddd;
  padding: 10px;
  text-align: center;
}
.work-card img { width: 160px; height: 202px; object-fit: cover; border: 1px solid #eee; }
.work-name { margin-top: 6px; color: #333; }
.work-time { color: #999; font-size: 11px; margin: 2px 0 8px; }
.work-ops { display: flex; gap: 6px; justify-content: center; }
.work-ops .btn-line { padding: 4px 8px; font-size: 12px; }
</style>
