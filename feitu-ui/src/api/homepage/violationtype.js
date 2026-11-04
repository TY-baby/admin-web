import request from '@/utils/request'

// 查询违规类型列表
export function listViolationtype(query) {
  return request({
    url: '/homepage/violationtype/list',
    method: 'get',
    params: query
  })
}

// 查询违规类型详细
export function getViolationtype(id) {
  return request({
    url: '/homepage/violationtype/' + id,
    method: 'get'
  })
}

// 新增违规类型
export function addViolationtype(data) {
  return request({
    url: '/homepage/violationtype',
    method: 'post',
    data: data
  })
}

// 修改违规类型
export function updateViolationtype(data) {
  return request({
    url: '/homepage/violationtype',
    method: 'put',
    data: data
  })
}

// 删除违规类型
export function delViolationtype(id) {
  return request({
    url: '/homepage/violationtype/' + id,
    method: 'delete'
  })
}
