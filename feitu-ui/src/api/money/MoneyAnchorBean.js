import request from '@/utils/request'

// 查询主播收益列表
export function listMoneyAnchorBean(query) {
  return request({
    url: '/money/MoneyAnchorBean/list',
    method: 'get',
    params: query
  })
}

export function listMoneyAnchorBeanLog(query) {
  return request({
    url: '/money/MoneyAnchorBean/anchorList',
    method: 'get',
    params: query
  })
}

// 查询主播收益详细
export function getMoneyAnchorBean(id) {
  return request({
    url: '/money/MoneyAnchorBean/' + id,
    method: 'get'
  })
}

// 新增主播收益
export function addMoneyAnchorBean(data) {
  return request({
    url: '/money/MoneyAnchorBean',
    method: 'post',
    data: data
  })
}

// 修改主播收益
export function updateMoneyAnchorBean(data) {
  return request({
    url: '/money/MoneyAnchorBean',
    method: 'put',
    data: data
  })
}

// 删除主播收益
export function delMoneyAnchorBean(id) {
  return request({
    url: '/money/MoneyAnchorBean/' + id,
    method: 'delete'
  })
}
