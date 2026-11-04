import request from '@/utils/request'

// 查询举报违规审核列表
export function listReview(query) {
  return request({
    url: '/examine/reviewhistory/list',
    method: 'get',
    params: query
  })
}

// 查询举报违规审核详细
export function getReview(id) {
  return request({
    url: '/examine/reviewhistory/' + id,
    method: 'get'
  })
}

// 新增举报违规审核
export function addReview(data) {
  return request({
    url: '/examine/reviewhistory',
    method: 'post',
    data: data
  })
}

// 修改举报违规审核
export function updateReview(data) {
  return request({
    url: '/examine/reviewhistory',
    method: 'put',
    data: data
  })
}

// 删除举报违规审核
export function delReview(id) {
  return request({
    url: '/examine/reviewhistory/' + id,
    method: 'delete'
  })
}
