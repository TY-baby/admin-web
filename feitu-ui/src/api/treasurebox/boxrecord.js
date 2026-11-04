import request from '@/utils/request'

// 查询抽奖记录列表
export function listBoxrecord(query) {
  return request({
    url: '/treasurebox/boxrecord/list',
    method: 'get',
    params: query
  })
}

// 查询抽奖记录详细
export function getBoxrecord(id) {
  return request({
    url: '/treasurebox/boxrecord/' + id,
    method: 'get'
  })
}

// 新增抽奖记录
export function addBoxrecord(data) {
  return request({
    url: '/treasurebox/boxrecord',
    method: 'post',
    data: data
  })
}

// 修改抽奖记录
export function updateBoxrecord(data) {
  return request({
    url: '/treasurebox/boxrecord',
    method: 'put',
    data: data
  })
}

// 删除抽奖记录
export function delBoxrecord(id) {
  return request({
    url: '/treasurebox/boxrecord/' + id,
    method: 'delete'
  })
}
