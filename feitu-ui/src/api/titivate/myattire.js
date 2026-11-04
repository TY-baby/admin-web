import request from '@/utils/request'

// 查询我的装扮列表
export function listMyattire(query) {
  return request({
    url: '/titivate/myattire/list',
    method: 'get',
    params: query
  })
}

// 查询我的装扮详细
export function getMyattire(id) {
  return request({
    url: '/titivate/myattire/' + id,
    method: 'get'
  })
}

// 新增我的装扮
export function addMyattire(data) {
  return request({
    url: '/titivate/myattire',
    method: 'post',
    data: data
  })
}

// 修改我的装扮
export function updateMyattire(data) {
  return request({
    url: '/titivate/myattire',
    method: 'put',
    data: data
  })
}

// 删除我的装扮
export function delMyattire(id) {
  return request({
    url: '/titivate/myattire/' + id,
    method: 'delete'
  })
}
