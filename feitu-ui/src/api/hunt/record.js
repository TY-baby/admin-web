import request from '@/utils/request'

// 查询幸运夺宝记录列表
export function listRecord(query) {
  return request({
    url: '/hunt_record/all',
    method: 'get',
    params: query
  })
}

// 查询幸运夺宝记录详细
export function getRecord(id) {
  return request({
    url: '/hunt/record/' + id,
    method: 'get'
  })
}

// 新增幸运夺宝记录
export function addRecord(data) {
  return request({
    url: '/hunt/record',
    method: 'post',
    data: data
  })
}

// 修改幸运夺宝记录
export function updateRecord(data) {
  return request({
    url: '/hunt/record',
    method: 'put',
    data: data
  })
}

// 删除幸运夺宝记录
export function delRecord(id) {
  return request({
    url: '/hunt/record/' + id,
    method: 'delete'
  })
}
