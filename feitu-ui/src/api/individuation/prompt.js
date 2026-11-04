import request from '@/utils/request'

// 查询青少年模式提示语列表
export function listPrompt(query) {
  return request({
    url: '/individuation/prompt/list',
    method: 'get',
    params: query
  })
}

// 查询青少年模式提示语详细
export function getPrompt(promptId) {
  return request({
    url: '/individuation/prompt/' + promptId,
    method: 'get'
  })
}

// 新增青少年模式提示语
export function addPrompt(data) {
  return request({
    url: '/individuation/prompt',
    method: 'post',
    data: data
  })
}

// 修改青少年模式提示语
export function updatePrompt(data) {
  return request({
    url: '/individuation/prompt',
    method: 'put',
    data: data
  })
}

// 删除青少年模式提示语
export function delPrompt(promptId) {
  return request({
    url: '/individuation/prompt/' + promptId,
    method: 'delete'
  })
}
