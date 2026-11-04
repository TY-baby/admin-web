package com.feitu.common.utils;

import com.aliyun.oss.OSSClient;
import com.aliyun.oss.OSSException;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.PutObjectResult;
import com.fasterxml.jackson.annotation.JsonValue;
import org.apache.commons.io.FilenameUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 更改为oss
 * 类名不做更改
 */
@Component
public class FastdfsUtil {
    private static OSSClient instance;

    private FastdfsUtil() {
    }
    //OSS 的地址
    private final static String OSS_END_POINT = "https://oss-cn-chengdu.aliyuncs.com";
    //OSS 的key值
    private final static String OSS_ACCESS_KEY_ID = System.getenv("FEITU_ALI_OSS_AK");
    //OSS 的secret值
    private final static String OSS_ACCESS_KEY_SECRET = System.getenv("FEITU_ALI_OSS_SK");
    //OSS 的bucket名字
    private final static String OSS_BUCKET_NAME = "mfeitu";
    //设置URL过期时间为10年
    private static Date OSS_URL_EXPIRATION = DateUtils.addDays(new Date(), 365 * 10);

    /**
     * 单例
     *
     * @return OSS工具类实例
     */
    private static OSSClient getOSSClient() {
        if (instance == null) {
            synchronized (FastdfsUtil.class) {
                if (instance == null) {
                    instance = new OSSClient(OSS_END_POINT, OSS_ACCESS_KEY_ID, OSS_ACCESS_KEY_SECRET);
                }
            }
        }
        return instance;
    }


    //文件路径的枚举
    public enum FileDirType {
        FEITU_IMAGES("Images/"),
        FEITU_GIFTIMAGES("giftImages/"),
        FEITU_STATICRESOURCES("staticResources/"),
        FEITU_WGT("wgt/");

        private String dir;

        FileDirType(String dir) {
            this.dir = dir;
        }

        @JsonValue
        public String getDir() {
            return dir;
        }
    }


    /**
     * 当Bucket不存在时创建Bucket
     *
     * @throws OSSException 异常
     *                      Bucket命名规则：  1.只能包含小写字母、数字和短横线，
     *                      2.必须以小写字母和数字开头和结尾
     *                      3.长度在3-63之间
     */
    private static void createBucket() {
        try {
            if (!FastdfsUtil.getOSSClient().doesBucketExist(OSS_BUCKET_NAME)) {//判断是否存在该Bucket，不存在时再重新创建
                FastdfsUtil.getOSSClient().createBucket(OSS_BUCKET_NAME);
            }
        } catch (Exception e) {
            LogUtils.getBlock("创建Bucket失败,请核对Bucket名称(规则：只能包含小写字母、数字和短横线，必须以小写字母和数字开头和结尾，长度在3-63之间)");
            throw new OSSCreateBucketRuntimeException("创建Bucket失败,请核对Bucket名称(规则：只能包含小写字母、数字和短横线，必须以小写字母和数字开头和结尾，长度在3-63之间)");
        }
    }

    /**
     * 上传到OSS服务器  如果同名文件会覆盖服务器上的
     *
     * @param file    文件
     * @param fileDir 上传到OSS上文件的路径
     * @return 文件的访问地址
     */
    public static Map<String,String> uploadFile(MultipartFile file, FileDirType fileDir) {
        String fileName = String.format(
                "%s.%s",
                UUID.randomUUID().toString(),
                FilenameUtils.getExtension(file.getOriginalFilename()));
        try (InputStream inputStream = file.getInputStream()) {
            //创建上传Object的Metadata
            ObjectMetadata objectMetadata = new ObjectMetadata();
            objectMetadata.setContentLength(inputStream.available());
            objectMetadata.setCacheControl("no-cache");
            objectMetadata.setHeader("Pragma", "no-cache");
            objectMetadata.setContentType(getContentType(FilenameUtils.getExtension("." + file.getOriginalFilename())));
            objectMetadata.setContentDisposition("inline;filename=" + fileName);
            //上传文件
            PutObjectResult putResult = FastdfsUtil.getOSSClient().putObject(OSS_BUCKET_NAME, fileDir.getDir() + fileName, inputStream, objectMetadata);
            String url = getImgUrl("Images/" + fileName, FileDirType.FEITU_IMAGES);
            Map<String, String> map = new HashMap<>();
            map.put("fileName",fileName);
            map.put("url",url);
            return map;
        } catch (Exception e) {
            LogUtils.getBlock("上传文件失败");
            throw new OSSCreateBucketRuntimeException("上传文件失败");
        }
    }


    public static Map<String,String> uploadWgt(MultipartFile file, FileDirType fileDir) {
        String fileName =file.getOriginalFilename();
        try (InputStream inputStream = file.getInputStream()) {
            //创建上传Object的Metadata
            ObjectMetadata objectMetadata = new ObjectMetadata();
            objectMetadata.setContentLength(inputStream.available());
            objectMetadata.setCacheControl("no-cache");
            objectMetadata.setHeader("Pragma", "no-cache");
            objectMetadata.setContentType(getContentType(FilenameUtils.getExtension("." + file.getOriginalFilename())));
            objectMetadata.setContentDisposition("inline;filename=" + fileName);
            //上传文件
            PutObjectResult putResult = FastdfsUtil.getOSSClient().putObject(OSS_BUCKET_NAME, fileDir.getDir() + fileName, inputStream, objectMetadata);
            String url = getImgUrl("wgt/" + fileName, FileDirType.FEITU_WGT);
            Map<String, String> map = new HashMap<>();
            map.put("fileName",fileName);
            map.put("url",url);
            return map;
        } catch (Exception e) {
            LogUtils.getBlock("上传文件失败");
            throw new OSSCreateBucketRuntimeException("上传文件失败");
        }
    }


    /**
     * 获得文件路径
     *
     * @param fileUrl 文件的URL
     * @param fileDir 文件在OSS上的路径
     * @return 文件的路径
     */
    private static String getImgUrl(String fileUrl, FileDirType fileDir) {
        if (StringUtils.isEmpty(fileUrl)) {
            System.out.println("文件地址为空");
            throw new RuntimeException("文件地址为空");
        }
        String[] split = fileUrl.split("/");

        //获取oss图片URL失败
        URL url = FastdfsUtil.getOSSClient().generatePresignedUrl(OSS_BUCKET_NAME, fileDir.getDir() + split[split.length - 1], OSS_URL_EXPIRATION);
        if (url == null) {
            LogUtils.getBlock("获取oss文件URL失败");
            throw new OSSCreateBucketRuntimeException("获取oss文件URL失败");
        }
        return url.getProtocol()+"://"+url.getHost()+url.getPath();
    }


    /**
     * 判断OSS服务文件上传时文件的contentType
     *
     * @param FilenameExtension 文件后缀
     * @return 后缀
     */
    private static String getContentType(String FilenameExtension) {
        if (FilenameExtension.equalsIgnoreCase("bmp")) {
            return "image/bmp";
        }
        if (FilenameExtension.equalsIgnoreCase("gif")) {
            return "image/gif";
        }
        if (FilenameExtension.equalsIgnoreCase("jpeg") ||
                FilenameExtension.equalsIgnoreCase("jpg") ||
                FilenameExtension.equalsIgnoreCase("png")) {
            return "image/jpeg";
        }
        if (FilenameExtension.equalsIgnoreCase("html")) {
            return "text/html";
        }
        if (FilenameExtension.equalsIgnoreCase("txt")) {
            return "text/plain";
        }
        if (FilenameExtension.equalsIgnoreCase("vsd")) {
            return "application/vnd.visio";
        }
        if (FilenameExtension.equalsIgnoreCase("pptx") ||
                FilenameExtension.equalsIgnoreCase("ppt")) {
            return "application/vnd.ms-powerpoint";
        }
        if (FilenameExtension.equalsIgnoreCase("docx") ||
                FilenameExtension.equalsIgnoreCase("doc")) {
            return "application/msword";
        }
        if (FilenameExtension.equalsIgnoreCase("xml")) {
            return "text/xml";
        }
        if(FilenameExtension.equalsIgnoreCase("pdf")){
            return "application/pdf";
        }
        return "image/jpeg";
    }


//    static Properties properties = new Properties();
//    static InputStream resourceAsStream = FastdfsUtil.class.getClassLoader().getResourceAsStream("fdfs_client.properties");
//
//    /**
//     * 上传文件
//     *
//     * @param file    ：byte数组格式的文件内容
//     * @param extName ：文件扩展名
//     * @return
//     */
//    public static String upload(byte[] file, String extName) {
//
//        try {
//            //初始化配置
//            properties.load(resourceAsStream);
//            ClientGlobal.initByProperties(properties);
//            //创建Tracker客户端
//            TrackerClient tracker = new TrackerClient();
//            TrackerServer trackerServer = tracker.getConnection();
//            StorageServer storageServer = null;
//            //创建Storage 客户端
//            StorageClient storageClient = new StorageClient(trackerServer, storageServer);
//            //设置而外的参数
//            /**
//             NameValuePair nvp [] = new NameValuePair[]{
//             new NameValuePair("width", "100"),
//             new NameValuePair("height", "100")
//             }; **/
//
//            //执行上传
//            String fileIds[] = storageClient.upload_file(file, extName, null);
//
//            String path = "/" + fileIds[0] + "/" + fileIds[1];
//            System.out.println("文件上传成功，path=" + path);
//            return path;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//
//    /**
//     * 上传文件
//     *
//     * @param extName
//     * @return
//     */
//    public static String upload(String path, String extName) {
//
//        try {
//            properties.load(resourceAsStream);
//            ClientGlobal.initByProperties(properties);
//            TrackerClient tracker = new TrackerClient();
//            TrackerServer trackerServer = tracker.getConnection();
//            StorageServer storageServer = null;
//            StorageClient storageClient = new StorageClient(trackerServer, storageServer);
//            String fileIds[] = storageClient.upload_file(path, extName, null);
//
//            System.out.println(fileIds.length);
//            return "/" + fileIds[0] + "/" + fileIds[1];
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//
//    /**
//     * 下载文件
//     *
//     * @param groupName
//     * @param fileName
//     * @return
//     */
//    public static byte[] download(String groupName, String fileName) {
//        try {
//
//            properties.load(resourceAsStream);
//            ClientGlobal.initByProperties(properties);
//            TrackerClient tracker = new TrackerClient();
//            TrackerServer trackerServer = tracker.getConnection();
//            StorageServer storageServer = null;
//
//            StorageClient storageClient = new StorageClient(trackerServer, storageServer);
//            return storageClient.download_file(groupName, fileName);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//
//
//    /**
//     * 删除文件
//     *
//     * @param path
//     */
//    public static boolean delete(String path) {
//        try {
//            properties.load(resourceAsStream);
//            ClientGlobal.initByProperties(properties);
//            TrackerClient tracker = new TrackerClient();
//            TrackerServer trackerServer = tracker.getConnection();
//            StorageServer storageServer = null;
//
//            StorageClient storageClient = new StorageClient(trackerServer,
//                    storageServer);
//            // /group1/M00/00/0F/rBEAA2PXYVKAMMIJAAEBKYFk7Jc89.jpeg
//            path = path.substring(1);   // group1/M00/00/0F/rBEAA2PXYVKAMMIJAAEBKYFk7Jc89.jpeg
//            int length = path.indexOf("/");
//            String groupName = path.substring(0, length);    // group1
//            String fileName = path.substring(length + 1);
//            int i = storageClient.delete_file(groupName, fileName);
//            System.out.println(i == 0 ? "删除成功" : "删除失败:" + i);
//            return i == 0;
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw new RuntimeException("删除异常," + e.getMessage());
//        }
//    }
}

class OSSCreateBucketRuntimeException extends RuntimeException{
    Integer code;
    public Integer getCode() {
        return code;
    }
    public void setCode(Integer code) {
        this.code = code;
    }
    public OSSCreateBucketRuntimeException(String message) {
        super(message);
    }
}
