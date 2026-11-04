import request from '@/utils/request'

// 查询宝箱列表
export function listTreasurebox(query) {
  return request({
    url: '/treasurebox/treasurebox/list',
    method: 'get',
    params: query
  })
}

// 查询宝箱详细
export function getTreasurebox(id) {
  return request({
    url: '/treasurebox/treasurebox/' + id,
    method: 'get'
  })
}

// 根据宝箱id查询宝箱中的礼物
export function getBoxgifts(id){
  return request({
    url :'/treasurebox/boxgift/boxlist/' + id,
    method: 'get'
  })
}
// 新增宝箱
export function addTreasurebox(data) {
  return request({
    url: '/treasurebox/treasurebox',
    method: 'post',
    data: data
  })
}

// 修改宝箱
export function updateTreasurebox(data) {
  return request({
    url: '/treasurebox/treasurebox',
    method: 'put',
    data: data
  })
}

// 删除宝箱
export function delTreasurebox(id) {
  return request({
    url: '/treasurebox/treasurebox/' + id,
    method: 'delete'
  })
}

// 奖池初始化
export function Initialize(id){
  return request({
    url: '/treasurebox/treasurebox/' + id,
    method: 'post',
  })
}

// 抽奖
export function doDrawPrize(id){
  return request({
    url: '/treasurebox/lottery/getLottery/' + id,
    method: 'post',
  })
}
