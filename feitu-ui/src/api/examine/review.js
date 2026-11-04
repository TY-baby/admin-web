import request from '@/utils/request'

// 查询举报违规审核列表
export function listReview(query) {
  return request({
    url: '/examine/review/list',
    method: 'get',
    params: query
  })
}

// 查询举报违规审核详细
export function getReview(id) {
  return request({
    url: '/examine/review/' + id,
    method: 'get'
  })
}

// 修改举报违规审核
export function updateReview(data) {
  return request({
    url: '/examine/review',
    method: 'put',
    data: data
  })
}
