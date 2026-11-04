import request from '@/utils/request'

// 查询周榜列表
export function listWeekly(query) {
  return request({
    url: '/board/weekly/list',
    method: 'get',
    params: query
  })
}

// 查询周榜详细
export function getWeekly(id) {
  return request({
    url: '/board/weekly/' + id,
    method: 'get'
  })
}

// 新增周榜
export function addWeekly(data) {
  return request({
    url: '/board/weekly',
    method: 'post',
    data: data
  })
}

// 修改周榜
export function updateWeekly(data) {
  return request({
    url: '/board/weekly',
    method: 'put',
    data: data
  })
}

// 删除周榜
export function delWeekly(id) {
  return request({
    url: '/board/weekly/' + id,
    method: 'delete'
  })
}
