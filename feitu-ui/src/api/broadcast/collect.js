import request from '@/utils/request'

// 查询收藏列表
export function listCollect(query) {
  return request({
    url: '/broadcast/collect/list',
    method: 'get',
    params: query
  })
}

// 查询收藏详细
export function getCollect(collectId) {
  return request({
    url: '/broadcast/collect/' + collectId,
    method: 'get'
  })
}

// 新增收藏
export function addCollect(data) {
  return request({
    url: '/broadcast/collect',
    method: 'post',
    data: data
  })
}

// 修改收藏
export function updateCollect(data) {
  return request({
    url: '/broadcast/collect',
    method: 'put',
    data: data
  })
}

// 删除收藏
export function delCollect(collectId) {
  return request({
    url: '/broadcast/collect/' + collectId,
    method: 'delete'
  })
}
