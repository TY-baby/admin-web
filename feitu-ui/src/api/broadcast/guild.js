import request from '@/utils/request'

// 查询公会
export function listGuild(query) {
  return request({
    url: '/broadcast/guild/list',
    method: 'get',
    params: query
  })
}

// 查询公会
export function getGuild(guildId) {
  return request({
    url: '/broadcast/guild/' + guildId,
    method: 'get'
  })
}

// 新增公会

export function addGuild(data) {
  return request({
    url: '/broadcast/guild',
    method: 'post',
    data: data
  })
}

// 修改公会

export function updateGuild(data) {
  return request({
    url: '/broadcast/guild',
    method: 'put',
    data: data
  })
}

// 删除公会

export function delGuild(guildId) {
  return request({
    url: '/broadcast/guild/' + guildId,
    method: 'delete'
  })
}
