import request from '@/utils/request'

// 查询幸运夺宝父列表
export function listHunt(query) {
  return request({
    url: '/lucky_hunt/page',
    method: 'get',
    params: query
  })
}
//初始化奖池
export function initialize(id) {
  return request({
    url: '/lucky_hunt/initialize_pool/'+id,
    method: 'post',
    // params: query
  })
}


// 查询幸运夺宝父详细
export function getHunt(id) {
  return request({
    url: '/lucky_hunt/getInfo/' + id,
    method: 'get'
  })
}

// 新增幸运夺宝父
export function addHunt(data) {
  return request({
    url: '/lucky_hunt/save',
    method: 'post',
    data: data
  })
}

// 修改幸运夺宝父
export function updateHunt(data) {
  return request({
    url: '/lucky_hunt',
    method: 'put',
    data: data
  })
}

// 删除幸运夺宝父
export function delHunt(id) {
  return request({
    url: '/lucky_hunt//remove/' + id,
    method: 'delete'
  })
}

export function delHunts(ids) {
  return request({
    url: '/lucky_hunt//remove_batch/'+ids,
    method: 'delete'
  })
}
