import request from '@/utils/request'
// 查询公会成员列表
export function listMobiter(query) {
  return request({
    url: '/broadcast/room/findByCondition',
    method: 'get',
    params: query
  })
}

// 推热门
export function usingCard(data) {
  return request({
    url: '/broadcast/using',
    method: 'post',
    data: data
  })
}


