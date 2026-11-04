import request from '@/utils/request'

// 查询酷币列表
export function listCoin(query) {
  return request({
    url: '/money/coin/list',
    method: 'get',
    params: query
  })
}

// 查询酷币详细
export function getCoin(id) {
  return request({
    url: '/money/coin/' + id,
    method: 'get'
  })
}

// 新增酷币
export function addCoin(data) {
  return request({
    url: '/money/coin',
    method: 'post',
    data: data
  })
}

// 修改酷币
export function updateCoin(data) {
  return request({
    url: '/money/coin',
    method: 'put',
    data: data
  })
}

// 删除酷币
export function delCoin(id) {
  return request({
    url: '/money/coin/' + id,
    method: 'delete'
  })
}
