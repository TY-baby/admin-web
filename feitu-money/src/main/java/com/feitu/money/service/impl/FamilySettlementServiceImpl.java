package com.feitu.money.service.impl;


import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.common.config.FeiTuConfig;
import com.feitu.common.utils.file.FileUploadUtils;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.feitu.money.utils.DateTimeUtil.getLastMonth;
import static com.feitu.money.utils.DateTimeUtil.getLastPeriod;

@Service
@Slf4j
public class FamilySettlementServiceImpl implements FamilySettlementService {
    @Autowired
    private FamilySettlementMapper familySettlementMapper;
    @Autowired
    private IBroadcastGuildService iBroadcastGuildService;

    @Override
    public BigDecimal findFamilyTotalByTime(Long familyId, String startTime, String endTime) {
        return familySettlementMapper.findFamilyTotalByTime(familyId, startTime, endTime);
    }

    @Override
    public int createLetter(Long familyId, String familyName, String familyCompany, String periodStartDate, String periodEndDate, BigDecimal totalAmount, String settlementLetterPath, Long status, Long hidden, Long isMonth) {
        return familySettlementMapper.createLetter(familyId, familyName, familyCompany, periodStartDate, periodEndDate, totalAmount, settlementLetterPath, status, hidden, isMonth);
    }

    @Override
    public List<MoneySettlementLetter> findLetterByMonth(String startTime, String endTime) {
        return familySettlementMapper.findLetterByMonth(startTime, endTime);
    }

    @Override
    public List<Long> findFamilyIdByTime(String startTime, String endTime) {
        return familySettlementMapper.findFamilyIdByTime(startTime, endTime);
    }

    @Override
    public List<Long> familyListInAnchor(String startTime, String endTime) {
        return familySettlementMapper.familyListInAnchor(startTime, endTime);
    }

    @Override
    public List<AnchorReceived> findAnchorReceivedByTime(Long familyId, String startTime, String endTime) {
        return familySettlementMapper.findAnchorReceivedByTime(familyId, startTime, endTime);
    }

    @Override
    public List<MoneySettlementLetter> findTimeFromLetter(Long familyId, Long isMonth, String startTime, String endTime) {
        return familySettlementMapper.findTimeFromLetter(familyId, isMonth, startTime, endTime);
    }

    @Override
    public List<String> findLetterPathByTime(Long familyId, String startTime, String endTime) {
        return familySettlementMapper.findLetterPathByTime(familyId, startTime, endTime);
    }

    @Override
    public int anchorReceiveMinus(BigDecimal amount, Long anchorId) {
        return familySettlementMapper.anchorReceiveMinus(amount, anchorId);
    }

    @Override
    @Transactional
    public int cycle() {
        Map<String, String> map = getLastPeriod();
        String startTime = map.get("startTime");
        String endTime = map.get("endTime");
        List<Long> list = familySettlementMapper.familyListInAnchor(startTime, endTime);
        log.info(list.toString());
        for (Long familyid : list) {
            log.info(familyid.toString());
            List<AnchorReceived> anchorReceivedList = familySettlementMapper.findAnchorReceivedByTime(familyid, startTime, endTime);
            for (AnchorReceived anchorReceived : anchorReceivedList) {
                if (familySettlementMapper.anchorReceiveMinus(anchorReceived.getTotal(), anchorReceived.getAnchorId()) == 0) {
                    throw new RuntimeException("扣除" + anchorReceived.getAnchorId() + "胡萝卜" + anchorReceived.getTotal() + "失败");
                }
            }
            BigDecimal total = familySettlementMapper.findFamilyTotalByTime(familyid, startTime, endTime).multiply(BigDecimal.valueOf(0.1)).setScale(2, RoundingMode.HALF_UP);
            BigDecimal A = total.multiply(BigDecimal.valueOf(0.9)).setScale(2, RoundingMode.HALF_UP);
            BroadcastGuild broadcastGuild = iBroadcastGuildService.findById(familyid);
            String familyName = broadcastGuild.getGuildName();
            String companyName = broadcastGuild.getCompanyName();
            String path = generatePdfReport(startTime, endTime, familyid.toString(), familyName, companyName, A.toString());
            //生成结算函
            if (familySettlementMapper.createLetter(familyid, familyName, companyName, startTime, endTime, A, path, 0L, 1L, 0L) == 0) {
                throw new RuntimeException("公会" + familyid + " " + familyName + " " + companyName + "收益" + A + "结算函生成失败");
            }
        }
        return 1;
    }

    @Override
    @Transactional
    public int month() {
        Map<String, String> map = getLastMonth();
        String startTime = map.get("startTime");
        String endTime = map.get("endTime");
        List<MoneySettlementLetter> list = familySettlementMapper.findLetterByMonth(startTime, endTime);
        Map<Long, List<MoneySettlementLetter>> groupedByFamilyId = list.stream()
                .collect(Collectors.groupingBy(MoneySettlementLetter::getFamilyId));
        familySettlementMapper.findFamilyIdByTime(startTime, endTime)
                .stream()
                .forEach(familyId -> {
                    BigDecimal total = groupedByFamilyId.get(familyId).stream()
                            .map(moneySettlementLetter -> {
                                BigDecimal total1 = familySettlementMapper.findFamilyTotalByTime(familyId, moneySettlementLetter.getPeriodStartDate(), moneySettlementLetter.getPeriodEndDate()).multiply(BigDecimal.valueOf(0.1));
                                BigDecimal A = total1.multiply(BigDecimal.valueOf(0.9)).setScale(2, RoundingMode.HALF_UP);
                                return total1.subtract(A);
                            })
                            .reduce(BigDecimal.ZERO, BigDecimal::add).setScale(2, RoundingMode.HALF_UP);
                    BroadcastGuild broadcastGuild = iBroadcastGuildService.findById(familyId);
                    String familyName = broadcastGuild.getGuildName();
                    String companyName = broadcastGuild.getCompanyName();
                    String path = generatePdfReport(startTime, endTime, familyId.toString(), familyName, companyName, total.toString());
                    //生成结算函
                    if (familySettlementMapper.createLetter(familyId, broadcastGuild.getGuildName(), broadcastGuild.getCompanyName(), startTime, endTime, total, path, 0L, 1L, 1L) == 0) {
                        throw new RuntimeException("公会" + familyId + " " + familyName + " " + companyName + "收益" + total + "结算函生成失败");
                    }
                });
        return 1;
    }

    private String generatePdfReport(String startTime, String endTime, String familyId, String familyName, String companyName, String total) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Document document = new Document();

        try {
            PdfWriter.getInstance(document, byteArrayOutputStream);
            document.open();
            BaseFont bf = BaseFont.createFont("fonts/SimHei.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
            Font font = new Font(bf, 10);
            Font fontTitle = new Font(bf, 12);

            SimpleDateFormat parser = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy年MM月dd日");

            Date startDate = parser.parse(startTime);
            Date endDate = parser.parse(endTime);

            String formattedStartDate = formatter.format(startDate);
            String formattedEndDate = formatter.format(endDate);

            String date = formattedStartDate.substring(0, 8) +
                    formattedStartDate.substring(8) + "-" +
                    formattedEndDate.substring(8);

            Paragraph title = new Paragraph("公司家族" + date + "业绩结算确认函\n ", fontTitle);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            PdfPTable table = new PdfPTable(7);

            for (int i = 0; i < 7; i++) {
                if (i == 0) {
                    table.addCell(new PdfPCell(new Paragraph("序号", font)));
                } else if (i == 1) {
                    table.addCell(new PdfPCell(new Paragraph("公会类型", font)));
                } else if (i == 2) {
                    table.addCell(new PdfPCell(new Paragraph("公会id", font)));
                } else if (i == 3) {
                    table.addCell(new PdfPCell(new Paragraph("公会名", font)));
                } else if (i == 4) {
                    table.addCell(new PdfPCell(new Paragraph("公司名称", font)));
                } else if (i == 5) {
                    table.addCell(new PdfPCell(new Paragraph("价税合计总金额（人民币元）", font)));
                } else if (i == 6) {
                    table.addCell(new PdfPCell(new Paragraph("备注", font)));
                }
            }

            for (int col = 0; col < 7; col++) {
                if (col == 0) {
                    table.addCell(new PdfPCell(new Paragraph("1", font)));
                } else if (col == 1) {
                    table.addCell(new PdfPCell(new Paragraph("公司公会", font)));
                } else if (col == 2) {
                    table.addCell(new PdfPCell(new Paragraph(familyId, font)));
                } else if (col == 3) {
                    table.addCell(new PdfPCell(new Paragraph(familyName, font)));
                } else if (col == 4) {
                    table.addCell(new PdfPCell(new Paragraph(companyName, font)));
                } else if (col == 5) {
                    table.addCell(new PdfPCell(new Paragraph(total, font)));
                } else if (col == 6) {
                    table.addCell(new PdfPCell(new Paragraph("", font)));
                }
            }


            PdfPCell cellRow3Col1to3 = new PdfPCell(new Paragraph("价税合计总金额(本期结算金额): ", font));
            cellRow3Col1to3.setColspan(3);
            table.addCell(cellRow3Col1to3);

            PdfPCell cellRow3Col4to7 = new PdfPCell(new Paragraph("大写金额:人民币肆万玖仟陆佰贰拾肆元整", font));
            cellRow3Col4to7.setColspan(4);
            table.addCell(cellRow3Col4to7);

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy年MM月dd日");
            Date currentDate = new Date();
            String formattedDate = dateFormat.format(currentDate);

            PdfPCell cellRow4 = new PdfPCell(new Paragraph("说明:\n" +
                    "一般纳税人：价税合计总金额=公会总结算金额\n" +
                    "小规模纳税人：价税合计总金额=公会总结算金额*（1-1%）\n" +
                    "公会结算总金额可在主播明细表查询\n" +
                    "本期业绩确认函数据确认无误后，本期及前期业绩全部结算完毕！", font));
            cellRow4.setColspan(7);
            table.addCell(cellRow4);

            PdfPCell cellRow5Col1to4 = new PdfPCell(new Paragraph("甲方开票信息：\n" +
                    "公司名称（盖章）：四川星火互娱网络信息科技有限公司\n" +
                    "纳税人识别号：91510703MAD0FG3F8D\n" +
                    "地址：四川绵阳市涪城花园路9号绵阳涪城万达广场6栋二单元14楼星火互娱\n" +
                    "开户行及账号：中国银行股份有限公司绵阳永兴支行 126682473424\n" +
                    "联系人：尹堋\n" +
                    "联系方式：18030969963\n" +
                    "日期：" + formattedDate, font));
            cellRow5Col1to4.setColspan(4);
            table.addCell(cellRow5Col1to4);

            PdfPCell cellRow5Col5to7 = new PdfPCell(new Paragraph("乙方确认：\n" +
                    "联系人：\n" +
                    "联系方式：\n" +
                    "日期：" + formattedDate, font));
            cellRow5Col5to7.setColspan(3);
            table.addCell(cellRow5Col5to7);

            document.add(table);

            document.close();
            InputStream inputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());

            MultipartFile multipartFile = new MockMultipartFile(
                    "file",
                    "filename.pdf",
                    "application/pdf",
                    inputStream
            );


            String filePath = FeiTuConfig.getUploadPath();
            String fileName = FileUploadUtils.upload(filePath, multipartFile);

            return fileName;
        } catch (DocumentException | IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }

//    @Value("${fastdfs.prefixUrl}")
//    private String fastdfsUrl;
//
//    public Map<String,String> upload(MultipartFile file) throws Exception{
//
//        //获取文件的名字
//        String originalFilename = file.getOriginalFilename();
//        // 文件后缀
//        String extension = FilenameUtils.getExtension(originalFilename);
//        System.out.println(extension);
//        //上传 upload(文件名，后缀名)
//        String path = FastdfsUtil.upload(file.getBytes(), extension);
//        Map<String,String> map=new HashMap<>();
//        map.put("fileName",path);
//        map.put("serverUrl",fastdfsUrl);
//        return map;
//    }
//
//    public void delete(String path) {
//        path =path.substring(fastdfsUrl.length());
//        FastdfsUtil.delete(path);
//    }

}
