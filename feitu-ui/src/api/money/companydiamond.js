import request from '@/utils/request'

// 查询公司账户列表
export function listCompanydiamond(query) {
  return request({
    url: '/money/companydiamond/list',
    method: 'get',
    params: query
  })
}

// 查询公司账户详细
export function getCompanydiamond(id) {
  return request({
    url: '/money/companydiamond/' + id,
    method: 'get'
  })
}

// 新增公司账户
export function addCompanydiamond(data) {
  return request({
    url: '/money/companydiamond',
    method: 'post',
    data: data
  })
}

// 修改公司账户
export function updateCompanydiamond(data) {
  return request({
    url: '/money/companydiamond',
    method: 'put',
    data: data
  })
}

// 删除公司账户
export function delCompanydiamond(id) {
  return request({
    url: '/money/companydiamond/' + id,
    method: 'delete'
  })
}
