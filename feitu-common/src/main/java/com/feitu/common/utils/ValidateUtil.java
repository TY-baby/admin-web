package com.feitu.common.utils;


import com.feitu.common.result.Result;

import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import java.util.HashMap;
import java.util.Map;

public class ValidateUtil {
    /**
     *
     * 从第三组那里拿过来的原始方法
     * @description:返回参数错误信息
     * @author: yjx
     * @date: 2023/7/25 15:47
     * @param: [bindingResult]
     * @return: com.example.canteen.utils.Result
     **/
    public static Result<HashMap> getValidateError(BindingResult bindingResult) {
        if (!bindingResult.hasErrors()) {
            return null;
        }
        Map<String, String> fieldErrors = new HashMap<>();
        for (FieldError error : bindingResult.getFieldErrors()) {
            fieldErrors.put(error.getField(), error.getCode() + " | " + error.getDefaultMessage());
        }
        HashMap<String, Object> result = new HashMap<>();
        result.put("fieldErrors", fieldErrors);
        return Result.result(HashMap.class).setCode(400).setMssage(fieldErrors.toString()).setData(result);
    }


    /**
     * 参数校验返回方法（正常使用的）
     * @param bindingResult
     * @return
     */
    public static Result<String> getLoginValidateError(BindingResult bindingResult) {

        if (!bindingResult.hasErrors()) {
            return null;
        }
        String defaultMessage = bindingResult.getFieldErrors().get(0).getDefaultMessage();
        return Result.result(String.class).setCode(400).setMssage("参数错误").setData(defaultMessage);
    }
}
