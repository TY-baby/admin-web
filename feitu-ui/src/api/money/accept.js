import request from '@/utils/request'

// 查询accept列表
export function listAccept(query) {
  return request({
    url: '/money/accept/list',
    method: 'get',
    params: query
  })
}

// 查询accept详细
export function getAccept(id) {
  return request({
    url: '/money/accept/' + id,
    method: 'get'
  })
}

// 新增accept
export function addAccept(data) {
  return request({
    url: '/money/accept',
    method: 'post',
    data: data
  })
}

// 修改accept
export function updateAccept(data) {
  return request({
    url: '/money/accept',
    method: 'put',
    data: data
  })
}

// 删除accept
export function delAccept(id) {
  return request({
    url: '/money/accept/' + id,
    method: 'delete'
  })
}
