import request from '@/utils/request'

// 查询贵族特权列表
export function listPrivilege(query) {
  return request({
    url: '/noble/privilege/list',
    method: 'get',
    params: query
  })
}

// 查询贵族特权详细
export function getPrivilege(privilegeId) {
  return request({
    url: '/noble/privilege/' + privilegeId,
    method: 'get'
  })
}

// 新增贵族特权
export function addPrivilege(data) {
  return request({
    url: '/noble/privilege',
    method: 'post',
    data: data
  })
}

// 修改贵族特权
export function updatePrivilege(data) {
  return request({
    url: '/noble/privilege',
    method: 'put',
    data: data
  })
}

// 删除贵族特权
export function delPrivilege(privilegeId) {
  return request({
    url: '/noble/privilege/' + privilegeId,
    method: 'delete'
  })
}
