import request from '@/utils/request'

// 查询酷币记录列表
export function listCoinRecord(query) {
  return request({
    url: '/money/coinRecord/list',
    method: 'get',
    params: query
  })
}

// 查询酷币记录详细
export function getCoinRecord(id) {
  return request({
    url: '/money/coinRecord/' + id,
    method: 'get'
  })
}

// 新增酷币记录
export function addCoinRecord(data) {
  return request({
    url: '/money/coinRecord',
    method: 'post',
    data: data
  })
}

// 修改酷币记录
export function updateCoinRecord(data) {
  return request({
    url: '/money/coinRecord',
    method: 'put',
    data: data
  })
}

// 删除酷币记录
export function delCoinRecord(id) {
  return request({
    url: '/money/coinRecord/' + id,
    method: 'delete'
  })
}
