import request from '@/utils/request'

// 查询宝箱礼物列表
export function listBoxgift(query) {
  return request({
    url: '/treasurebox/boxgift/list',
    method: 'get',
    params: query
  })
}
export function getgiftListByMiddle(){
  return request({
    url: '/treasurebox/boxgift/getgiftListByMiddle',
    method: 'get',
  })
}

export function giftlist() {
  return request({
    url: '/treasurebox/boxgift/giftlist',
    method: 'get',
  })
}
export function getGiftsList(){
  return request({
    url: '/treasurebox/boxgift/getGiftsList',
    method: 'get',
  })
}
// 查询
export function getGiftDatils(id){
  return request({
    url: '/treasurebox/boxgift/getGiftDatils/' + id,
    method: 'get'
  })
}

// 查询宝箱礼物详细
export function getBoxgift(id) {
  return request({
    url: '/treasurebox/boxgift/boxlist/' + id,
    method: 'get'
  })
}
// 获取宝箱中的所有礼物
export function getBoxgiftDatil(id) {
  return request({
    url: '/treasurebox/boxgift/getBoxgiftDatil/' + id,
    method: 'get'
  })
}
// 查询对应宝箱中礼物——修改回显用
// export function getgiftId(id, boxId) {
export function getgiftId(id) {
  return request({
    url: '/treasurebox/boxgift/getgiftid/' + id,
    method: 'get'
    // params: {
    //   boxId: boxId
    // }
  })
}
// 新增宝箱礼物
export function addBoxgift(data) {
  return request({
    url: '/treasurebox/boxgift',
    method: 'post',
    data: data
  })
}

// 修改宝箱礼物
export function updateBoxgift(data) {
  return request({
    url: '/treasurebox/boxgift',
    method: 'put',
    data: data
  })
}

// 删除宝箱礼物
export function delBoxgift(id) {
  return request({
    url: '/treasurebox/boxgift/' + id,
    method: 'delete'
  })
}
