import request from '@/utils/request'

// 查询公司账户列表
export function listMoneyCompanyAccount(query) {
  return request({
    url: '/money/MoneyCompanyAccount/list',
    method: 'get',
    params: query
  })
}

// 查询公司账户详细
export function getMoneyCompanyAccount(id) {
  return request({
    url: '/money/MoneyCompanyAccount/' + id,
    method: 'get'
  })
}

// 新增公司账户
export function addMoneyCompanyAccount(data) {
  return request({
    url: '/money/MoneyCompanyAccount',
    method: 'post',
    data: data
  })
}

// 修改公司账户
export function updateMoneyCompanyAccount(data) {
  return request({
    url: '/money/MoneyCompanyAccount',
    method: 'put',
    data: data
  })
}

// 删除公司账户
export function delMoneyCompanyAccount(id) {
  return request({
    url: '/money/MoneyCompanyAccount/' + id,
    method: 'delete'
  })
}
