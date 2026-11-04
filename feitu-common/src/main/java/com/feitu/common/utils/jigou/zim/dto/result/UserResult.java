package com.feitu.common.utils.jigou.zim.dto.result;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.feitu.common.utils.jigou.zim.dto.result.queryuseronlinestate.ResultStatus;
import com.feitu.common.utils.jigou.zim.dto.ZIMResult;
import com.feitu.common.utils.jigou.zim.dto.result.userregister.ResultInfo;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/12/14 19:47
 * \* Description:
 * \ zim注册返回类
 */
@Data
@ToString(callSuper = true) //输出加上父类字段
public class UserResult extends ZIMResult{

    //存在用户
    @JsonProperty("Result")
    private List<ResultStatus> result;

    //失败信息列表。
    @JsonProperty("ErrorList")
    private List<ResultInfo> errorList;

}
