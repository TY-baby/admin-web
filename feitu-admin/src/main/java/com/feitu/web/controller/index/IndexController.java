package com.feitu.web.controller.index;

import com.feitu.common.core.domain.AjaxResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.feitu.common.core.domain.AjaxResult.success;

@RestController
@RequestMapping("/index")
public class IndexController {
    public AjaxResult memberCount(){
        return success("");
    }

}
