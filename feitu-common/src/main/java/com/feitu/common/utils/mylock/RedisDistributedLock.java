package com.feitu.common.utils.mylock;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;

import java.util.Collections;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/**
 * \* @author: Predator
 * \* Date: 2023/12/6 16:43
 * \* Description:
 * \ redis初始化分布式锁对象
 */
public class RedisDistributedLock implements Lock {

    private String lockName;  //KEYS[1]
    private String uuidValue; //ARGV[1]
    private Long expireTime;  //ARGV[2]

    private StringRedisTemplate redisTemplate;


    /***
     *	\* @param redisTemplate redis连接
     *	\* @param lockName 锁名字
     *  \* @Date 2023/12/7 16:12
     *  \* @Author Predator
     *  \* @Description
     *  \*  初始化分布式锁对象
     **/
    public RedisDistributedLock(StringRedisTemplate redisTemplate, String lockName) {
        this.redisTemplate = redisTemplate;
        this.lockName = lockName;
        this.uuidValue = UUID.randomUUID() + ":" + Thread.currentThread().getId(); //随机key
        this.expireTime = 50L;
    }


    @Override
    public void lock() {
        tryLock();
    }

    @Override
    public boolean tryLock() {
        try {
            tryLock(-1L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    //加锁脚本
    @Override
    public boolean tryLock(long time, TimeUnit unit) throws InterruptedException {
        if (time == -1L) {
            String LockLuaString = "if redis.call('exists',KEYS[1]) == 0 " + //判断锁对象是否存
                    "or " + //或者
                    "redis.call('hexists',KEYS[1],ARGV[1]) == 1 " +  //判断hash锁对象是否存
                    "then " + //存在运行
                    "redis.call('hincrby',KEYS[1],ARGV[1],1) " + //执行hincrby创建重入锁
                    "redis.call('expire',KEYS[1],ARGV[2]) " + // 设置过期时间
                    "return 1 " +
                    "else " + //否则运行
                    "return 0 end";

            //while循环抢锁，执行程序
            while (Boolean.FALSE.equals(redisTemplate.execute(new DefaultRedisScript<>(LockLuaString, Boolean.class),
                    Collections.singletonList(lockName), uuidValue, String.valueOf(expireTime)))) {
                try {
                    TimeUnit.MILLISECONDS.sleep(60);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            return true;
        }
        return false;
    }

    //解锁脚本
    @Override
    public void unlock() {
        String UnLockLuaString ="if redis.call('hexists',KEYS[1],ARGV[1]) == 0 " + //判断hash锁对象是否不存在
                "then " + // 不存在运行
                "return nil "+
                "elseif redis.call('hincrby',KEYS[1],ARGV[1],-1) == 0 then " + //锁对象持有数-1后 判断持有数是否为0
                "return redis.call('del',KEYS[1]) " + //为0删除锁对象
                "else " + //兜底运行
                "return 0 end";

        //运行lua脚本放开锁对象
        //nil = false   1 = true  0  = false
        Boolean execute = redisTemplate.execute(new DefaultRedisScript<>(UnLockLuaString, Boolean.class),
                Collections.singletonList(lockName), uuidValue);

        if (execute == null ) {
            throw new RuntimeException("==============解锁失败===============");
        }
    }

    /*******************下面两个方法目前不涉及****************************************/

    @Override
    public void lockInterruptibly() throws InterruptedException {

    }

    @Override
    public Condition newCondition() {
        return null;
    }
}
