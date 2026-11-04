package com.feitu.treasurebox.service;

import com.feitu.common.utils.zego.message.RequestParamVO;
import com.feitu.system.domain.SysNotice;
import com.feitu.treasurebox.domain.MessageVO;
import com.feitu.treasurebox.domain.SendPeerMessageVO;

public interface ISystemMessage {

    public RequestParamVO getRequestParamVO(SysNotice sysNotice);

    public SendPeerMessageVO getSendPeerMessageVO(SysNotice sysNotice);

    public MessageVO getMessageVO();

}
