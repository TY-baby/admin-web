import request from '@/utils/request'

// 查询公会成员列表
export function listMember(query) {
  return request({
    url: '/broadcast/member/list',
    method: 'get',
    params: query
  })
}
/**
 * 获取房间所有成员信息
 */
export function listRoomMember(query) {
  return request({
    url: '/broadcast/member/getRoomInfo',
    method: 'get',
    params: query
  })
}

// 查询公会成员详细
export function getMember(memberId) {
  return request({
    url: '/broadcast/member/' + memberId,
    method: 'get'
  })
}

// 新增公会成员
export function addMember(data) {
  return request({
    url: '/broadcast/member',
    method: 'post',
    data: data
  })
}

// 修改公会成员
export function updateMember(data) {
  return request({
    url: '/broadcast/member',
    method: 'put',
    data: data
  })
}

// 删除公会成员
export function delMember(memberId) {
  return request({
    url: '/broadcast/member/' + memberId,
    method: 'delete'
  })
}
// 取消绑定
export function cancelMember(memberId) {
  return request({
    url: '/broadcast/member/cancel/' ,
    method: 'put',
    data: memberId
  })
}
