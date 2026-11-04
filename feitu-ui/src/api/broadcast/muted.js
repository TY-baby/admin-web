import request from '@/utils/request'

// 查询禁言记录列表
export function listMuted(query) {
  return request({
    url: '/broadcast/muted/list',
    method: 'get',
    params: query
  })
}

// 查询禁言记录详细
export function getMuted(mutedId) {
  return request({
    url: '/broadcast/muted/' + mutedId,
    method: 'get'
  })
}

// 新增禁言记录
export function addMuted(data) {
  return request({
    url: '/broadcast/muted',
    method: 'post',
    data: data
  })
}

// 修改禁言记录
export function updateMuted(data) {
  return request({
    url: '/broadcast/muted',
    method: 'put',
    data: data
  })
}

// 删除禁言记录
export function delMuted(mutedId) {
  return request({
    url: '/broadcast/muted/' + mutedId,
    method: 'delete'
  })
}
