import request from '@/utils/request'

export function register(data) {
  return request({
    url: '/feitu/broadcast/guild/register',
    method: 'post',
    data: data
  })
}

export function update(data) {
  return request({
    url: '/feitu/broadcast/guild/update',
    method: 'put',
    data: data
  })
}

//获取公会注册信息
export function getBroadcastGuild() {
  return request({
    url: '/feitu/broadcast/guild/getRegisterInfo',
    method: 'get'
  })
}

export function updateRoles() {
  return request({
    url: '/register/addroles',
    method: 'post'
  })
}


