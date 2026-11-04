import request from '@/utils/request'

// 查询拥有的贵族列表
export function listPurchase(query) {
  return request({
    url: '/noble/myPurchase/list',
    method: 'get',
    params: query
  })
}

// 查询拥有的贵族详细
export function getPurchase(id) {
  return request({
    url: '/noble/myPurchase/' + id,
    method: 'get'
  })
}

// 新增拥有的贵族
export function addPurchase(data) {
  return request({
    url: '/noble/myPurchase',
    method: 'post',
    data: data
  })
}

// 修改拥有的贵族
export function updatePurchase(data) {
  return request({
    url: '/noble/myPurchase',
    method: 'put',
    data: data
  })
}

// 删除拥有的贵族
export function delPurchase(id) {
  return request({
    url: '/noble/myPurchase/' + id,
    method: 'delete'
  })
}
