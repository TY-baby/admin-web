import request from '@/utils/request'

// 查询个人信息人工审核列表
export function listExamine(query) {
  return request({
    url: '/examine/examine/list',
    method: 'get',
    params: query
  })
}

// 查询个人信息人工审核详细
export function getExamine(id) {
  return request({
    url: '/examine/examine/' + id,
    method: 'get'
  })
}

// 新增个人信息人工审核
export function addExamine(data) {
  return request({
    url: '/examine/examine',
    method: 'post',
    data: data
  })
}

// 修改个人信息人工审核
export function updateExamine(data) {
  return request({
    url: '/examine/examine',
    method: 'put',
    data: data
  })
}

// 删除个人信息人工审核
export function delExamine(id) {
  return request({
    url: '/examine/examine/' + id,
    method: 'delete'
  })
}
