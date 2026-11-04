import request from '@/utils/request'

// 查询家族账号金豆列表
export function listMoneyFamilyBean(query) {
  return request({
    url: '/money/MoneyFamilyBean/list',
    method: 'get',
    params: query
  })
}

// 查询家族账号金豆详细
export function getMoneyFamilyBean(id) {
  return request({
    url: '/money/MoneyFamilyBean/' + id,
    method: 'get'
  })
}

// 新增家族账号金豆
export function addMoneyFamilyBean(data) {
  return request({
    url: '/money/MoneyFamilyBean',
    method: 'post',
    data: data
  })
}

// 修改家族账号金豆
export function updateMoneyFamilyBean(data) {
  return request({
    url: '/money/MoneyFamilyBean',
    method: 'put',
    data: data
  })
}

// 删除家族账号金豆
export function delMoneyFamilyBean(id) {
  return request({
    url: '/money/MoneyFamilyBean/' + id,
    method: 'delete'
  })
}
