import request from '@/utils/request'

// 查询热门卡列表
export function listCard(query) {
  return request({
    url: '/broadcast/card/list',
    method: 'get',
    params: query
  })
}

// 查询热门卡详细
export function getCard(cardId) {
  return request({
    url: '/broadcast/card/' + cardId,
    method: 'get'
  })
}

// 新增热门卡
export function addCard(data) {
  return request({
    url: '/broadcast/card',
    method: 'post',
    data: data
  })
}

// 修改热门卡
export function updateCard(data) {
  return request({
    url: '/broadcast/card',
    method: 'put',
    data: data
  })
}

// 删除热门卡
export function delCard(cardId) {
  return request({
    url: '/broadcast/card/' + cardId,
    method: 'delete'
  })
}


