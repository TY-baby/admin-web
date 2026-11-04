import request from '@/utils/request'

// 查询用户消息记录列表
export function listUsermessage(query) {
  return request({
    url: '/message/usermessage/list',
    method: 'get',
    params: query
  })
}

// 查询用户消息记录详细
export function getUsermessage(id) {
  return request({
    url: '/message/usermessage/' + id,
    method: 'get'
  })
}

// 新增用户消息记录
export function addUsermessage(data) {
  return request({
    url: '/message/usermessage',
    method: 'post',
    data: data
  })
}

// 修改用户消息记录
export function updateUsermessage(data) {
  return request({
    url: '/message/usermessage',
    method: 'put',
    data: data
  })
}

// 删除用户消息记录
export function delUsermessage(id) {
  return request({
    url: '/message/usermessage/' + id,
    method: 'delete'
  })
}
