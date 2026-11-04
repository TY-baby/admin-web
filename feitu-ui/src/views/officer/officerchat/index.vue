<template>
  <div class="container">
    <!-- 左边 -->
    <div class="leftarea">
      <!--      <el-form :model="searchInformation">-->
      <el-input v-model="searchName" placeholder="请输入用户昵称" class="custom-input" clearable
                @keyup.enter.native.prevent="searchReturnButton"
                style="border-radius: 30px;width: 100% ;padding-left: 30px; padding: 16px"/>
      <!--      </el-form>-->
      <hr>
      <div v-for="message in messages" :key="message.id" class="message" v-if="message.nickName !== 'admin'">
        <div class="message-row"
             @click="handleClick(message)"
             @contextmenu.prevent="handleRightClick(message)">
          <div class="myContainer">
            <div style="position: relative; display: inline-block;">
              <img :src="message.recipientPortrait" alt="Recipient Portrait" class="round-image">
              <span v-if="message.unreadMessageCount > 0" class="unread-count">{{ message.unreadMessageCount }}</span>
            </div>
            <div class="text-container">
              <span class="large-text">{{ message.nickName }}</span>
              <br>
              <span class="small-text  with-margin">{{ message.message | truncate }}</span>
            </div>
          </div>
          <div class="timeStamp with-margin">
            <span>{{ formatTime(message.stamp) }}</span>
          </div>
        </div>
        <div>
          <el-dialog
            title="提示"
            :visible.sync="dialogVisible"
            width="30%"
            :before-close="handleClose">
            <span>是否删除当前聊天记录</span>
            <span slot="footer" class="dialog-footer">
    <el-button @click="dialogVisible = false">取 消</el-button>
    <el-button type="primary" @click="deleteToSessionList">确 定</el-button>
  </span>
          </el-dialog>
        </div>
      </div>
    </div>
    <!-- 分隔线 -->
    <div class="separator"></div>
    <!-- 右边 -->
    <div class="rightarea" v-show="showRightContent">
      <div class="userAvatar">
        <img v-if="avatarUrl" :src="avatarUrl" alt="Recipient Portrait" class="round-image-right">
        <span :style="{ fontSize: '15px' }">{{ userNickName }}</span>
      </div>
      <hr>
      <div class="chat-messages" ref="messageContainer">
        <div v-for="rmessage in histTory" :key="rmessage.id" class="message">
          <div v-if="rmessage.senderUserID === currentUserId" class="sent-message">
            <div class="message-container" :class="rmessage.message !== '' ? 'message-container right-align' : 'message-container'">
              <div v-if="rmessage.message !== ''">{{ rmessage.message }}</div>
              <div v-else-if="rmessage.fileDownloadUrl !== ''">
                <img :src="rmessage.fileDownloadUrl" alt="图片" class="message-image">
              </div>
              <div v-else-if="rmessage.fileLocalPath !== ''">
                <img :src="rmessage.fileLocalPath" alt="图片" class="message-image">
              </div>
            </div>
          </div>
          <div v-else class="received-message">
            <div class="message-container" :class="rmessage.message !== '' ? 'message-container left-align' : 'message-container'">
              <div v-if="rmessage.message !== ''">{{ rmessage.message }}</div>
              <div v-else-if="rmessage.fileDownloadUrl !== ''">
                <img :src="rmessage.fileDownloadUrl" alt="图片" class="message-image">
              </div>
              <div v-else-if="rmessage.fileLocalPath !== ''">
                <img :src="rmessage.fileLocalPath" alt="图片" class="message-image">
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="chat-input">
        <span class="input-placeholder" :class="{ 'hide-placeholder': newMessage }">输入消息...</span>
        <textarea v-model="newMessage" @input="handleInput"
                  @keydown.enter="sendMessage" class="input-field" rows="2" maxlength="300"></textarea>
        <div class="lenght">
          <p>{{ currentInputLength }}/300</p>
        </div>
        <el-button type="primary" style="width: 70px" round size="mini"
                   @click="sendMessage" class="send-button">发送</el-button>
        <el-button type="success" style="width: 70px" round size="mini"
                   @click="openOpen" class="send-img-button">发送图片</el-button>
      </div>
    </div>
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="openrules" label-width="80px">
      <el-form-item label="上传图片" prop="mediaMessage">
        <image-upload v-model="form.newMessage"/>
      </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button type="success" style="width: 70px" round size="mini"
                   @click="startSendMediaMessage">发送图片</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
// import ZIM from '@/js_sdk/zego-ZIMUniplugin-JS/lib';
import ZIM from 'zego-zim-web';
import {
  generateToken,
  getBaseToken,
  getUserInfo,
  getOfficerHistoryByUserId,
  deleteToSessionList,
  getNowUserId,
  saveInDatabase,
  clearUnreadMessageCount,
  getUserByNickName,
  startCounting
} from "@/api/officer/officerchat";

ZIM.create({appID: 2018407450});
var zim = ZIM.getInstance();

export default {
  name: "officerchat",
  data() {
    return {
      title:"",
      openrules:{},
      form:{},
      open:false,
      maxInputLength: 300,
      currentInputLength: 0,
      searchName: '',
      showRightContent: false,
      tempArr: [],
      clicTempContainer: '',
      currentUserId: '',
      rmessage: '',
      avatarUrl: '',
      userNickName: '',
      histTory: [],
      dialogVisible: false,
      currentTime: '',
      messages: [],
      newMessage: '',
      // 搜索参数
      searchInformation: {
        nickName: ''
      },
      dialogueId: ''
    }
  },
  filters: {
    truncate(value) {
      if (value.length > 8) {
        return value.slice(0, 8) + "...";
      } else {
        return value;
      }
    }
  },
  computed: {
    filteredMessages() {
      return this.messages.filter(message => message.nickName !== 'admin');
    },
  },
  created() {
    // 获取当前登录信息(查询历史记录用)
    getNowUserId().then(response => {
      var userId = response.data;
      getOfficerHistoryByUserId(userId).then(res => {
        this.messages = res.data;
      });
    }).catch(error => {
      console.error(error);
    });
    var self = this;
    // 获取当前登录信息(判断谁是发送方向，展示用)
    getNowUserId().then(res => {
      this.currentUserId = res.data.toString()
    })
    // 获取个人信息、获取token、登录ZIM
    getUserInfo().then(function (info) {
      var id = info.data.UserId;
      var userName = info.data.UserName;
      var userInfo = {userID: id, userName: userName};
      getBaseToken().then(tempToken => {
          var token = tempToken.msg
          zim.login(userInfo, token)
            .then(function () {
              console.log("登录成功")
              var ZIMMessageQueryConfig = {
                nextMessage: null,
                messageCount: 10,
                reverse: true
              }
              // 获取消息历史记录
              var curMessageList = []
              var userId = id.toString();
              var conversationID = userId.toString();
              var conversationType = 0;
              var config = {
                count: 10
              }
              function queryMessageCallback({messageList}) {
                curMessageList.push(...messageList);
                self.tempArr.push(messageList)
              }
              zim.queryHistoryMessage(conversationID, conversationType, config).then(queryMessageCallback);
            })
            .catch(function (err) {
              console.log("登录错误信息" + err)
            });
        }
      ).catch(function (error) {
        console.log("获取个人错误信息" + error)
      })
    });
  },

  methods: {
    // 开启图片上传框
    openOpen(){
      this.reset();
      this.open = true;
      this.title = "上传图片发送";
    },
    // 弹窗重置
    reset() {
      this.form = {
        newMessage:''
      };
      this.resetForm("form");
    },
    // 发送多媒体消息
    startSendMediaMessage(){
      if (this.form.newMessage === '') {
        alert("发送图片不能为空")
      }
      var conversationType = 0
      var config = {
        priority: 3,
      };
      var num = this.clicTempContainer
      var toConversationID = num.toString()
      var message = {
        fileLocalPath: this.form.newMessage,
        fileDownloadUrl: this.form.newMessage,
        type: 11,
      };
      var notification = {
        onMessageAttached: function (message) {
          console.log("已发送", message)
        }
      }
      zim.sendMediaMessage(message, toConversationID, conversationType, config, notification).then(resp => {
        getNowUserId().then(res => {
          var id = res.data;
          // TODO 根据会话id查询接收人id
          var sessionListDTO = {
            conversationId: resp.message.senderUserID.toString() + resp.message.conversationID.toString(),
            userId: id.toString(),
            recipientId: resp.message.conversationID.toString(),
            type: 1,
            message: this.form.newMessage,
          }
          saveInDatabase(sessionListDTO).then(res => {
            var conversationID = resp.message.conversationID.toString()
            var conversationType = 0;
            var curMessageList = []
            var config = {
              nextMessage: null,
              count: 100,
              reverse: true
            }
            zim.queryHistoryMessage(conversationID, conversationType, config).then(resw => {
              getNowUserId().then(response => {
                var userId = response.data
                getOfficerHistoryByUserId(userId).then(reso => {
                  this.messages = reso.data;
                  curMessageList = resw.messageList
                  this.histTory = curMessageList
                  this.newMessage = ''
                  this.currentInputLength = 0;
                  console.log("聊天会话保存成功")
                  var RecipientVO = {
                    conversationId: resp.message.senderUserID.toString() + resp.message.conversationID.toString()
                  }
                  startCounting().then(r => {
                    console.log("评分更改")
                    clearUnreadMessageCount(RecipientVO).then(tempResp => {
                      this.$nextTick(() => {
                        this.scrollChatToBottom();
                      });
                      console.log("未读消息已清除")
                      this.reset();
                      this.open = false;
                    })
                  })
                })
              })
            }).catch(res => {
              console.log("聊天会话保存失败")
            })
          })
          console.log("消息发送成功")
        })
        // });
      }).catch(res => {
        console.log("消息发送失败")
      })
    },
    // 输入文本消息长度限制
    handleInput() {
      this.currentInputLength = this.newMessage.length;
      if (this.newMessage.length > this.maxInputLength) {
        this.newMessage = this.newMessage.slice(0, this.maxInputLength);
      }
    },
    // 右边消息界面时间参数格式化
    formatTimestamp(timestamp) {
      const date = new Date(timestamp);
      const now = new Date();
      const today = new Date(now.getFullYear(), now.getMonth(), now.getDate());
      const yesterday = new Date(now.getFullYear(), now.getMonth(), now.getDate() - 1);
      const beforeYesterday = new Date(now.getFullYear(), now.getMonth(), now.getDate() - 2);
      const isToday = date >= today;
      const isYesterday = !isToday && date >= yesterday;
      const isBeforeYesterday = !isToday && !isYesterday && date >= beforeYesterday;
      if (isToday) {
        const hours = date.getHours();
        const minutes = date.getMinutes().toString().padStart(2, '0');
        return hours < 12 ? `上午 ${hours}:${minutes}` : `下午 ${hours % 12 || 12}:${minutes}`;
      } else if (isYesterday) {
        return '昨天';
      } else if (isBeforeYesterday) {
        return '前天';
      }
      const daysAgo = Math.ceil((now - date) / (1000 * 60 * 60 * 24));
      if (daysAgo <= 30) {
        return `${daysAgo} 天前`;
      }

      const monthsAgo = now.getMonth() - date.getMonth() + (12 * (now.getFullYear() - date.getFullYear()));
      if (monthsAgo <= 6) {
        return `${monthsAgo} 个月前`;
      }

      return `${date.getFullYear()}年${date.getMonth() + 1}月${date.getDate()}日`;
    },
    // 左边搜索框，根据用户昵称查询
    searchReturnButton() {
      if (this.searchName != '') {
        var nickName = this.searchName; // 获取输入的搜索字符串
        // 调用后端接口进行模糊查询
        getUserByNickName(nickName).then(res => {
          this.messages = res.rows;
        }).catch(error => {
          console.error(error);
        });
      } else {
        getNowUserId().then(response => {
          var userId = response.data;
          getOfficerHistoryByUserId(userId).then(res => {
            this.messages = res.data;
          });
        })
      }
    },
    // 发送消息
    sendMessage() {
      if (this.newMessage === '') {
        alert("发送消息不能为空")
      }
      var conversationType = 0
      var config = {
        priority: 3,
      };
      var num = this.clicTempContainer
      var toConversationID = num.toString()
      // var toConversationID = selectedMessage.conversationId
      var messageTextObj = {
        type: 1,
        message: this.newMessage,
        extendedData: ''
      };
      var notification = {
        onMessageAttached: function (message) {
          console.log("已发送", message)
        }
      }
      zim.sendMessage(messageTextObj, toConversationID, conversationType, config, notification).then(resp => {
        // zim.sendMessage(messageTextObj, toConversationID, conversationType, config, notification).then(function ({ message }) {
        //   zim.on('receivePeerMessage', function (zim, { messageList, fromConversationID }) {
        //     console.log(messageList)
        // console.log("adasddasdasdad")
        //   console.log(messageList, fromConversationID);
        getNowUserId().then(res => {
          var id = res.data;
          // this.newMessage = ''
          // TODO 根据会话id查询接收人id
          var sessionListDTO = {
            conversationId: resp.message.senderUserID.toString() + resp.message.conversationID.toString(),
            // conversationId: 613911415101,
            // userId: resp.message.senderUserID.toString(),
            userId: id.toString(),
            recipientId: resp.message.conversationID.toString(),
            // recipientId: 415101,
            type: 2,
            message: resp.message.message,
          }
          // this.histTory = messageList
          saveInDatabase(sessionListDTO).then(res => {
            var conversationID = resp.message.conversationID.toString()
            var conversationType = 0;
            var curMessageList = []
            var config = {
              nextMessage: null,
              count: 100,
              reverse: true
            }
            zim.queryHistoryMessage(conversationID, conversationType, config).then(resw => {
              getNowUserId().then(response => {
                var userId = response.data
                getOfficerHistoryByUserId(userId).then(reso => {
                  this.messages = reso.data;
                  curMessageList = resw.messageList
                  this.histTory = curMessageList
                  this.newMessage = ''
                  this.currentInputLength = 0;
                  console.log("聊天会话保存成功")
                  var RecipientVO = {
                    conversationId: resp.message.senderUserID.toString() + resp.message.conversationID.toString()
                  }
                  startCounting().then(r => {
                    console.log("评分更改")
                    clearUnreadMessageCount(RecipientVO).then(tempResp => {
                      console.log("未读消息已清除")
                      this.$nextTick(() => {
                        this.scrollChatToBottom();
                      });
                    })
                  })
                })
              })
            }).catch(res => {
              console.log("聊天会话保存失败")
            })
          })
          console.log("消息发送成功")
        })
        // });
      }).catch(res => {
        console.log("消息发送失败")
      })
    },
    // 左边界面聊天记录展示时间格式化
    formatTime(stamp) {
      const now = new Date();
      const diff = Math.floor((now - stamp) / (1000 * 60));
      if (diff < 1) {
        return '刚刚';
      } else if (diff < 60) {
        return `${diff}分钟前`;
      } else if (diff < 60 * 24) {
        const hours = Math.floor(diff / 60);
        return `${hours}小时前`;
      } else {
        const days = Math.floor(diff / (60 * 24));
        return `${days}天前`;
      }
    },
    // 点击查看发送人和接收人得历史记录
    handleClick(message) {
      this.showRightContent = true;
      this.clicTempContainer = message.recipientId
      this.avatarUrl = message.recipientPortrait
      this.userNickName = message.nickName
      this.rmessage = message
      // console.log(message.conversationId)
      // console.log(message.recipientId)
      this.histTory = message
      var curMessageList = [];
      var tempId = message.recipientId
      // var id = message.conversationId
      // var conversationID = id.toString();
      // var conversationID = message.conversationId;
      // var id = 415101;
      var conversationID = tempId.toString();
      var conversationType = 0;
      var config = {
        nextMessage: null,
        count: 100,
        reverse: true
      }
      zim.queryHistoryMessage(conversationID, conversationType, config).then(resp => {
        var RecipientVO = {
          conversationId: message.conversationId
        }
        clearUnreadMessageCount(RecipientVO).then(res => {
          getNowUserId().then(response => {
            var userId = response.data;
            getOfficerHistoryByUserId(userId).then(reso => {
              this.messages = reso.data;
              // console.log(this.messages)
              console.log("未读消息已清除")
              curMessageList = resp.messageList
              this.histTory = curMessageList
              this.$nextTick(() => {
                this.scrollChatToBottom();
              });
            });
          })
        })
      })
    },
    // 删除会话列表的弹框关闭
    handleClose(done) {
      this.$confirm('确认关闭？')
        .then(_ => {
          done();
        })
        .catch(_ => {
        });
    },
    // 点击出现删除会话列表的弹框
    handleRightClick(message) {
      this.dialogueId = message
      this.dialogVisible = true;
    },
    // 确认删除会话列表
    deleteToSessionList() {
      alert(this.dialogueId.conversationId)
      var RecipientVO = {
        conversationId: this.dialogueId.conversationId
      }
      deleteToSessionList(RecipientVO).then(res => {
        this.dialogVisible = false;
        // this.getOfficerHistory();
      })
    },
    // 点击左边用户，右边展示聊天记录滑动至底部
    scrollChatToBottom() {
      const chatContainer = this.$refs.messageContainer;
      chatContainer.scrollTop = chatContainer.scrollHeight;
    }
  },
  mounted() {
    let that = this
    // that.getOfficerHistory();
    // 接受消息回调
    zim.on('receivePeerMessage', function (zim, {messageList, fromConversationID}) {
      // console.log(that.histTory)
      for (var i = 0; i < that.messages.length; i++) {
        for (var j = 0; j < messageList.length; j++) {
          if (that.messages[i].recipientId === messageList[j].senderUserID) {
            that.messages[i].tamp = messageList[j].timestamp;
            that.messages[i].message = messageList[j].message;
            that.messages[i].unreadMessageCount++;
            that.histTory.push(messageList[0])
          }
        }
      }
    });
  }
}
</script>

<style scoped lang="scss">
.message-container {
  border-radius: 30px; // 消息容器圆角大小
  padding: 5px; // 消息容器内边距大小
  display: inline-block; // 消息容器以内联块级元素展示
}

.container {
  overflow: hidden;
  display: flex; // 弹性布局
  height: 100vh; // 高度填充100%
}

.leftarea {
  width: 22%; // 左侧区域占比
  height: 100%; //高度占据父容器的100%
  display: flex;
  flex-direction: column; // 垂直方向排列子元素
}

.separator {
  width: 6px; // 分割线宽度
  background-color: #f0f0f0; // 分割线背景颜色
}

.rightarea {
  flex-grow: 1; // 右侧区域在剩余空间中拉伸
  height: 100%;
  width: 78%; // 宽度占据整个页面剩下的75%
  // padding: 0px; // 内边距大小
  display: flex;
  flex-direction: column;
  overflow-x: hidden;
  max-width: 78%
}

.chat-messages {
  flex-grow: 1;
  padding: 20px;
  overflow-y: auto; // Y轴溢出时显示滚动条
  border: 1px solid white; // 边框样式
}

.message {
  margin-bottom: 30px; // 消息间距
  padding-left: 20px // 左侧内边距大小
}

.chat-input {
  // 右侧输入框
  display: flex;
  align-items: center; // 垂直居中
  justify-content: space-between; // 两端对齐
  padding: 0px; // 内边距大小
  position: sticky; // 滚动时固定在顶部
  bottom: 0; // 底部对齐
  background-color: #f2f2f2; // 聊天框背景颜色
  border-top: 1px solid #ccc; // 顶部边框样式
}

.input-placeholder {
  position: absolute;
  top: 10px;
  left: 10px;
  color: #bfbfbf;
}

.input-field {
  flex-grow: 1; // 输入框拉伸填充剩余空间
  height: 100px;
  font-size: 16px;
}

.sent-message {
  text-align: right; // 发送消息右对齐
}

.send-button {
  position: absolute;
  top: 0;
  right: 20px;
  margin-top: 15px;
  margin-right: 5px;
}
.send-img-button {
  position: absolute;
  top: 0;
  right: 20px;
  margin-top: 15px;
  margin-right: 85px;
}
.lenght {
  position: absolute;
  top: 0;
  right: 20px;
  margin-top: 55px;
  margin-right: 5px;
}

.received-message {
  text-align: left; // 接收消息左对齐
}

.right-align {
  background-color: #c4def6; // 发送消息背景颜色
}

.left-align {
  background-color: #e2e2e2; // 接收消息背景颜色
}

.myContainer {
  display: flex;
  align-items: flex-start; // 垂直方向靠上对齐
}

.custom-input {
  margin-bottom: 1px; // 左侧输入框距离下方间距
}

.round-image {
  width: 43px; // 左侧展示图片宽度
  height: 43px; // 左侧展示图片高度
  border-radius: 50%; // 左侧图片圆角为50%
  margin-right: 10px; // 左侧展示图片右侧距离

}

.round-image-right {
  // 右侧顶部图片展示
  width: 43px;
  height: 43px;
  border-radius: 50%;
  margin-right: 10px;
}

.large-text {
  font-size: 18px; // 左侧昵称大号字体大小
}

.message-row {
  display: flex;
  align-items: center; // 垂直居中对齐
  justify-content: space-between; // 两端对齐
}

.timeStamp {
  margin-top: 10px; // 左侧时间戳顶部外边距
}

.text-container {
  margin-left: 10px; // 左侧昵称文本容器左侧外边距
}

.small-text {
  font-size: 12px; // 左侧消息内容展示小号文本字体大小
}

.with-margin {
  margin-top: 10px; // 顶部外边距
  margin-right: 10px; // 右侧外边距
}

.clicked {
  background-color: #f2f2f2; // 被点击的背景颜色
  padding: 10px; // 内边距大小
  margin: -10px; // 外边距负值，可实现点击效果
}

.hide-placeholder {
  display: none;
}

.unread-count {
  // 未读消息计数器
  position: absolute; // 绝对定位
  top: -5px; // 顶部距离
  right: -5px; // 右侧距离
  background-color: red;
  color: white; // 文本颜色
  width: 20px;
  height: 20px;
  border-radius: 50%;
  text-align: center; // 文字居中
  line-height: 20px; // 行高与高度相同等于垂直居中
}

.userAvatar {
  display: flex;
  align-items: center;
  position: relative; // 相对定位
  top: 20px;
  margin-bottom: 30px;
  left: 10px;
}

hr {
  width: 100%;
  border-color: #f0f0f0;
}

.userAvatar img {
  width: 43px; // 头像尺寸
  height: 43px;
  border-radius: 50%;
  margin-right: 10px; // 头像和昵称之间的距离
}

.userAvatar span {
  font-size: 20px; // 昵称字体大小
}

.userAvatar hr {
  display: block; // 设置 hr 元素为块级展示
}
.message-image {
  max-width: 200px; /* 设置最大宽度 */
  max-height: 200px; /* 设置最大高度 */
  /* 如果您希望固定大小，可以使用以下样式 */
  /* width: 200px; */
  /* height: 200px; */
  object-fit: cover; /* 图片填充方式，保持长宽比的同时填充容器 */
  border-radius: 30px
}
</style>
