import request from '@/utils/request'

// 查询moneyTrans列表
export function listMoney(query) {
  return request({
    url: '/moneyTrans/money/list',
    method: 'get',
    params: query
  })
}

// 查询moneyTrans详细
export function getMoney(id) {
  return request({
    url: '/moneyTrans/money/' + id,
    method: 'get'
  })
}

// 新增moneyTrans
export function addMoney(data) {
  return request({
    url: '/moneyTrans/money',
    method: 'post',
    data: data
  })
}

// 修改moneyTrans
export function updateMoney(data) {
  return request({
    url: '/moneyTrans/money',
    method: 'put',
    data: data
  })
}

// 删除moneyTrans
export function delMoney(id) {
  return request({
    url: '/moneyTrans/money/' + id,
    method: 'delete'
  })
}
