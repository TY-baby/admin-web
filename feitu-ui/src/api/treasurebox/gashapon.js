import request from '@/utils/request'

// 查询扭蛋机实体类列表
export function listGashapon(query) {
  return request({
    url: '/treasurebox/gashapon/list',
    method: 'get',
    params: query
  })
}

// 查询扭蛋机实体类详细
export function getGashapon(id) {
  return request({
    url: '/treasurebox/gashapon/' + id,
    method: 'get'
  })
}

// 新增扭蛋机实体类
export function addGashapon(data) {
  return request({
    url: '/treasurebox/gashapon',
    method: 'post',
    data: data
  })
}

// 修改扭蛋机实体类
export function updateGashapon(data) {
  return request({
    url: '/treasurebox/gashapon',
    method: 'put',
    data: data
  })
}

// 删除扭蛋机实体类
export function delGashapon(id) {
  return request({
    url: '/treasurebox/gashapon/' + id,
    method: 'delete'
  })
}
