package com.feitu.common.constant;

import com.feitu.common.utils.lock.KeyLock;

/**
 * 定义常量的
 */
public class BaseConstans {

    public static final int CONSTANT_ZERO = 0;
    public static final int DAILY_STATUS = 1; // 进
    public static final int CONSTANT_ONE = 1;
    public static final long ONE_DAY = 86400000l;
    public static final long THREE_DAY =60000l;
    public static final long THIRTY_THREE_DAY =2851200000l;
    public static final long ATTIRE_THIRTY_THREE_DAY =259200000l;
    public static final int GIFT_THIRTY_THOUSAND =1000;
    public static final String ON_LINE  ="ON_LINE:";


    public class BaseGift{
        public static final String GIFT_REDIS_CONTRIBUTION = "GIFT_CONTRIBUTION";
        public static final String GIFT_REDIS_CHARM="GIFT_CHARM";
        public static final String GIFT_REDIS_BILLBOARD = "GIFT_BILLBOARD:";
        public static final String FEITU_GIFT = "FEITUGIFT";

        public static final int REDIS_GIFT_NUM = 0; //礼物数量


        public static final long GIFT_ROOM_TYPE = 0L; //房间类型 个播

        public static final long GIFT_USER_STATE = 0L; // 用户的状态 麦下


        public static final long GIFT_PROPORTION_INDIVIDUAL=1L; //个播-用户
        public static final long GIFT_PROPORTION_GUILD_ANCHOR=2L; // 公会主播
        public static final long GIFT_PROPORTION_OFFICE=3L; // 厅主
        public static final long GIFT_PROPORTION_GUILD=4L; //公会
        public static final long GIFT_PROPORTION_PLATFORM_ONE=5L; //公会主播-平台
        public static final long GIFT_PROPORTION_PLATFORM_TWO=6L; //个播-用户-平台



    }

    public class ShopAuditLogState{
        public static final int SHOP_AUDIT_LOG_STATE_PASS = 1 ; //"通过";
        public static final int SHOP_AUDIT_LOG_STATE_REJECT = 0 ; //"驳回";
    }

    public class ShopState{
        public static final int SHOP_STATE_OFFSALE=1;
        public static final int SHOP_STATE_ONSALE=0;
    }



    public class BaseMapKey{
        public static final String TRENDS_TRENDS_LIST = "trends_trends_list";
    }
    public class BaseAttire{
        public static final String ATTIRE_ATTIRE_TYPE="attire_attire_type";
        public static final int ATTIRE_ATTIRE_IS_DELETE=0;
        public static final int ATTIRE_ATTIRE_NOT_DELETE=1;
    }
    public class BaseNoble{
        public static final String NOBLE_NOBLE_TYPE="noble_noble_type";
        public static final int NOBLE_NOBLE_NOT_DELETE=0;
        public static final int NOBLE_NOBLE_IS_DELETE=1;
        public static final int NOBLE_NOBLE_TWO=3;
        public static final String NOBLE_LIFESPAN="30";
        public static final String TS="ts";
        public static final String ZJ="zj";
        public static final String QP="qp";
        public static final String YL="yl";
    }


    public class BaseTrends{
        public static final int TRENDS_PAGEVIEWS_ADD = 1;
        public static final int TRENDS_COMMENT_COUNT_ADD = 1;
        public static final int TRENDS_COMMENT_COUNT_SUBTRACT = 0;
        public static final int TRENDS_TRENDS_STATUS_NO = 0; // 审核中
        public static final int TRENDS_TRENDS_STATUS_PASS = 1; // 审核通过
        public static final int TRENDS_TRENDS_STATUS_FAIL = 2; // 审核失败

        public static final long TRENDS_TRENDS_TYPE_IMG = 1; //类型为图片
        public static final long TRENDS_TRENDS_TYPE_VIO =2;//类型为视频
        public static final long TRENDS_TRENDS_TYPE_AUD =3;//类型为音频

        public static final int TRENDS_TRENDS_MEDIA_LIST =0;// 没有媒体文件

        public static final int TRENDS_TRENDS = 1; //动态
        public static final int TRENDS_COMMENT = 2; // 评论
        public static final int TRENDS_REPLY =3 ; // 回复

        public static final int TRENDS_LIKE=1; //点赞

        public static final int TRENDS_NO_LIKE=0;

        public static final int TRENDS_NO_DELETE = 1;
        public static final int TRENDS_IS_DELETE = 0;
        public static final long TRENDS_LIKE_COUNT = 0;


    }

    public class BaseInit{
        public static final String INIT_MESS_0="初始化es删除索引'%s'失败";
        public static final String INIT_MESS_1="初始化es创建索引'%s'失败";
    }


}
