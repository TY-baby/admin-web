import request from '@/utils/request'

// 查询公会权限列表
export function listAuthority(query) {
  return request({
    url: '/broadcast/authority/list',
    method: 'get',
    params: query
  })
}

// 查询公会权限详细
export function getAuthority(authorityId) {
  return request({
    url: '/broadcast/authority/' + authorityId,
    method: 'get'
  })
}

// 新增公会权限
export function addAuthority(data) {
  return request({
    url: '/broadcast/authority',
    method: 'post',
    data: data
  })
}

// 修改公会权限
export function updateAuthority(data) {
  return request({
    url: '/broadcast/authority',
    method: 'put',
    data: data
  })
}

// 删除公会权限
export function delAuthority(authorityId) {
  return request({
    url: '/broadcast/authority/' + authorityId,
    method: 'delete'
  })
}

// 根据角色id获取权限
export function findByRoleId(roleId) {
  return request({
    url: '/broadcast/authority/findByRoleId/' + roleId,
    method: 'get'
  })
}
