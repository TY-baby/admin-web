import request from '@/utils/request'

// 查询用户消费记录列表
export function listMoneyUserConsumeRecord(query) {
  return request({
    url: '/money/MoneyUserConsumeRecord/list',
    method: 'get',
    params: query
  })
}

// 查询用户消费记录详细
export function getMoneyUserConsumeRecord(id) {
  return request({
    url: '/money/MoneyUserConsumeRecord/' + id,
    method: 'get'
  })
}

// 新增用户消费记录
export function addMoneyUserConsumeRecord(data) {
  return request({
    url: '/money/MoneyUserConsumeRecord',
    method: 'post',
    data: data
  })
}

// 修改用户消费记录
export function updateMoneyUserConsumeRecord(data) {
  return request({
    url: '/money/MoneyUserConsumeRecord',
    method: 'put',
    data: data
  })
}

// 删除用户消费记录
export function delMoneyUserConsumeRecord(id) {
  return request({
    url: '/money/MoneyUserConsumeRecord/' + id,
    method: 'delete'
  })
}
