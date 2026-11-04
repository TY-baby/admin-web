import request from '@/utils/request'

// 查询用户异常风控列表
export function listMoneyUserExceptionLog(query) {
  return request({
    url: '/money/MoneyUserExceptionLog/list',
    method: 'get',
    params: query
  })
}

// 查询用户异常风控详细
export function getMoneyUserExceptionLog(id) {
  return request({
    url: '/money/MoneyUserExceptionLog/' + id,
    method: 'get'
  })
}

// 新增用户异常风控
export function addMoneyUserExceptionLog(data) {
  return request({
    url: '/money/MoneyUserExceptionLog',
    method: 'post',
    data: data
  })
}

// 修改用户异常风控
export function updateMoneyUserExceptionLog(data) {
  return request({
    url: '/money/MoneyUserExceptionLog',
    method: 'put',
    data: data
  })
}

// 删除用户异常风控
export function delMoneyUserExceptionLog(id) {
  return request({
    url: '/money/MoneyUserExceptionLog/' + id,
    method: 'delete'
  })
}
