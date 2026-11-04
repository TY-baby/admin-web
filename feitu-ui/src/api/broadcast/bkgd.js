import request from '@/utils/request'

// 查询系统默认房间背景图列表
export function listBkgd(query) {
  return request({
    url: '/broadcast/bkgd/list',
    method: 'get',
    params: query
  })
}

// 查询系统默认房间背景图详细
export function getBkgd(defBkgdId) {
  return request({
    url: '/broadcast/bkgd/' + defBkgdId,
    method: 'get'
  })
}

// 新增系统默认房间背景图
export function addBkgd(data) {
  return request({
    url: '/broadcast/bkgd',
    method: 'post',
    data: data
  })
}

// 修改系统默认房间背景图
export function updateBkgd(data) {
  return request({
    url: '/broadcast/bkgd',
    method: 'put',
    data: data
  })
}

// 删除系统默认房间背景图
export function delBkgd(defBkgdId) {
  return request({
    url: '/broadcast/bkgd/' + defBkgdId,
    method: 'delete'
  })
}
