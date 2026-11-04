import request from '@/utils/request'

// 查询申请麦序列表
export function listRequest(query) {
  return request({
    url: '/broadcast/request/list',
    method: 'get',
    params: query
  })
}

// 查询申请麦序详细
export function getRequest(requestId) {
  return request({
    url: '/broadcast/request/' + requestId,
    method: 'get'
  })
}

// 新增申请麦序
export function addRequest(data) {
  return request({
    url: '/broadcast/request',
    method: 'post',
    data: data
  })
}

// 修改申请麦序
export function updateRequest(data) {
  return request({
    url: '/broadcast/request',
    method: 'put',
    data: data
  })
}

// 删除申请麦序
export function delRequest(requestId) {
  return request({
    url: '/broadcast/request/' + requestId,
    method: 'delete'
  })
}
