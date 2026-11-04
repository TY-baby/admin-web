import request from '@/utils/request'

// 查询日榜列表
export function listDaily(query) {
  return request({
    url: '/board/daily/list',
    method: 'get',
    params: query
  })
}

// 查询日榜详细
export function getDaily(id) {
  return request({
    url: '/board/daily/' + id,
    method: 'get'
  })
}

// 新增日榜
export function addDaily(data) {
  return request({
    url: '/board/daily',
    method: 'post',
    data: data
  })
}

// 修改日榜
export function updateDaily(data) {
  return request({
    url: '/board/daily',
    method: 'put',
    data: data
  })
}

// 删除日榜
export function delDaily(id) {
  return request({
    url: '/board/daily/' + id,
    method: 'delete'
  })
}
