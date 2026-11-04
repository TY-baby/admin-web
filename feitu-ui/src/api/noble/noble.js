import request from '@/utils/request'

// 查询贵族列表
export function listNoble(query) {
  return request({
    url: '/noble/noble/list',
    method: 'get',
    params: query
  })
}

// 查询贵族详细
export function getNoble(nobleId) {
  return request({
    url: '/noble/noble/' + nobleId,
    method: 'get'
  })
}

// 新增贵族
export function addNoble(data) {
  return request({
    url: '/noble/noble',
    method: 'post',
    data: data
  })
}

// 修改贵族
export function updateNoble(data) {
  return request({
    url: '/noble/noble',
    method: 'put',
    data: data
  })
}

// 删除贵族
export function delNoble(nobleId) {
  return request({
    url: '/noble/noble/' + nobleId,
    method: 'delete'
  })
}
