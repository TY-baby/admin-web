import request from '@/utils/request'

// 查询用户充值记录列表
export function listMoneyRechargeRecord(query) {
  return request({
    url: '/money/MoneyRechargeRecord/list',
    method: 'get',
    params: query
  })
}

// 查询用户充值记录详细
export function getMoneyRechargeRecord(id) {
  return request({
    url: '/money/MoneyRechargeRecord/' + id,
    method: 'get'
  })
}

// 新增用户充值记录
export function addMoneyRechargeRecord(data) {
  return request({
    url: '/money/MoneyRechargeRecord',
    method: 'post',
    data: data
  })
}

// 修改用户充值记录
export function updateMoneyRechargeRecord(data) {
  return request({
    url: '/money/MoneyRechargeRecord',
    method: 'put',
    data: data
  })
}

// 删除用户充值记录
export function delMoneyRechargeRecord(id) {
  return request({
    url: '/money/MoneyRechargeRecord/' + id,
    method: 'delete'
  })
}
