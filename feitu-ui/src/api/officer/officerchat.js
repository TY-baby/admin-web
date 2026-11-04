import request from '@/utils/request'
// 获取客服token
export function getBaseToken(){
    return request({
        url: '/officer/officerregulator/getBasetToken',
        method: 'get',
    })
        // .then(response => {
        //     return response.data;
        // });
}
// 获取客服用户信息
export function getUserInfo(){
  return request({
    url: '/officer/officerregulator/getUserInfo',
    method: 'get',
  })
}
// 聊天记录保存至会话列表
export function saveInDatabase(data){
    return request({
        url: '/sessionlist/sessionlist/saveInSessionList',
        method: 'post',
        data: data
    })
}
// 根据客服id查询历史记录
export function getOfficerHistoryByUserId(userId){
    return request({
        url: '/sessionlist/sessionlist/getAllSessionList/' + userId,
        method: 'get',
    })
}
// 客服聊天历史记录删除
export function deleteToSessionList(data){
    return request({
        url: '/sessionlist/sessionlist/deRecipientlUser',
        method: 'post',
        data: data
    })
}
// 获取当前登录用户userId
export function getNowUserId(){
    return request({
        url: '/officer/officerregulator/getNowUserId',
        method: 'get',
    })
}
// 清除客服和当前用户的未读计数
export function clearUnreadMessageCount(data){
  return request({
    url: '/sessionlist/sessionlist/clearUnreadMessageCount',
    method: 'post',
    data: data
  })
}
// 通过用户昵称查询未被删除的聊天记录
export function getUserByNickName(nickName){
  return request({
    url: '/sessionlist/sessionlist/getUserByNickName',
    method: 'get',
    params: { nickName }
  })
}
// 根据客服回复速率更改评级
export function startCounting(){
  return request({
    url: '/officer/officerregulator/startCounting',
    method: 'post',
  })
}
