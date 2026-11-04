import request from '@/utils/request'

// 查询vip管理列表
export function listVip(query) {
  return request({
    url: '/individuation/vip/list',
    method: 'get',
    params: query
  })
}

// 查询vip管理详细
export function getVip(vipId) {
  return request({
    url: '/individuation/vip/' + vipId,
    method: 'get'
  })
}

// 新增vip管理
export function addVip(data) {
  return request({
    url: '/individuation/vip',
    method: 'post',
    data: data
  })
}

// 修改vip管理
export function updateVip(data) {
  return request({
    url: '/individuation/vip',
    method: 'put',
    data: data
  })
}

// 删除vip管理
export function delVip(vipId) {
  return request({
    url: '/individuation/vip/' + vipId,
    method: 'delete'
  })
}
