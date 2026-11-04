import request from '@/utils/request'

// 查询装扮商城类型列表
export function listCategory(query) {
  return request({
    url: '/titivate/category/list',
    method: 'get',
    params: query
  })
}

// 查询装扮商城类型详细
export function getCategory(id) {
  return request({
    url: '/titivate/category/' + id,
    method: 'get'
  })
}

// 新增装扮商城类型
export function addCategory(data) {
  return request({
    url: '/titivate/category',
    method: 'post',
    data: data
  })
}

// 修改装扮商城类型
export function updateCategory(data) {
  return request({
    url: '/titivate/category',
    method: 'put',
    data: data
  })
}

// 删除装扮商城类型
export function delCategory(id) {
  return request({
    url: '/titivate/category/' + id,
    method: 'delete'
  })
}
