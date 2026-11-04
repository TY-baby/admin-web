import request from '@/utils/request'

// 登录方法
export function login(username, password, code, uuid,rememberMeNew) {
  const data = {
    username,
    password,
    code,
    uuid,
    rememberMeNew
  }
  return request({
    url: '/login',
    headers: {
      isToken: false
    },
    method: 'post',
    data: data
  })
}

// 注册方法
export function register(data) {
  return request({
    url: '/register',
    headers: {
      isToken: false
    },
    method: 'post',
    data: data
  })
}

// 获取用户详细信息
export function getInfo() {
  return request({
    url: '/getInfo',
    method: 'get'
  })
}

// 退出方法
export function logout() {
  return request({
    url: '/logout',
    method: 'post'
  })
}

// 获取验证码
export function getCode(username,type) {
  return request({
    url: '/feitu/code',
    headers: {
      isToken: false
    },
    params:{
      username: username,
      type: type
    },
    method: 'post',
    timeout: 20000
  })
}

// 获取图片验证码
export function getCodeImg() {
  return request({
    url: '/captchaImage',
    headers: {
      isToken: false
    },
    method: 'get',
    timeout: 20000
  })
}

// 记住我
export function getRememberMe() {
  return request({
    url: '/getRememberMe',
    method: 'get'
  })
}
