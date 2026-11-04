import request from '@/utils/request'

// 查询人鱼游戏抽奖记录列表
export function listSeapeoplerecord(query) {
  return request({
    url: '/treasurebox/seapeoplerecord/list',
    method: 'get',
    params: query
  })
}

// 查询人鱼游戏抽奖记录详细
export function getSeapeoplerecord(id) {
  return request({
    url: '/treasurebox/seapeoplerecord/' + id,
    method: 'get'
  })
}

// 新增人鱼游戏抽奖记录
export function addSeapeoplerecord(data) {
  return request({
    url: '/treasurebox/seapeoplerecord',
    method: 'post',
    data: data
  })
}

// 修改人鱼游戏抽奖记录
export function updateSeapeoplerecord(data) {
  return request({
    url: '/treasurebox/seapeoplerecord',
    method: 'put',
    data: data
  })
}

// 删除人鱼游戏抽奖记录
export function delSeapeoplerecord(id) {
  return request({
    url: '/treasurebox/seapeoplerecord/' + id,
    method: 'delete'
  })
}
