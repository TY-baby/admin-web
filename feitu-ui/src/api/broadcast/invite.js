import request from '@/utils/request'

// 查询主播邀约记录列表
export function listInvite(query) {
  return request({
    url: '/broadcast/invite/list',
    method: 'get',
    params: query
  })
}

// 查询主播邀约记录详细
export function getInvite(inviteId) {
  return request({
    url: '/broadcast/invite/' + inviteId,
    method: 'get'
  })
}

// 新增主播邀约记录
export function addInvite(data) {
  return request({
    url: '/broadcast/invite',
    method: 'post',
    data: data
  })
}

// 修改主播邀约记录
export function updateInvite(data) {
  return request({
    url: '/broadcast/invite',
    method: 'put',
    data: data
  })
}
//主播申请审核
export function examine(data) {
  return request({
    url: '/broadcast/invite/examineApply',
    method: 'put',
    data: data
  })
}
// 删除主播邀约记录
export function delInvite(inviteId) {
  return request({
    url: '/broadcast/invite/' + inviteId,
    method: 'delete'
  })
}
