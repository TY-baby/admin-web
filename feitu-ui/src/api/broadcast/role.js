import request from '@/utils/request'
import {parseStrEmpty} from "@/utils/feitu";

// 查询公会角色列表
export function listRole(query) {
  return request({
    url: '/broadcast/role/list',
    method: 'get',
    params: query
  })
}

// 查询公会角色详细
export function getRole(roomRoleId) {
  return request({
    url: '/broadcast/role/' + parseStrEmpty(roomRoleId),
    method: 'get'
  })
}

// 新增公会角色
export function addRole(data) {
  return request({
    url: '/broadcast/role',
    method: 'post',
    data: data
  })
}

// 修改公会角色
export function updateRole(data) {
  return request({
    url: '/broadcast/role',
    method: 'put',
    data: data
  })
}

// 删除公会角色
export function delRole(roomRoleId) {
  return request({
    url: '/broadcast/role/' + roomRoleId,
    method: 'delete'
  })
}
