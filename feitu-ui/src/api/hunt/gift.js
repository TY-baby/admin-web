import request from '@/utils/request'

// 查询幸运夺宝-奖品列表
export function listGift(query) {
  return request({
    url: '/lucky_hunt_gift/page',
    method: 'get',
    params: query
  })
}

export function getGiftList(){
  return request({
    url: '/gift/gift/getList',
    method: 'get',
  })
}
export function getHuntList(){
  return request({
    url: '/lucky_hunt/list',
    method: 'get',
  })
}

// 查询幸运夺宝-奖品详细
export function getGift(id) {
  return request({
    url: '/lucky_hunt_gift/' + id,
    method: 'get'
  })
}

// 新增幸运夺宝-奖品
export function addGift(data) {
  return request({
    url: '/lucky_hunt_gift/save',
    method: 'post',
    data: data
  })
}

// 修改幸运夺宝-奖品
export function updateGift(data) {
  return request({
    url: '/lucky_hunt_gift',
    method: 'put',
    data: data
  })
}

// 删除幸运夺宝-奖品
export function delGift(id) {
  return request({
    url: '/lucky_hunt_gift/remove/' + id,
    method: 'delete'
  })
}
export function delGifts(ids) {
  return request({
    url: '/lucky_hunt_gift/remove_batch/' + ids,
    method: 'delete'
  })
}
