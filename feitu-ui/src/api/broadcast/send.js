import request from '@/utils/request'

// 查询热门卡赠送记录列表
export function listSend(query) {
  return request({
    url: '/broadcast/send/list',
    method: 'get',
    params: query
  })
}

// 查询热门卡赠送记录详细
export function getSend(cardSendId) {
  return request({
    url: '/broadcast/send/' + cardSendId,
    method: 'get'
  })
}

// 新增热门卡赠送记录
export function addSend(data) {
  return request({
    url: '/broadcast/send',
    method: 'post',
    data: data
  })
}

// 修改热门卡赠送记录
export function updateSend(data) {
  return request({
    url: '/broadcast/send',
    method: 'put',
    data: data
  })
}

// 删除热门卡赠送记录
export function delSend(cardSendId) {
  return request({
    url: '/broadcast/send/' + cardSendId,
    method: 'delete'
  })
}
