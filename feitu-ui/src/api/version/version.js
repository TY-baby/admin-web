import request from '@/utils/request'
// 查询 版本
export function getVersion(query) {
  return request({
    url: '/versioning',
    method: 'get',
    params: query
  })
}

// 修改 版本
export function updateVersion(data) {
  return request({
    url: '/versioning',
    method: 'post',
    data
  })
}
