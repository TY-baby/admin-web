import request from '@/utils/request'

// 查询靓号管理列表
export function listSpecial(query) {
  return request({
    url: '/law/special/list',
    method: 'get',
    params: query
  })
}

// 查询靓号管理详细
export function getSpecial(specialId) {
  return request({
    url: '/law/special/' + specialId,
    method: 'get'
  })
}

// 新增靓号管理
export function addSpecial(data) {
  return request({
    url: '/law/special',
    method: 'post',
    data: data
  })
}

// 修改靓号管理
export function updateSpecial(data) {
  return request({
    url: '/law/special',
    method: 'put',
    data: data
  })
}
// 赠送靓号管理
export function giveSpecial(data) {
  return request({
    url: '/law/special/giveSpecial',
    method: 'put',
    data: data
  })
}

// 删除靓号管理
export function delSpecial(specialId) {
  return request({
    url: '/law/special/' + specialId,
    method: 'delete'
  })
}



// 生成随机靓号
export function randomSpecial(query) {
  return request({
    url: '/law/special/randomSpecial',
    method: 'get',
    params: query
  })
}



// 查看购买记录
export function purchaseRecord(query) {
  return request({
    url: '/law/special/purchaseRecord',
    method: 'get',
    params: query
  })
}
