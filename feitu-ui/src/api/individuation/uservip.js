import request from '@/utils/request'

// 查询vip购买记录列表
export function listUservip(query) {
  return request({
    url: '/individuation/uservip/list',
    method: 'get',
    params: query
  })
}

// 查询vip购买记录详细
export function getUservip(userVipId) {
  return request({
    url: '/individuation/uservip/' + userVipId,
    method: 'get'
  })
}

// 新增vip购买记录
export function addUservip(data) {
  return request({
    url: '/individuation/uservip',
    method: 'post',
    data: data
  })
}

// 修改vip购买记录
export function updateUservip(data) {
  return request({
    url: '/individuation/uservip',
    method: 'put',
    data: data
  })
}

// 删除vip购买记录
export function delUservip(userVipId) {
  return request({
    url: '/individuation/uservip/' + userVipId,
    method: 'delete'
  })
}
