import request from '@/utils/request'

// 查询装扮购买记录列表
export function listPurchase(query) {
  return request({
    url: '/titivate/purchase/list',
    method: 'get',
    params: query
  })
}

// 查询装扮购买记录详细
export function getPurchase(id) {
  return request({
    url: '/titivate/purchase/' + id,
    method: 'get'
  })
}

// 新增装扮购买记录
export function addPurchase(data) {
  return request({
    url: '/titivate/purchase',
    method: 'post',
    data: data
  })
}

// 修改装扮购买记录
export function updatePurchase(data) {
  return request({
    url: '/titivate/purchase',
    method: 'put',
    data: data
  })
}

// 删除装扮购买记录
export function delPurchase(id) {
  return request({
    url: '/titivate/purchase/' + id,
    method: 'delete'
  })
}
