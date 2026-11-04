import request from '@/utils/request'

// 查询结算函列表
export function listLetter(query) {
  return request({
    url: '/money/letter/list',
    method: 'get',
    params: query
  })
}

// 查询结算函详细
export function getLetter(id) {
  return request({
    url: '/money/letter/' + id,
    method: 'get'
  })
}

// 新增结算函
export function addLetter(data) {
  return request({
    url: '/money/letter',
    method: 'post',
    data: data
  })
}

// 修改结算函
export function updateLetter(data) {
  return request({
    url: '/money/letter',
    method: 'put',
    data: data
  })
}

// 审核
export function delLetter(id) {
  return request({
    url: '/money/letter/' + id,
    method: 'put'
  })
}
