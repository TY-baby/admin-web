import request from '@/utils/request'

// 查询用户在不同主播那里消费的钻石数，用于计算等级列表
export function listConsumeDiamond(query) {
  return request({
    url: '/money/consumeDiamond/list',
    method: 'get',
    params: query
  })
}

// 查询用户在不同主播那里消费的钻石数，用于计算等级详细
export function getConsumeDiamond(id) {
  return request({
    url: '/money/consumeDiamond/' + id,
    method: 'get'
  })
}

// 新增用户在不同主播那里消费的钻石数，用于计算等级
export function addConsumeDiamond(data) {
  return request({
    url: '/money/consumeDiamond',
    method: 'post',
    data: data
  })
}

// 修改用户在不同主播那里消费的钻石数，用于计算等级
export function updateConsumeDiamond(data) {
  return request({
    url: '/money/consumeDiamond',
    method: 'put',
    data: data
  })
}

// 删除用户在不同主播那里消费的钻石数，用于计算等级
export function delConsumeDiamond(id) {
  return request({
    url: '/money/consumeDiamond/' + id,
    method: 'delete'
  })
}
