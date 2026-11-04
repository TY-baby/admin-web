import request from '@/utils/request'

// 查询人鱼玩法列表
export function listSeapeople(query) {
  return request({
    url: '/treasurebox/seapeople/list',
    method: 'get',
    params: query
  })
}

// 查询人鱼玩法详细
export function getSeapeople(id) {
  return request({
    url: '/treasurebox/seapeople/' + id,
    method: 'get'
  })
}

// 新增人鱼玩法
export function addSeapeople(data) {
  return request({
    url: '/treasurebox/seapeople',
    method: 'post',
    data: data
  })
}

// 修改人鱼玩法
export function updateSeapeople(data) {
  return request({
    url: '/treasurebox/seapeople',
    method: 'put',
    data: data
  })
}

// 删除人鱼玩法
export function delSeapeople(id) {
  return request({
    url: '/treasurebox/seapeople/' + id,
    method: 'delete'
  })
}
