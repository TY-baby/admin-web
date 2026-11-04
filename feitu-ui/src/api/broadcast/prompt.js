import request from '@/utils/request'

// 查询提示语列表
export function listPrompt(query) {
  return request({
    url: '/broadcast/prompt/list',
    method: 'get',
    params: query
  })
}

// 查询提示语详细
export function getPrompt(promeptId) {
  return request({
    url: '/broadcast/prompt/' + promeptId,
    method: 'get'
  })
}

// 状态修改
export function changePromeptStatus(promeptId, promeptStatus) {
  const data = {
    promeptId,
    promeptStatus
  }
  return request({
    url: '/broadcast/prompt/changeStatus',
    method: 'put',
    data: data
  })
}

// 新增提示语
export function addPrompt(data) {
  return request({
    url: '/broadcast/prompt',
    method: 'post',
    data: data
  })
}

// 修改提示语
export function updatePrompt(data) {
  return request({
    url: '/broadcast/prompt',
    method: 'put',
    data: data
  })
}

// 删除提示语
export function delPrompt(promeptId) {
  return request({
    url: '/broadcast/prompt/' + promeptId,
    method: 'delete'
  })
}
