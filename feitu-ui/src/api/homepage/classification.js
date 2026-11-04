import request from '@/utils/request'

// 查询主页分类列表
export function listClassification(query) {
  return request({
    url: '/homepage/classification/list',
    method: 'get',
    params: query
  })
}

// 查询主页分类详细
export function getClassification(id) {
  return request({
    url: '/homepage/classification/' + id,
    method: 'get'
  })
}

// 新增主页分类
export function addClassification(data) {
  return request({
    url: '/homepage/classification',
    method: 'post',
    data: data
  })
}

// 修改主页分类
export function updateClassification(data) {
  return request({
    url: '/homepage/classification',
    method: 'put',
    data: data
  })
}

// 删除主页分类
export function delClassification(id) {
  return request({
    url: '/homepage/classification/' + id,
    method: 'delete'
  })
}
