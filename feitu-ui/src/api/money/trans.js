import request from '@/utils/request'

// 查询工猫提现列表
export function listTrans(query) {
  return request({
    url: '/money/trans/list',
    method: 'get',
    params: query
  })
}

// 查询工猫提现详细
export function getTrans(id) {
  return request({
    url: '/money/trans/' + id,
    method: 'get'
  })
}

// 新增工猫提现
export function addTrans(data) {
  return request({
    url: '/money/trans',
    method: 'post',
    data: data
  })
}

// 修改工猫提现
export function updateTrans(data) {
  return request({
    url: '/money/trans',
    method: 'put',
    data: data
  })
}

// 删除工猫提现
export function delTrans(id) {
  return request({
    url: '/money/trans/' + id,
    method: 'delete'
  })
}
