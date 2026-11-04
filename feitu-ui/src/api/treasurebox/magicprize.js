import request from '@/utils/request'

// 查询魔法学院奖品列表
export function listMagicprize(query) {
  return request({
    url: '/treasurebox/magicprize/list',
    method: 'get',
    params: query
  })
}

// 查询魔法学院奖品详细
export function getMagicprize(id) {
  return request({
    url: '/treasurebox/magicprize/' + id,
    method: 'get'
  })
}

// 新增魔法学院奖品
export function addMagicprize(data) {
  return request({
    url: '/treasurebox/magicprize',
    method: 'post',
    data: data
  })
}

// 修改魔法学院奖品
export function updateMagicprize(data) {
  return request({
    url: '/treasurebox/magicprize',
    method: 'put',
    data: data
  })
}

// 删除魔法学院奖品
export function delMagicprize(id) {
  return request({
    url: '/treasurebox/magicprize/' + id,
    method: 'delete'
  })
}
