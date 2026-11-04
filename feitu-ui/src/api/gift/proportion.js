import request from '@/utils/request'

// 查询抽成比例列表
export function listProportion(query) {
  return request({
    url: '/gift/proportion/list',
    method: 'get',
    params: query
  })
}

// 查询抽成比例详细
export function getProportion(id) {
  return request({
    url: '/gift/proportion/' + id,
    method: 'get'
  })
}

// 新增抽成比例
export function addProportion(data) {
  return request({
    url: '/gift/proportion',
    method: 'post',
    data: data
  })
}

// 修改抽成比例
export function updateProportion(data) {
  return request({
    url: '/gift/proportion',
    method: 'put',
    data: data
  })
}

// 删除抽成比例
export function delProportion(id) {
  return request({
    url: '/gift/proportion/' + id,
    method: 'delete'
  })
}
