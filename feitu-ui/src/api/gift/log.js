import request from '@/utils/request'

// 查询订单日志列表
export function listLog(query) {
  return request({
    url: '/gift/log/list',
    method: 'get',
    params: query
  })
}

// 查询订单日志详细
export function getLog(id) {
  return request({
    url: '/gift/log/' + id,
    method: 'get'
  })
}

// 新增订单日志
export function addLog(data) {
  return request({
    url: '/gift/log',
    method: 'post',
    data: data
  })
}

// 修改订单日志
export function updateLog(data) {
  return request({
    url: '/gift/log',
    method: 'put',
    data: data
  })
}

// 删除订单日志
export function delLog(id) {
  return request({
    url: '/gift/log/' + id,
    method: 'delete'
  })
}
