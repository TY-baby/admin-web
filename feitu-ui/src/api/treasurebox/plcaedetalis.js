import request from '@/utils/request'

// 查询魔法学院地点列表
export function listPlcaedetalis(query) {
  return request({
    url: '/treasurebox/plcaedetalis/list',
    method: 'get',
    params: query
  })
}

// 查询魔法学院地点详细
export function getPlcaedetalis(id) {
  return request({
    url: '/treasurebox/plcaedetalis/' + id,
    method: 'get'
  })
}

// 新增魔法学院地点
export function addPlcaedetalis(data) {
  return request({
    url: '/treasurebox/plcaedetalis',
    method: 'post',
    data: data
  })
}

// 修改魔法学院地点
export function updatePlcaedetalis(data) {
  return request({
    url: '/treasurebox/plcaedetalis',
    method: 'put',
    data: data
  })
}

// 删除魔法学院地点
export function delPlcaedetalis(id) {
  return request({
    url: '/treasurebox/plcaedetalis/' + id,
    method: 'delete'
  })
}

export function starGame(ids){
  return request({
    url: '/treasurebox/magic/getMagic100/' + ids,
    method: 'post'
  })
}
