import request from '@/utils/request'

// 查询推热门记录（卡片使用记录）列表
export function listUsing(query) {
  return request({
    url: '/broadcast/using/list',
    method: 'get',
    params: query
  })
}

// 查询推热门记录（卡片使用记录）详细
export function getUsing(cardUsingId) {
  return request({
    url: '/broadcast/using/' + cardUsingId,
    method: 'get'
  })
}

// 新增推热门记录（卡片使用记录）
export function addUsing(data) {
  return request({
    url: '/broadcast/using',
    method: 'post',
    data: data
  })
}

// 修改推热门记录（卡片使用记录）
export function updateUsing(data) {
  return request({
    url: '/broadcast/using',
    method: 'put',
    data: data
  })
}

// 删除推热门记录（卡片使用记录）
export function delUsing(cardUsingId) {
  return request({
    url: '/broadcast/using/' + cardUsingId,
    method: 'delete'
  })
}
