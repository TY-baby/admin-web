package com.feitu.money.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.alipay.api.AlipayApiException;
import com.alipay.api.response.AlipayFundTransUniTransferResponse;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.money.mapper.OrderMapper;
import com.feitu.money.model.TransferRecordsAlipay;
import com.feitu.money.service.TopUpService;
import com.feitu.money.utils.AliUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.money.domain.MoneyTransferRecordsAlipay;
import com.feitu.money.service.IMoneyTransferRecordsAlipayService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 转账记录Controller
 *
 * @author feitu
 * @date 2023-10-24
 */
@RestController
@Slf4j
@RequestMapping("/money/MoneyTransferRecordsAlipay")
public class MoneyTransferRecordsAlipayController extends BaseController {
    @Autowired
    private IMoneyTransferRecordsAlipayService moneyTransferRecordsAlipayService;

    /**
     * 查询转账记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyTransferRecordsAlipay:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyTransferRecordsAlipay moneyTransferRecordsAlipay) {
        startPage();
        List<MoneyTransferRecordsAlipay> list = moneyTransferRecordsAlipayService.selectMoneyTransferRecordsAlipayList(moneyTransferRecordsAlipay);
        return getDataTable(list);
    }

    /**
     * 导出转账记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyTransferRecordsAlipay:export')")
    @Log(title = "转账记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyTransferRecordsAlipay moneyTransferRecordsAlipay) {
        List<MoneyTransferRecordsAlipay> list = moneyTransferRecordsAlipayService.selectMoneyTransferRecordsAlipayList(moneyTransferRecordsAlipay);
        ExcelUtil<MoneyTransferRecordsAlipay> util = new ExcelUtil<MoneyTransferRecordsAlipay>(MoneyTransferRecordsAlipay.class);
        util.exportExcel(response, list, "转账记录数据");
    }

    /**
     * 获取转账记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyTransferRecordsAlipay:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(moneyTransferRecordsAlipayService.selectMoneyTransferRecordsAlipayById(id));
    }

    /**
     * 新增转账记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyTransferRecordsAlipay:add')")
    @Log(title = "转账记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyTransferRecordsAlipay moneyTransferRecordsAlipay) {
        return toAjax(moneyTransferRecordsAlipayService.insertMoneyTransferRecordsAlipay(moneyTransferRecordsAlipay));
    }

    /**
     * 修改转账记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyTransferRecordsAlipay:edit')")
    @Log(title = "转账记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyTransferRecordsAlipay moneyTransferRecordsAlipay) {
        return toAjax(moneyTransferRecordsAlipayService.updateMoneyTransferRecordsAlipay(moneyTransferRecordsAlipay));
    }

    @Autowired
    private AliUtils aliUtils;
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private TopUpService topUpService;

    /**
     * 提现
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyTransferRecordsAlipay:remove')")
    @Log(title = "提现通过", businessType = BusinessType.UPDATE)
    @PostMapping("/{ids}")
    public AjaxResult remove(@PathVariable String ids) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentDate = new Date();
        String formattedDate = sdf.format(currentDate);
        String outBizNo = ids;
        String status = "UNDERWAY";
        String operid = String.valueOf(SecurityUtils.getUserId());
        String oper = SecurityUtils.getUsername();
        TransferRecordsAlipay record = new TransferRecordsAlipay();
        record.setOutBizNo(outBizNo);
        record.setOper(oper);
        record.setOperid(Long.valueOf(operid));
        record.setEditTime(formattedDate);
        //拒绝提现
//        if ("REJECTED".equals(status)) {
//            record.setStatus(status);
//            if (topUpService.editTransfer(record) == 1) {
////                log.warn("{\"code\":200,\"err_tips\":\"success\",\"status\":\"REJECTED\"}");
////                System.exit(1);
//                return success();
//            } else {
////                log.warn("{\"code\":400,\"err_tips\":\"FAILED\"}");
////                System.exit(1);
//                return success();
//            }
//        }
        if ("UNDERWAY".equals(status) == false) {
            return error();
        }
        //进行中
        record.setStatus(status);
        if (topUpService.underwayTransfer(record) == 0) {
//            log.warn("{\"code\":400,\"err_tips\":\"REPEAT OR FAILED\"}");
//            System.exit(1);
            return error();
        }


//        try {
//
        TransferRecordsAlipay transferRecordsAlipay = topUpService.underwayQuery(outBizNo);
//
//            AlipayFundTransUniTransferResponse response = aliUtils.transferAli(outBizNo, transferRecordsAlipay.getAccount(), transferRecordsAlipay.getName(), transferRecordsAlipay.getTransAmount(), "飞兔提现");
//            if (response.isSuccess()) {
//                log.info(outBizNo + "转账成功");

//                transferRecordsAlipay.setPayFundOrderId(response.getPayFundOrderId());
//                transferRecordsAlipay.setOrderId(response.getOrderId());
//                transferRecordsAlipay.setStatus(response.getStatus());
//                transferRecordsAlipay.setTransDate(response.getTransDate());
//                transferRecordsAlipay.setResponseBody(response.getBody());
        transferRecordsAlipay.setOper(SecurityUtils.getUsername());
        transferRecordsAlipay.setOperid(SecurityUtils.getUserId());
        transferRecordsAlipay.setEditTime(formattedDate);
//                try {
//                    topUpService.doTransfer(transferRecordsAlipay);     //公司记录表加记录 账户减余额
//
//                } catch (RuntimeException e) {
////                    log.error(e.getMessage());
//                }


        return success();
//            } else {
//                log.error("转账失败，原因：" + response.getSubMsg());
//                transferRecordsAlipay.setStatus("FAILED");
//                transferRecordsAlipay.setResponseBody(response.getBody());
//                transferRecordsAlipay.setOper(oper);
//                transferRecordsAlipay.setOperid(Long.valueOf(operid));
//                transferRecordsAlipay.setEditTime(formattedDate);
//                topUpService.editTransfer(transferRecordsAlipay);
////                System.out.println("{\"code\":400,\"err_tips\":\"" + response.getSubMsg() + "\"}");
//                error();
////                System.exit(1);
//            }
//        } catch (AlipayApiException e) {
//            throw new RuntimeException(e);
//        }
//        System.exit(2);

//        return success();
    }

//    /**
//     * 旧提现
//     * @param ids
//     * @return
//     */
//    @PreAuthorize("@ss.hasPermi('money:MoneyTransferRecordsAlipay:remove')")
//    @Log(title = "提现通过", businessType = BusinessType.UPDATE)
//    @PostMapping("/{ids}")
//    public AjaxResult remove(@PathVariable String ids) {
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        Date currentDate = new Date();
//        String formattedDate = sdf.format(currentDate);
//        String outBizNo = ids;
//        String status = "UNDERWAY";
//        String operid = String.valueOf(SecurityUtils.getUserId());
//        String oper = SecurityUtils.getUsername();
//        TransferRecordsAlipay record = new TransferRecordsAlipay();
//        record.setOutBizNo(outBizNo);
//        record.setOper(oper);
//        record.setOperid(Long.valueOf(operid));
//        record.setEditTime(formattedDate);
//        //拒绝提现
//        if ("REJECTED".equals(status)) {
//            record.setStatus(status);
//            if (topUpService.editTransfer(record) == 1) {
////                log.warn("{\"code\":200,\"err_tips\":\"success\",\"status\":\"REJECTED\"}");
////                System.exit(1);
//                return success();
//            } else {
////                log.warn("{\"code\":400,\"err_tips\":\"FAILED\"}");
////                System.exit(1);
//                return success();
//            }
//        }
//        if ("UNDERWAY".equals(status) == false) {
//            return error();
//        }
//        //进行中
//        record.setStatus(status);
//        if (topUpService.underwayTransfer(record) == 0) {
////            log.warn("{\"code\":400,\"err_tips\":\"REPEAT OR FAILED\"}");
////            System.exit(1);
//            return error();
//        }
//
//
//        try {
//
//            TransferRecordsAlipay transferRecordsAlipay = topUpService.underwayQuery(outBizNo);
//
//            AlipayFundTransUniTransferResponse response = aliUtils.transferAli(outBizNo, transferRecordsAlipay.getAccount(), transferRecordsAlipay.getName(), transferRecordsAlipay.getTransAmount(), "飞兔提现");
//            if (response.isSuccess()) {
////                log.info(outBizNo + "转账成功");
//
//                transferRecordsAlipay.setPayFundOrderId(response.getPayFundOrderId());
//                transferRecordsAlipay.setOrderId(response.getOrderId());
//                transferRecordsAlipay.setStatus(response.getStatus());
//                transferRecordsAlipay.setTransDate(response.getTransDate());
//                transferRecordsAlipay.setResponseBody(response.getBody());
//                transferRecordsAlipay.setOper("admin");
//                transferRecordsAlipay.setOperid(Long.valueOf(1L));
//                transferRecordsAlipay.setEditTime(formattedDate);
//                try {
//                    topUpService.doTransfer(transferRecordsAlipay);     //公司记录表加记录 账户减余额
//
//                } catch (RuntimeException e) {
////                    log.error(e.getMessage());
//                }
//
//
//                return success();
//            } else {
//                log.error("转账失败，原因：" + response.getSubMsg());
//                transferRecordsAlipay.setStatus("FAILED");
//                transferRecordsAlipay.setResponseBody(response.getBody());
//                transferRecordsAlipay.setOper(oper);
//                transferRecordsAlipay.setOperid(Long.valueOf(operid));
//                transferRecordsAlipay.setEditTime(formattedDate);
//                topUpService.editTransfer(transferRecordsAlipay);
////                System.out.println("{\"code\":400,\"err_tips\":\"" + response.getSubMsg() + "\"}");
//                error();
////                System.exit(1);
//            }
//        } catch (AlipayApiException e) {
//            throw new RuntimeException(e);
//        }
////        System.exit(2);
//
//        return success();
//    }


    /**
     * 拒绝提现
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyTransferRecordsAlipay:reject')")
    @Log(title = "拒绝提现", businessType = BusinessType.UPDATE)
    @PostMapping("/reject/{ids}")
    public AjaxResult reject(@PathVariable String ids) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date currentDate = new Date();
        String formattedDate = sdf.format(currentDate);
        String outBizNo = ids;
        String status = "REJECTED";
        String operid = String.valueOf(SecurityUtils.getUserId());
        String oper = SecurityUtils.getUsername();
        TransferRecordsAlipay record = new TransferRecordsAlipay();
        record.setOutBizNo(outBizNo);
        record.setOper(oper);
        record.setOperid(Long.valueOf(operid));
        record.setEditTime(formattedDate);
        //拒绝提现
        record.setStatus(status);
        if (topUpService.rejectTransfer(record) == 1) {
            return success();
        } else {
            return error();
        }
    }

    @PostMapping("/findFund")
    public ResponseEntity findFund() {
        try {
            return ResponseEntity.ok("{\"code\":\"200\",\"msg\":" + aliUtils.findFund() + "}");
        } catch (AlipayApiException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
