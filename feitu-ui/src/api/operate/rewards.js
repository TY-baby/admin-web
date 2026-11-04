import request from '@/utils/request'

// 查询broadcast_room_rewards列表
export function listRewards(query) {
  return request({
    url: '/operate/rewards/list',
    method: 'get',
    params: query
  })
}

// 查询broadcast_room_rewards详细
export function getRewards(id) {
  return request({
    url: '/operate/rewards/' + id,
    method: 'get'
  })
}

// 新增broadcast_room_rewards
export function addRewards(data) {
  return request({
    url: '/operate/rewards',
    method: 'post',
    data: data
  })
}

// 修改broadcast_room_rewards
export function updateRewards(data) {
  return request({
    url: '/operate/rewards',
    method: 'put',
    data: data
  })
}

// 删除broadcast_room_rewards
export function delRewards(id) {
  return request({
    url: '/operate/rewards/' + id,
    method: 'delete'
  })
}
