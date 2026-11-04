import request from '@/utils/request'

// 查询房间黑名单列表
export function listBlacklist(query) {
  return request({
    url: '/broadcast/blacklist/list',
    method: 'get',
    params: query
  })
}

// 查询房间黑名单详细
export function getBlacklist(blacklistId) {
  return request({
    url: '/broadcast/blacklist/' + blacklistId,
    method: 'get'
  })
}

// 新增房间黑名单
export function addBlacklist(data) {
  return request({
    url: '/broadcast/blacklist',
    method: 'post',
    data: data
  })
}

// 修改房间黑名单
export function updateBlacklist(data) {
  return request({
    url: '/broadcast/blacklist',
    method: 'put',
    data: data
  })
}

// 删除房间黑名单
export function delBlacklist(blacklistId) {
  return request({
    url: '/broadcast/blacklist/' + blacklistId,
    method: 'delete'
  })
}
