import request from '@/utils/request'

// 查询字典数据列表
export function listUserAgreement(query) {
  return request({
    url: '/homepage/userAgreement/list',
    method: 'get',
    params: query
  })
}

// 查询字典数据详细
export function getUserAgreement(dictCode) {
  return request({
    url: '/homepage/userAgreement/' + dictCode,
    method: 'get'
  })
}

// 新增字典数据
export function addUserAgreement(data) {
  return request({
    url: '/homepage/userAgreement',
    method: 'post',
    data: data
  })
}

// 修改字典数据
export function updateUserAgreement(data) {
  return request({
    url: '/homepage/userAgreement',
    method: 'put',
    data: data
  })
}

// 删除字典数据
export function delUserAgreement(dictCode) {
  return request({
    url: '/homepage/userAgreement/' + dictCode,
    method: 'delete'
  })
}
