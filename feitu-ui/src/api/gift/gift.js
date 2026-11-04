import request from '@/utils/request'

// 查询礼物列表
export function listGift(query) {
  return request({
    url: '/gift/gift/list',
    method: 'get',
    params: query
  })
}

// 查询礼物详细
export function getGift(id) {
  return request({
    url: '/gift/gift/' + id,
    method: 'get'
  })
}

// 新增礼物
export function addGift(data) {
  return request({
    url: '/gift/gift',
    method: 'post',
    data: data
  })
}
export function addBoxGift(data) {
  return request({
    url: '/gift/gift/addBoxGift',
    method: 'post',
    data: data
  })
}

// 修改礼物
export function updateGift(data) {
  return request({
    url: '/gift/gift',
    method: 'put',
    data: data
  })
}


export function giftKindList() {
  return request({
    url: '/gift/kind/giftKindList',
    method: 'get'
  })
}

export function giftList() {
  return request({
    url: '/gift/gift/getGiftList',
    method: 'get'
  })
}


// 删除礼物
export function delGift(id,delFlag) {
  return request({
    url: '/gift/gift/' + id+'/'+delFlag,
    method: 'delete'
  })
}
