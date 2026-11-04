import request from '@/utils/request'

// 查询录音类型列表
export function listKind(query) {
  return request({
    url: '/audio/kind/list',
    method: 'get',
    params: query
  })
}

// 查询录音类型详细
export function getKind(audioKindId) {
  return request({
    url: '/audio/kind/' + audioKindId,
    method: 'get'
  })
}

// 新增录音类型
export function addKind(data) {
  return request({
    url: '/audio/kind',
    method: 'post',
    data: data
  })
}

// 修改录音类型
export function updateKind(data) {
  return request({
    url: '/audio/kind',
    method: 'put',
    data: data
  })
}

// 删除录音类型
export function delKind(audioKindId) {
  return request({
    url: '/audio/kind/' + audioKindId,
    method: 'delete'
  })
}
