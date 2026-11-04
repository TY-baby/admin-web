import request from '@/utils/request'

// 查询贵族消费记录列表
export function listPurchase(query) {
  return request({
    url: '/noble/purchase/list',
    method: 'get',
    params: query
  })
}

// 查询贵族消费记录详细
export function getPurchase(purchaseId) {
  return request({
    url: '/noble/purchase/' + purchaseId,
    method: 'get'
  })
}

// 新增贵族消费记录
export function addPurchase(data) {
  return request({
    url: '/noble/purchase',
    method: 'post',
    data: data
  })
}

// 修改贵族消费记录
export function updatePurchase(data) {
  return request({
    url: '/noble/purchase',
    method: 'put',
    data: data
  })
}

// 删除贵族消费记录
export function delPurchase(purchaseId) {
  return request({
    url: '/noble/purchase/' + purchaseId,
    method: 'delete'
  })
}
