import request from '@/utils/request'

// 查询标签列表
export function listLabel(query) {
  return request({
    url: '/broadcast/label/list',
    method: 'get',
    params: query
  })
}

// 查询标签详细
export function getLabel(labelId) {
  return request({
    url: '/broadcast/label/' + labelId,
    method: 'get'
  })
}

// 新增标签
export function addLabel(data) {
  return request({
    url: '/broadcast/label',
    method: 'post',
    data: data
  })
}

// 修改标签
export function updateLabel(data) {
  return request({
    url: '/broadcast/label',
    method: 'put',
    data: data
  })
}

// 删除标签
export function delLabel(labelId) {
  return request({
    url: '/broadcast/label/' + labelId,
    method: 'delete'
  })
}
