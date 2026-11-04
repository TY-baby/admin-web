import request from '@/utils/request'

// 查询退出工会审核列表
export function listExit(query) {
  return request({
    url: '/exit/exit/list',
    method: 'get',
    params: query
  })
}

// 查询退出工会审核详细
export function getExit(id) {
  return request({
    url: '/exit/exit/' + id,
    method: 'get'
  })
}

// 新增退出工会审核
export function addExit(data) {
  return request({
    url: '/exit/exit',
    method: 'post',
    data: data
  })
}

// 修改退出工会审核
export function updateExit(data) {
  return request({
    url: '/exit/exit',
    method: 'put',
    data: data
  })
}

// 删除退出工会审核
export function delExit(id,status) {
  return request({
    url: '/exit/exit/' + id + '/'+status,
    method: 'delete'
  })
}
