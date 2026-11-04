import request from '@/utils/request'

// 查询关注列表
export function listCare(query) {
  return request({
    url: '/broadcast/care/list',
    method: 'get',
    params: query
  })
}

// 查询关注详细
export function getCare(careId) {
  return request({
    url: '/broadcast/care/' + careId,
    method: 'get'
  })
}

// 新增关注
export function addCare(data) {
  return request({
    url: '/broadcast/care',
    method: 'post',
    data: data
  })
}

// 修改关注
export function updateCare(data) {
  return request({
    url: '/broadcast/care',
    method: 'put',
    data: data
  })
}

// 删除关注
export function delCare(careId) {
  return request({
    url: '/broadcast/care/' + careId,
    method: 'delete'
  })
}
