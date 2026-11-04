import request from '@/utils/request'

// 查询公会热门卡关联列表
export function listGuildCard(query) {
  return request({
    url: '/broadcast/guildCard/list',
    method: 'get',
    params: query
  })
}

// 查询公会热门卡关联详细
export function getGuildCard(guildCardId) {
  return request({
    url: '/broadcast/guildCard/' + guildCardId,
    method: 'get'
  })
}

// 新增公会热门卡关联
export function addGuildCard(data) {
  return request({
    url: '/broadcast/guildCard',
    method: 'post',
    data: data
  })
}

// 修改公会热门卡关联
export function updateGuildCard(data) {
  return request({
    url: '/broadcast/guildCard',
    method: 'put',
    data: data
  })
}

// 删除公会热门卡关联
export function delGuildCard(guildCardId) {
  return request({
    url: '/broadcast/guildCard/' + guildCardId,
    method: 'delete'
  })
}
// 获取卡片列表
export function getCardList(guild) {
  return request({
    url: '/broadcast/guildCard/getCardInfo/'+guild,
    method: 'get'
  })
}
