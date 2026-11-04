import request from '@/utils/request'

// 查询动态列表
export function listTrends(query) {
  return request({
    url: '/trends/trends/list',
    method: 'get',
    params: query
  })
}

// 查询动态详细
export function getTrends(trendsId) {
  return request({
    url: '/trends/trends/' + trendsId,
    method: 'get'
  })
}

// 新增动态
export function addTrends(data) {
  return request({
    url: '/trends/trends',
    method: 'post',
    data: data
  })
}

// 修改动态
export function updateTrends(data) {
  return request({
    url: '/trends/trends',
    method: 'put',
    data: data
  })
}

// 删除动态
export function delTrends(trendsId) {
  return request({
    url: '/trends/trends/' + trendsId,
    method: 'delete'
  })
}
