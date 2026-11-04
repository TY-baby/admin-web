import request from '@/utils/request'

// 查询主页轮播图列表
export function listRotationchart(query) {
  return request({
    url: '/homepage/rotationchart/list',
    method: 'get',
    params: query
  })
}

// 查询主页轮播图详细
export function getRotationchart(id) {
  return request({
    url: '/homepage/rotationchart/' + id,
    method: 'get'
  })
}

// 新增主页轮播图
export function addRotationchart(data) {
  return request({
    url: '/homepage/rotationchart',
    method: 'post',
    data: data
  })
}

// 修改主页轮播图
export function updateRotationchart(data) {
  return request({
    url: '/homepage/rotationchart',
    method: 'put',
    data: data
  })
}

// 删除主页轮播图
export function delRotationchart(id) {
  return request({
    url: '/homepage/rotationchart/' + id,
    method: 'delete'
  })
}
