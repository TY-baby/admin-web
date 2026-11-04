import request from '@/utils/request'

// 查询工会申请列表
export function listUnion(query) {
  return request({
    url: '/unionApplication/union/list',
    method: 'get',
    params: query
  })
}

// 查询工会申请详细
export function getUnion(unionApplicationId) {
  return request({
    url: '/unionApplication/union/' + unionApplicationId,
    method: 'get'
  })
}

// 新增工会申请
export function addUnion(data) {
  return request({
    url: '/unionApplication/union',
    method: 'post',
    data: data
  })
}

// 修改工会申请
export function updateUnion(data) {
  return request({
    url: '/unionApplication/union',
    method: 'put',
    data: data
  })
}

// 删除工会申请
export function delUnion(unionApplicationId) {
  return request({
    url: '/unionApplication/union/' + unionApplicationId,
    method: 'delete'
  })
}
