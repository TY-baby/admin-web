<template>
  <div class="tpl-view">
    <div class="tpl-top">
      <button class="btn-line" @click="$router.push('/2')">返回</button>
      <div class="tpl-title">选择模板：{{ state.product.name }}</div>
      <button class="btn-line" @click="$router.push('/works')">我的作品</button>
    </div>
    <div class="tpl-body">
      <div class="tpl-cats thin-scroll">
        <div
          v-for="c in cats"
          :key="c"
          class="cat"
          :class="{ on: c === activeCat }"
          @click="pickCat(c)"
        >{{ c }}</div>
      </div>
      <div class="tpl-main thin-scroll">
        <div class="tpl-grid">
          <div v-for="t in visible" :key="t.id" class="tpl-card" @click="apply(t)">
            <img v-if="thumbs[t.id]" :src="thumbs[t.id]" />
            <div v-else class="ph">加载中</div>
            <div class="tpl-name">{{ t.name }}</div>
            <div class="tpl-count">照片数:{{ t.slots.length }}</div>
          </div>
        </div>
        <div class="more">
          <a v-if="rest > 0" href="javascript:;" @click="limit += 12">点我加载更多：还有{{ rest }}</a>
          <span v-else class="no-more">该分类模板已全部加载</span>
        </div>
      </div>
    </div>
    <div v-if="state.toast" class="diy-toast">{{ state.toast }}</div>
  </div>
</template>

<script>
import { state, currentPage, toast, saveDraft } from '../store'
import { CATEGORIES, TEMPLATES, templateToPage } from '../editor/templates'
import { engine } from '../editor/engine'
import { bus } from '../bus'

const thumbCache = {}

export default {
  name: 'TemplatesView',
  data () {
    return {
      state,
      cats: CATEGORIES,
      activeCat: CATEGORIES[0],
      limit: 12,
      thumbs: {}
    }
  },
  computed: {
    list () {
      return TEMPLATES.filter(t => t.cat === this.activeCat)
    },
    visible () {
      return this.list.slice(0, this.limit)
    },
    rest () {
      return Math.max(0, this.list.length - this.limit)
    }
  },
  watch: {
    visible: {
      immediate: true,
      handler () { this.makeThumbs() }
    }
  },
  methods: {
    pickCat (c) {
      this.activeCat = c
      this.limit = 12
    },
    async makeThumbs () {
      for (const t of this.visible) {
        if (thumbCache[t.id]) {
          this.$set(this.thumbs, t.id, thumbCache[t.id])
          continue
        }
        const url = await engine.thumb(templateToPage(t), 150)
        thumbCache[t.id] = url
        this.$set(this.thumbs, t.id, url)
      }
    },
    apply (t) {
      const page = currentPage()
      const hasPhoto = page.objects.some(o => o.kind === 'photo')
      if (hasPhoto && !window.confirm('更换模板将清空当前页的照片与编辑内容，继续？')) return
      const np = templateToPage(t)
      const idx = state.pageIndex
      state.pages.splice(idx, 1, np)
      state.templateId = t.id
      state.selectedId = null
      saveDraft()
      bus.$emit('page-change')
      toast('已应用模板：' + t.name)
      this.$router.push('/2')
    }
  }
}
</script>

<style scoped>
.tpl-view { height: 100%; display: flex; flex-direction: column; background: #f7f8fa; }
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
.tpl-title { font-size: 14px; color: #333; }
.tpl-body { flex: 1; display: flex; overflow: hidden; }
.tpl-cats { width: 160px; flex: none; background: #ececec; overflow-y: auto; border-right: 1px solid #ddd; }
.cat {
  padding: 14px 8px;
  text-align: center;
  font-size: 12px;
  color: #444;
  border-bottom: 1px solid #dcdcdc;
  cursor: pointer;
}
.cat:hover { background: #e2e2e2; }
.cat.on { background: #fff; color: #222; font-weight: bold; }
.tpl-main { flex: 1; overflow-y: auto; padding: 16px; }
.tpl-grid { display: flex; flex-wrap: wrap; gap: 16px; }
.tpl-card { width: 150px; cursor: pointer; text-align: center; }
.tpl-card img {
  width: 150px;
  height: 189px;
  object-fit: cover;
  background: #fff;
  border: 1px solid #ddd;
  display: block;
}
.tpl-card:hover img { border-color: #2196f3; box-shadow: 0 2px 8px rgba(33, 150, 243, 0.3); }
.ph {
  width: 150px;
  height: 189px;
  background: #fff;
  border: 1px solid #ddd;
  color: #bbb;
  display: flex;
  align-items: center;
  justify-content: center;
}
.tpl-name { margin-top: 4px; color: #555; }
.tpl-count { margin-top: 2px; color: #999; font-size: 12px; }
.more { text-align: center; padding: 20px 0; }
.more a { color: #2196f3; font-size: 13px; }
.no-more { color: #bbb; }
</style>
