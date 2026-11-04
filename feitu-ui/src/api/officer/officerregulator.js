import request from '@/utils/request'

// 查询客服管理列表
export function listOfficerregulator(query) {
  return request({
    url: '/officer/officerregulator/list',
    method: 'get',
    params: query
  })
}

// 查询客服管理详细
export function getOfficerregulator(id) {
  return request({
    url: '/officer/officerregulator/' + id,
    method: 'get'
  })
}

// 新增客服管理
export function addOfficerregulator(data) {
  return request({
    url: '/officer/officerregulator',
    method: 'post',
    data: data
  })
}

// 修改客服管理
export function updateOfficerregulator(data) {
  return request({
    url: '/officer/officerregulator',
    method: 'put',
    data: data
  })
}

// 删除客服管理
export function delOfficerregulator(id) {
  return request({
    url: '/officer/officerregulator/' + id,
    method: 'delete'
  })
}
// 客服注册到ZEGO
export function registOfficer(id){
  return request({
    url: '/officer/officerregulator/registOfficer/' + id,
    method: 'post'
  })
}
// 获取所有刚注册的客服
export function getOfficersOfNotOnline(){
  return request({
    url: '/officer/officerregulator/getOfficersOfNotOnline',
    method: 'get'
  })
}

