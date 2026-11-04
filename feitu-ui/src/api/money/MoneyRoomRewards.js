import request from '@/utils/request'

// 查询房间奖励与返点列表
export function listMoneyRoomRewards(query) {
  return request({
    url: '/money/MoneyRoomRewards/list',
    method: 'get',
    params: query
  })
}

// 查询房间奖励与返点详细
export function getMoneyRoomRewards(id) {
  return request({
    url: '/money/MoneyRoomRewards/' + id,
    method: 'get'
  })
}

// 新增房间奖励与返点
export function addMoneyRoomRewards(data) {
  return request({
    url: '/money/MoneyRoomRewards',
    method: 'post',
    data: data
  })
}

// 修改房间奖励与返点
export function updateMoneyRoomRewards(data) {
  return request({
    url: '/money/MoneyRoomRewards',
    method: 'put',
    data: data
  })
}

// 删除房间奖励与返点
export function delMoneyRoomRewards(id, flag) {
  return request({
    url: '/money/MoneyRoomRewards/' + id + "/" + flag,
    method: 'delete'
  })
}
