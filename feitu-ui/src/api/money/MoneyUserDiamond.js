import request from '@/utils/request'

// 查询用户钻石列表
export function listMoneyUserDiamond(query) {
  return request({
    url: '/money/MoneyUserDiamond/list',
    method: 'get',
    params: query
  })
}

// 查询用户钻石详细
export function getMoneyUserDiamond(id) {
  return request({
    url: '/money/MoneyUserDiamond/' + id,
    method: 'get'
  })
}

// 新增用户钻石
export function addMoneyUserDiamond(data) {
  return request({
    url: '/money/MoneyUserDiamond',
    method: 'post',
    data: data
  })
}

// 修改用户钻石
export function updateMoneyUserDiamond(data) {
  return request({
    url: '/money/MoneyUserDiamond',
    method: 'put',
    data: data
  })
}

// 删除用户钻石
export function delMoneyUserDiamond(id) {
  return request({
    url: '/money/MoneyUserDiamond/' + id,
    method: 'delete'
  })
}
