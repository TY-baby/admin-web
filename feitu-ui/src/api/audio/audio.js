import request from '@/utils/request'

// 查询录音列表
export function listAudio(query) {
  return request({
    url: '/audio/audio/list',
    method: 'get',
    params: query
  })
}

// 查询录音详细
export function getAudio(audioId) {
  return request({
    url: '/audio/audio/' + audioId,
    method: 'get'
  })
}

// 新增录音
export function addAudio(data) {
  return request({
    url: '/audio/audio',
    method: 'post',
    data: data
  })
}

// 修改录音
export function updateAudio(data) {
  return request({
    url: '/audio/audio',
    method: 'put',
    data: data
  })
}

// 删除录音
export function delAudio(audioId) {
  return request({
    url: '/audio/audio/' + audioId,
    method: 'delete'
  })
}
