import Vue from 'vue'
// 组件间事件总线：doc-change / select / crop / refresh-thumbs
export const bus = new Vue()

export function docChange (reselectId) {
  bus.$emit('doc-change', reselectId)
}
