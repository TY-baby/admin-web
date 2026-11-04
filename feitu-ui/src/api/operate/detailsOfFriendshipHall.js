import request from '@/utils/request'

// 查询实时数据列表
export function listOperate(query) {
  return request({
    url: '/operate/detailsOfFriendshipHall/list',
    method: 'get',
    params: query
  })
}

// 查询实时数据详细
export function getOperate(id) {
  return request({
    url: '/operate/detailsOfFriendshipHall/' + id,
    method: 'get'
  })
}

// 新增实时数据
export function addOperate(data) {
  return request({
    url: '/operate/detailsOfFriendshipHall',
    method: 'post',
    data: data
  })
}

// 修改实时数据
export function updateOperate(data) {
  return request({
    url: '/operate/detailsOfFriendshipHall',
    method: 'put',
    data: data
  })
}

// 删除实时数据
export function delOperate(id) {
  return request({
    url: '/operate/detailsOfFriendshipHall/' + id,
    method: 'delete'
  })
}

