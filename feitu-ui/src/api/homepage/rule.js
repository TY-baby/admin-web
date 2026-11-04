import request from '@/utils/request'

// 查询活动规则管理列表
export function listRule(query) {
  return request({
    url: '/homepage/rule/list',
    method: 'get',
    params: query
  })
}

// 查询活动规则管理详细
export function getRule(id) {
  return request({
    url: '/homepage/rule/' + id,
    method: 'get'
  })
}

// 新增活动规则管理
export function addRule(data) {
  return request({
    url: '/homepage/rule',
    method: 'post',
    data: data
  })
}

// 修改活动规则管理
export function updateRule(data) {
  return request({
    url: '/homepage/rule',
    method: 'put',
    data: data
  })
}

// 删除活动规则管理
export function delRule(id) {
  return request({
    url: '/homepage/rule/' + id,
    method: 'delete'
  })
}
