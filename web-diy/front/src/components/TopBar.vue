<template>
  <div class="topbar">
    <button class="btn-line" @click="$router.push('/3')">更换模板</button>
    <div class="topbar-mid">
      <button class="btn-line" @click="onFitAll">照片一键全显</button>
      <button class="btn-line" :class="{ active: state.sortMode }" @click="toggleSort">内页排序</button>
    </div>
    <div class="topbar-right">
      <button class="btn-line green" @click="onSave">没设计完，保存</button>
      <button class="btn-line" @click="onSubmit">设计完了，提交</button>
    </div>
  </div>
</template>

<script>
import { state, currentPage, toast, saveDraft } from '../store'
import { fitAll, engine, downloadDataUrl } from '../editor/engine'
import { docChange } from '../bus'
import { api } from '../api'

export default {
  name: 'TopBar',
  data () {
    return { state }
  },
  methods: {
    onFitAll () {
      fitAll(currentPage())
      docChange()
      toast('已将本页照片全部设为全显')
    },
    toggleSort () {
      state.sortMode = !state.sortMode
      if (state.sortMode) toast('排序模式：拖动底部页缩略图调整顺序')
    },
    async onSave () {
      try {
        const thumb = await engine.thumb(currentPage(), 200)
        const data = {
          pages: state.pages,
          photos: state.photos,
          templateId: state.templateId,
          product: state.product
        }
        const res = await api.saveWork({
          id: state.workId,
          name: state.workName,
          thumb,
          data
        })
        state.workId = res.id
        saveDraft()
        toast('保存成功，可在「我的作品」中继续编辑')
      } catch (e) {
        toast('保存失败：' + e.message)
      }
    },
    async onSubmit () {
      if (!window.confirm('确认提交当前设计？提交后将进入制作流程，并把每一页导出为 PNG 图片下载到本地。')) return
      let submitMsg = '提交成功！'
      try {
        const thumb = await engine.thumb(currentPage(), 200)
        await api.submit({
          workId: state.workId,
          name: state.workName,
          thumb,
          pageCount: state.pages.length,
          data: { pages: state.pages, product: state.product }
        })
      } catch (e) {
        submitMsg = '提交失败：' + e.message + '（仍为你下载 PNG）'
      }
      // 逐页导出高清 PNG 并触发浏览器下载（多页间隔触发，避免被拦截）
      try {
        const base = state.workName || '我的设计'
        for (let i = 0; i < state.pages.length; i++) {
          const url = await engine.exportPng(state.pages[i], 2)
          downloadDataUrl(url, base + '_第' + (i + 1) + '页.png')
          if (i < state.pages.length - 1) await new Promise(r => setTimeout(r, 400))
        }
        toast(submitMsg + '已下载 ' + state.pages.length + ' 页 PNG 图片')
      } catch (e) {
        toast(submitMsg + 'PNG 导出失败：' + e.message)
      }
    }
  }
}
</script>

<style scoped>
.topbar {
  height: 52px;
  background: #fff;
  border-bottom: 1px solid #e5e5e5;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 12px;
  flex: none;
}
.topbar-mid { display: flex; gap: 10px; }
.topbar-right { display: flex; gap: 10px; }
</style>
