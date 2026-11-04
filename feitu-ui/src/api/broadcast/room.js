import request from '@/utils/request'

// 查询房间（直播间）列表
export function listRoom(query) {
  return request({
    url: '/broadcast/room/list',
    method: 'get',
    params: query
  })
}

// 查询房间（直播间）列表
export function listRoomAudit(query) {
  return request({
    url: '/broadcast/room/auditList',
    method: 'get',
    params: query
  })
}

// 状态修改
export function changeStatus(roomId, roomStatus) {

  const data = {
    roomId,
    roomStatus
  }
  return request({
    url: '/broadcast/room/changeStatus',
    method: 'put',
    data: data
  })
}

// 查询房间（直播间）详细
export function getRoom(roomId) {
  return request({
    url: '/broadcast/room/' + roomId,
    method: 'get'
  })
}

// 新增房间（直播间）
export function addRoom(data) {
  return request({
    url: '/broadcast/room',
    method: 'post',
    data: data
  })
}

// 修改房间（直播间）
export function updateRoom(data) {
  return request({
    url: '/broadcast/room',
    method: 'put',
    data: data
  })
}

export function roomExamine(data) {
  return request({
    url: '/broadcast/room/roomExamine',
    method: 'put',
    data: data
  })
}
// 删除房间（直播间）
export function delRoom(roomId) {
  return request({
    url: '/broadcast/room/' + roomId,
    method: 'delete'
  })
}


// 获取活跃的房间房间（直播间）
export function getActiveRoom(guild) {
  return request({
    url: '/broadcast/room/getActiveRoom/' + guild,
    method: 'get'
  })
}
