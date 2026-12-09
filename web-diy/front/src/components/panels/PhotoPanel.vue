<template>
  <div class="panel photo-panel">
    <div class="panel-head">
      <label class="btn-salmon">
        添加照片
        <input type="file" accept="image/*" multiple hidden @change="onFiles" />
      </label>
      <button class="btn-salmon" @click="onSmart">智能排版</button>
      <div class="tip-magenta">
        建议：横版{{ slotStats.h }}张、竖版{{ slotStats.v }}张、合计{{ slotStats.total }}张<br />
        页面中待填充照片框：{{ slotStats.total }}张
      </div>
    </div>
    <div class="photo-grid thin-scroll">
      <div
        v-for="p in visiblePhotos"
        :key="p.id"
        class="photo-cell"
        :title="'点击放入页面（' + (p.orient === 'h' ? '横版' : '竖版') + '）'"
        @click="onPick(p)"
      >
        <img :src="p.src" />
        <span v-if="usedCount(p.id)" class="used-badge">{{ usedCount(p.id) }}</span>
      </div>
      <div v-if="!visiblePhotos.length" class="empty-tip">
        暂无照片，点击「添加照片」上传
      </div>
    </div>
    <div class="panel-foot">
      <div class="tip-magenta">
        已添加：横版{{ photoStats.h }}张、竖版{{ photoStats.v }}张、合计{{ photoStats.total }}张
      </div>
      <label class="hide-used">
        <input type="checkbox" v-model="state.hideUsed" /> 隐藏已使用
      </label>
    </div>
  </div>
</template>

<script>
import { state, currentPage, readPhotoFile, usedCount, slotStats, photoStats, toast } from '../../store'
import { addPhotoObj, smartLayout } from '../../editor/engine'
import { docChange } from '../../bus'

export default {
  name: 'PhotoPanel',
  data () {
    return { state }
  },
  computed: {
    slotStats () { return slotStats() },
    photoStats () { return photoStats() },
    visiblePhotos () {
      return state.hideUsed ? state.photos.filter(p => !usedCount(p.id)) : state.photos
    }
  },
  methods: {
    usedCount,
    async onFiles (e) {
      const files = Array.from(e.target.files || [])
      for (const f of files) {
        try {
          const photo = await readPhotoFile(f)
          state.photos.push(photo)
        } catch (err) {
          toast('图片读取失败：' + f.name)
        }
      }
      e.target.value = ''
      if (files.length) toast('已添加 ' + files.length + ' 张照片')
    },
    onPick (p) {
      const page = currentPage()
      const filled = new Set(page.objects.filter(o => o.kind === 'photo' && o.slotIndex != null).map(o => o.slotIndex))
      const wantH = p.orient === 'h'
      let idx = page.slots.findIndex((s, i) => !filled.has(i) && (s.w >= s.h) === wantH)
      if (idx < 0) idx = page.slots.findIndex((s, i) => !filled.has(i))
      addPhotoObj(page, p, idx >= 0 ? idx : null)
      docChange()
    },
    onSmart () {
      if (!state.photos.length) return toast('请先添加照片')
      const n = smartLayout(currentPage(), state.photos)
      docChange()
      toast(n ? '智能排版完成，填充 ' + n + ' 个照片框' : '没有可填充的空照片框')
    }
  }
}
</script>

<style scoped>
.panel { display: flex; flex-direction: column; height: 100%; background: #f2f2f2; }
.panel-head { background: #fff; padding: 12px 10px; text-align: center; }
.panel-head .btn-salmon { margin: 0 6px 8px; }
.photo-grid {
  flex: 1;
  overflow-y: auto;
  padding: 10px;
  display: flex;
  flex-wrap: wrap;
  align-content: flex-start;
  gap: 8px;
}
.photo-cell {
  position: relative;
  width: 96px;
  height: 96px;
  border: 1px solid #ddd;
  background: #fff;
  cursor: pointer;
  overflow: hidden;
}
.photo-cell:hover { border-color: #2196f3; }
.photo-cell img { width: 100%; height: 100%; object-fit: cover; display: block; }
.used-badge {
  position: absolute;
  top: 3px;
  right: 3px;
  min-width: 18px;
  height: 18px;
  border-radius: 9px;
  background: #2eb82e;
  color: #fff;
  font-size: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 4px;
}
.empty-tip { color: #999; padding: 20px 6px; line-height: 1.8; }
.panel-foot { background: #fff; padding: 8px 10px; text-align: center; }
.hide-used { display: inline-flex; align-items: center; gap: 4px; margin-top: 4px; color: #666; cursor: pointer; }
</style>
