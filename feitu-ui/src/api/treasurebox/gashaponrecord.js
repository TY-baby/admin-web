import request from '@/utils/request'

// 查询扭蛋机抽奖记录列表
export function listGashaponrecord(query) {
  return request({
    url: '/treasurebox/gashaponrecord/list',
    method: 'get',
    params: query
  })
}

// 查询扭蛋机抽奖记录详细
export function getGashaponrecord(id) {
  return request({
    url: '/treasurebox/gashaponrecord/' + id,
    method: 'get'
  })
}

// 新增扭蛋机抽奖记录
export function addGashaponrecord(data) {
  return request({
    url: '/treasurebox/gashaponrecord',
    method: 'post',
    data: data
  })
}

// 修改扭蛋机抽奖记录
export function updateGashaponrecord(data) {
  return request({
    url: '/treasurebox/gashaponrecord',
    method: 'put',
    data: data
  })
}

// 删除扭蛋机抽奖记录
export function delGashaponrecord(id) {
  return request({
    url: '/treasurebox/gashaponrecord/' + id,
    method: 'delete'
  })
}
