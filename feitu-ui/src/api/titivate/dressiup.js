import request from '@/utils/request'

// 查询用户装扮记录列表
export function listDressiup(query) {
  return request({
    url: '/titivate/dressiup/list',
    method: 'get',
    params: query
  })
}

// 查询用户装扮记录详细
export function getDressiup(id) {
  return request({
    url: '/titivate/dressiup/' + id,
    method: 'get'
  })
}

// 新增用户装扮记录
export function addDressiup(data) {
  return request({
    url: '/titivate/dressiup',
    method: 'post',
    data: data
  })
}

// 修改用户装扮记录
export function updateDressiup(data) {
  return request({
    url: '/titivate/dressiup',
    method: 'put',
    data: data
  })
}

// 删除用户装扮记录
export function delDressiup(id) {
  return request({
    url: '/titivate/dressiup/' + id,
    method: 'delete'
  })
}
