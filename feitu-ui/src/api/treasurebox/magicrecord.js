import request from '@/utils/request'

// 查询魔法学院玩法抽奖记录列表
export function listMagicrecord(query) {
  return request({
    url: '/treasurebox/magicrecord/list',
    method: 'get',
    params: query
  })
}

// 查询魔法学院玩法抽奖记录详细
export function getMagicrecord(id) {
  return request({
    url: '/treasurebox/magicrecord/' + id,
    method: 'get'
  })
}

// 新增魔法学院玩法抽奖记录
export function addMagicrecord(data) {
  return request({
    url: '/treasurebox/magicrecord',
    method: 'post',
    data: data
  })
}

// 修改魔法学院玩法抽奖记录
export function updateMagicrecord(data) {
  return request({
    url: '/treasurebox/magicrecord',
    method: 'put',
    data: data
  })
}

// 删除魔法学院玩法抽奖记录
export function delMagicrecord(id) {
  return request({
    url: '/treasurebox/magicrecord/' + id,
    method: 'delete'
  })
}
