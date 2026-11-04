import request from '@/utils/request'

// 查询塔罗牌历史记录营收比
export function tarbox() {
  return request({
    url: '/treasurebox/magictarrow/index',
    method: 'get',
    // params: query
  })
}
// 查询塔罗牌今日记录营收比
export function tarboxResult() {
  return request({
    url: '/treasurebox/magictarrow/tarboxResult',
    method: 'get',
    // params: query
  })
}
// 查询扭蛋机历史记录营收比
export function gashaponRevenueRatioHistory(){
  return request({
    url: '/treasurebox/magictarrow/gashaponRevenueRatioHistory',
    method: 'get'
  })
}
// 查询扭蛋机今日记录营收比
export function gashaponRevenueRatioNow(){
  return request({
    url: '/treasurebox/magictarrow/gashaponRevenueRatioNow',
    method: 'get'
  })
}
// 宝箱抽奖历史记录营收比
export function treasureboxRevenueRatioHistory(){
  return request({
    url: '/treasurebox/magictarrow/treasureboxRevenueRatioHistory',
    method: 'get'
  })
}
// 宝箱抽奖今日记录营收比
export function treasureboxRevenueRatioNow(){
  return request({
    url: '/treasurebox/magictarrow/treasureboxRevenueRatioNow',
    method: 'get'
  })
}


