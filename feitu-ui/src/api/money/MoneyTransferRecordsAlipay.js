import request from '@/utils/request'

// 查询转账记录列表
export function listMoneyTransferRecordsAlipay(query) {
  return request({
    url: '/money/MoneyTransferRecordsAlipay/list',
    method: 'get',
    params: query
  })
}

// 查询转账记录详细
export function getMoneyTransferRecordsAlipay(id) {
  return request({
    url: '/money/MoneyTransferRecordsAlipay/' + id,
    method: 'get'
  })
}

// 新增转账记录
export function addMoneyTransferRecordsAlipay(data) {
  return request({
    url: '/money/MoneyTransferRecordsAlipay',
    method: 'post',
    data: data
  })
}

// 修改转账记录
export function updateMoneyTransferRecordsAlipay(data) {
  return request({
    url: '/money/MoneyTransferRecordsAlipay',
    method: 'put',
    data: data
  })
}

// 提现通过
export function delMoneyTransferRecordsAlipay(id) {
  return request({
    url: '/money/MoneyTransferRecordsAlipay/' + id,
    method: 'post'
  })
}

//提现拒绝
export function reject(id) {
  return request({
    url: '/money/MoneyTransferRecordsAlipay/reject/' + id,
    method: 'post'
  })
}
