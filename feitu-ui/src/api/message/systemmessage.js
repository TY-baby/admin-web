import request from '@/utils/request'

// 查询系统消息保存列表
export function listSystemmessage(query) {
  return request({
    url: '/message/systemmessage/list',
    method: 'get',
    params: query
  })
}

// 查询系统消息保存详细
export function getSystemmessage(id) {
  return request({
    url: '/message/systemmessage/' + id,
    method: 'get'
  })
}

// 新增系统消息保存
export function addSystemmessage(data) {
  return request({
    url: '/message/systemmessage',
    method: 'post',
    data: data
  })
}

// 修改系统消息保存
export function updateSystemmessage(data) {
  return request({
    url: '/message/systemmessage',
    method: 'put',
    data: data
  })
}

// 删除系统消息保存
export function delSystemmessage(id) {
  return request({
    url: '/message/systemmessage/' + id,
    method: 'delete'
  })
}
