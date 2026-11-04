import request from '@/utils/request'

// 查询公司进账(钻石)记录列表
export function listMoneyCompanyIncreaseDiamondLog(query) {
  return request({
    url: '/money/MoneyCompanyIncreaseDiamondLog/list',
    method: 'get',
    params: query
  })
}

// 查询公司进账(钻石)记录详细
export function getMoneyCompanyIncreaseDiamondLog(id) {
  return request({
    url: '/money/MoneyCompanyIncreaseDiamondLog/' + id,
    method: 'get'
  })
}

// 新增公司进账(钻石)记录
export function addMoneyCompanyIncreaseDiamondLog(data) {
  return request({
    url: '/money/MoneyCompanyIncreaseDiamondLog',
    method: 'post',
    data: data
  })
}

// 修改公司进账(钻石)记录
export function updateMoneyCompanyIncreaseDiamondLog(data) {
  return request({
    url: '/money/MoneyCompanyIncreaseDiamondLog',
    method: 'put',
    data: data
  })
}

// 删除公司进账(钻石)记录
export function delMoneyCompanyIncreaseDiamondLog(id) {
  return request({
    url: '/money/MoneyCompanyIncreaseDiamondLog/' + id,
    method: 'delete'
  })
}
