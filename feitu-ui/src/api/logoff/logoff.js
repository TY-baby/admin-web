import request from '@/utils/request'

// 查询用户个人信息列表
export function listLogoff(query) {
  return request({
    url: '/logoff/logoff/list',
    method: 'get',
    params: query
  })
}

// 查询用户个人信息详细
export function getLogoff(id) {
  return request({
    url: '/logoff/logoff/' + id,
    method: 'get'
  })
}


// 修改用户个人信息
export function updateLogoff(status, userId) {
  return request({
    url: '/logoff/logoff/' + status + "/" + userId,
    method: 'put',
  })
}
