import request from '@/utils/request'

// 查询公司账户记录列表
export function listMoneyCompanyIncomeLog(query) {
  return request({
    url: '/money/MoneyCompanyIncomeLog/list',
    method: 'get',
    params: query
  })
}

// 查询公司账户记录详细
export function getMoneyCompanyIncomeLog(id) {
  return request({
    url: '/money/MoneyCompanyIncomeLog/' + id,
    method: 'get'
  })
}

// 新增公司账户记录
export function addMoneyCompanyIncomeLog(data) {
  return request({
    url: '/money/MoneyCompanyIncomeLog',
    method: 'post',
    data: data
  })
}

// 修改公司账户记录
export function updateMoneyCompanyIncomeLog(data) {
  return request({
    url: '/money/MoneyCompanyIncomeLog',
    method: 'put',
    data: data
  })
}

// 删除公司账户记录
export function delMoneyCompanyIncomeLog(id) {
  return request({
    url: '/money/MoneyCompanyIncomeLog/' + id,
    method: 'delete'
  })
}
