package com.feitu.money.consumer;


import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.broadcast.service.IBroadcastMemberService;
import com.feitu.common.config.FeiTuConfig;
import com.feitu.common.utils.file.FileUploadUtils;
import com.feitu.money.config.FamilySettlementMqCycleConfig;
import com.feitu.money.config.FamilySettlementMqMonthConfig;
import com.feitu.money.mapper.FamilySettlementMapper;
import com.feitu.money.model.AnchorReceived;
import com.feitu.money.model.MoneySettlementLetter;
import com.feitu.money.service.FamilySettlementService;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

import static com.feitu.money.utils.DateTimeUtil.getLastMonth;
import static com.feitu.money.utils.DateTimeUtil.getLastPeriod;

/**
 * 公会结算函结算规则：取该周期内该公会所有结算礼物收益的90%（四舍五入到实际人民币的分位）为该周期结算金额，次月15日结算剩余部分（每个周期礼物收益四舍五入后到分位的金额减去该周期已生成结算函金额）
 */
@Component
@Slf4j
public class FamilySettlementConsumer {
//    @Autowired
//    private IBroadcastMemberService iBroadcastMemberService;
//    @Autowired
//    private IBroadcastGuildService iBroadcastGuildService;
//        @Autowired
//    private FamilySettlementService familySettlementService;
//    @Autowired
//    private FamilySettlementMapper familySettlementMapper;
//
//    /**
//     * 按周期生成
//     *
//     */
//    @RabbitListener(queues = FamilySettlementMqCycleConfig.QUEUE_NAME_CYCLE)
//    public void cycle(String message) {
//        log.info("Received:" + message+".Start Create Cycle FamilySettlement");
//        try {
//            if(familySettlementService.cycle()==1){
//                log.info("Create Cycle FamilySettlement Success");
//            }
//        } catch (RuntimeException e) {
//            log.error("Create Cycle FamilySettlement Failed.Msg:"+e.getMessage());
//        }
//    }
//
//    /**
//     * 按月生成10%
//     */
//    @RabbitListener(queues = FamilySettlementMqMonthConfig.QUEUE_NAME_MONTH)
//    @Transactional
//    public void month(String message) {
//        log.info("Received:" + message+".Start Create Month FamilySettlement");
//        try {
//            if(familySettlementService.month()==1){
//                log.info("Create Month FamilySettlement Success");
//            }
//        } catch (RuntimeException e) {
//            log.error("Create Month FamilySettlement Failed.Msg:"+e.getMessage());
//        }
//    }



//    private String generatePdfReport(String startTime, String endTime, String familyId, String familyName, String companyName, String total) {
//        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
//        Document document = new Document();
//
//        try {
//            PdfWriter.getInstance(document, byteArrayOutputStream);
//            document.open();
//            BaseFont bf = BaseFont.createFont("fonts/SimHei.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
//            Font font = new Font(bf, 10);
//            Font fontTitle = new Font(bf, 12);
//
//            SimpleDateFormat parser = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//            SimpleDateFormat formatter = new SimpleDateFormat("yyyy年MM月dd日");
//
//            Date startDate = parser.parse(startTime);
//            Date endDate = parser.parse(endTime);
//
//            String formattedStartDate = formatter.format(startDate);
//            String formattedEndDate = formatter.format(endDate);
//
//            String date = formattedStartDate.substring(0, 8) +
//                    formattedStartDate.substring(8) + "-" +
//                    formattedEndDate.substring(8);
//
//            Paragraph title = new Paragraph("公司家族" + date + "业绩结算确认函\n ", fontTitle);
//            title.setAlignment(Element.ALIGN_CENTER);
//            document.add(title);
//
//            PdfPTable table = new PdfPTable(7);
//
//            for (int i = 0; i < 7; i++) {
//                if (i == 0) {
//                    table.addCell(new PdfPCell(new Paragraph("序号", font)));
//                } else if (i == 1) {
//                    table.addCell(new PdfPCell(new Paragraph("公会类型", font)));
//                } else if (i == 2) {
//                    table.addCell(new PdfPCell(new Paragraph("公会id", font)));
//                } else if (i == 3) {
//                    table.addCell(new PdfPCell(new Paragraph("公会名", font)));
//                } else if (i == 4) {
//                    table.addCell(new PdfPCell(new Paragraph("公司名称", font)));
//                } else if (i == 5) {
//                    table.addCell(new PdfPCell(new Paragraph("价税合计总金额（人民币元）", font)));
//                } else if (i == 6) {
//                    table.addCell(new PdfPCell(new Paragraph("备注", font)));
//                }
//            }
//
//            for (int col = 0; col < 7; col++) {
//                if (col == 0) {
//                    table.addCell(new PdfPCell(new Paragraph("1", font)));
//                } else if (col == 1) {
//                    table.addCell(new PdfPCell(new Paragraph("公司公会", font)));
//                } else if (col == 2) {
//                    table.addCell(new PdfPCell(new Paragraph(familyId, font)));
//                } else if (col == 3) {
//                    table.addCell(new PdfPCell(new Paragraph(familyName, font)));
//                } else if (col == 4) {
//                    table.addCell(new PdfPCell(new Paragraph(companyName, font)));
//                } else if (col == 5) {
//                    table.addCell(new PdfPCell(new Paragraph(total, font)));
//                } else if (col == 6) {
//                    table.addCell(new PdfPCell(new Paragraph("", font)));
//                }
//            }
//
//
//            PdfPCell cellRow3Col1to3 = new PdfPCell(new Paragraph("价税合计总金额(本期结算金额): ", font));
//            cellRow3Col1to3.setColspan(3);
//            table.addCell(cellRow3Col1to3);
//
//            PdfPCell cellRow3Col4to7 = new PdfPCell(new Paragraph("大写金额:人民币肆万玖仟陆佰贰拾肆元整", font));
//            cellRow3Col4to7.setColspan(4);
//            table.addCell(cellRow3Col4to7);
//
//            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy年MM月dd日");
//            Date currentDate = new Date();
//            String formattedDate = dateFormat.format(currentDate);
//
//            PdfPCell cellRow4 = new PdfPCell(new Paragraph("说明:\n" +
//                    "一般纳税人：价税合计总金额=公会总结算金额\n" +
//                    "小规模纳税人：价税合计总金额=公会总结算金额*（1-1%）\n" +
//                    "公会结算总金额可在主播明细表查询\n" +
//                    "本期业绩确认函数据确认无误后，本期及前期业绩全部结算完毕！", font));
//            cellRow4.setColspan(7);
//            table.addCell(cellRow4);
//
//            PdfPCell cellRow5Col1to4 = new PdfPCell(new Paragraph("甲方开票信息：\n" +
//                    "公司名称（盖章）：四川星火互娱网络信息科技有限公司\n" +
//                    "纳税人识别号：91510703MAD0FG3F8D\n" +
//                    "地址：四川绵阳市涪城花园路9号绵阳涪城万达广场6栋二单元14楼星火互娱\n" +
//                    "开户行及账号：中国银行股份有限公司绵阳永兴支行 126682473424\n" +
//                    "联系人：尹堋\n" +
//                    "联系方式：18030969963\n" +
//                    "日期：" + formattedDate, font));
//            cellRow5Col1to4.setColspan(4);
//            table.addCell(cellRow5Col1to4);
//
//            PdfPCell cellRow5Col5to7 = new PdfPCell(new Paragraph("乙方确认：\n" +
//                    "联系人：\n" +
//                    "联系方式：\n" +
//                    "日期：" + formattedDate, font));
//            cellRow5Col5to7.setColspan(3);
//            table.addCell(cellRow5Col5to7);
//
//            document.add(table);
//
//            document.close();
//            InputStream inputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
//
//            MultipartFile multipartFile = new MockMultipartFile(
//                    "file",
//                    "filename.pdf",
//                    "application/pdf",
//                    inputStream
//            );
//
//
//            String filePath = FeiTuConfig.getUploadPath();
//            String fileName = FileUploadUtils.upload(filePath, multipartFile);
//
//            return fileName;
//        } catch (DocumentException | IOException e) {
//            e.printStackTrace();
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//        return null;
//    }
}
