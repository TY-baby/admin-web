package com.feitu.money.config;

/**
 * 应用2.0签约2023112745323923
 */
public class AliPayCrtConfig {
    public static String app_id="2021004127624508";
    public static String alipay_user_id="2088741398137869";
    //私钥
    public static String private_key="MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQC+ua11iwRoOZamSeDv9xRpzJzNJzc6dCi99lST3AZ43KMIes3sJZB114gc14pnFA6+VQmL0PbBDf0aDHWSoJhVx+FdbjAF/qyMm8GemjkS+K54PbiXjIbZiUhjBO+wBKpHQYgr2DYeLOYbND1gr6h/1Y6tBG735yVB7aNnhWbiCEj4ATWetvD2n9oHAiRuRBcz71cop7lzavhTaUg0Ro7SdPGm5XZgJw+da6WJsdNBjBmPLiwe1cjuWsokRacmWF7i7KUJfn48nLF5S7vhlC9wcwMIxwH9K+MN7xXmrooVM7cLt/TH9+zFQT8eFSoqkHiipYDfuIWfnQMjKmKPfmg1AgMBAAECggEAdcmCIKecLynxqfzSWCCFkNl2tRRU/Vqjlr28ehxWOuo4HZKJ/h8s2jojq3xJ02MFv/IQlTKWUZ/sAdxT+BwKOF/bBLJ6IhmoQqYmq2affOHsDgJAMAfveAVamRyBUnlvF9aW3E0JDxW3fnGCvmV9cIVZOe0VAzDTR6YVVmeCpHBcEaAt6XKbfOYUgCiqvddVtyi8IkIQJRoe9PewcIz0KcbB+02uPVBQdT5D75DnIThegjfPijKV9mEXx2S8fenZ8LEkRiW9ksqNMcf24GfSofSRX9X5ja02SAy2ykUq0LYPjBJ8qzKdQDY60j4SY8mJqcYTgXQDE/b1GLI8Wp+6AQKBgQDp3nt+z4fkOX2Ha4Kdv7/1OT5SaStKE1iQMbt8X/oAK+kWmVZJj7V/uTvK4wtozLtH/fZTsX9/kGM33K1EBpLDf1+9yU206ZOJtYUqZxpewBhbGSO0AQUxFCvCVvdwD7vxWuLL/X5fl22rH3bfqdjsNnQl60YkYkXY3B1+ac3t9QKBgQDQxge1nCMqV9j0t4X8DwkwcqZFO14CT7nufnaYTc6bvSIw4ivs39XUA9H7oX8E4BD+iN33z9rvOqDxSp2JWT027lclnsZ20StJDsVPzzbjvcfrS5h3pNkWTueNDML/nxKLZfTeUmEb0PckxZ+95dre/oFlonB0I5Ws2qFvRH3pQQKBgH4g+DeXE3H5s4Kib+pF7PADNGJbx/YGYwA5YiUc2gbXp7kBb7DyqW895kpwksmtiN+1zvCqTNnudCQ/hs6mQObgvjDr7VXBl0lwtWX9/xHUxg3zi/bbigJDH6qLHp24TqNHYgOkLlC9qW7d5E2SG6ShZZjBv62FtqfTZrCzvVU1AoGAbLEtAlgv1rO1uHJzxy7s0dRezFyELR/k5U3h4Jlhn6NwUZLu23wNjzwN7ru9rYQaVOpc5c/JZBNaB0WZjxBu1lJv/J4VJXbw2jBeeZagNSFxHAdXcbLZcsvRsZWbUAo5VWnXeofZFupMQVDCQdORh9do9skDUvPT0RJiSdOW2gECgYEA4x/AhYTZW4jbnC1lYbEGsnSFM/CnM0Zzfs3sg5sERGKDlbHxpsR6un+Z+nSM/7He2MYdXJfBY4BRrByWx8OQQD9dm5EfpnZ6DN5nPiTuEdUbmn9Xu48S2wrovgaCFOZ4An3AaJ+bUNrMbQLZ9ZDR1pSUegj4cT/NwknRHxjsOjk=";
    public static String charset = "utf-8";
    public static String sign_type = "RSA2";
    public static String gatewayUrl = "https://openapi.alipay.com/gateway.do";
    public static String notify_url ="http://47.109.140.231:8080/api/AliPayApp/notify_url";


    public static String app_cert_path="crts/appCertPublicKey_2021004127624508.crt";
    public static String alipay_cert_path="crts/alipayCertPublicKey_RSA2.crt";
    public static String alipay_root_cert_path="crts/alipayRootCert.crt";
}
