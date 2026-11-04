import request from '@/utils/request'

// 查询vip购买历史记录列表
export function listUserviplog(query) {
  return request({
    url: '/individuation/userviplog/list',
    method: 'get',
    params: query
  })
}

// 查询vip购买历史记录详细
export function getUserviplog(userVipId) {
  return request({
    url: '/individuation/userviplog/' + userVipId,
    method: 'get'
  })
}

// 新增vip购买历史记录
export function addUserviplog(data) {
  return request({
    url: '/individuation/userviplog',
    method: 'post',
    data: data
  })
}

// 修改vip购买历史记录
export function updateUserviplog(data) {
  return request({
    url: '/individuation/userviplog',
    method: 'put',
    data: data
  })
}

// 删除vip购买历史记录
export function delUserviplog(userVipId) {
  return request({
    url: '/individuation/userviplog/' + userVipId,
    method: 'delete'
  })
}
