package com.renking.xmall.Config;

import lombok.Data;
import org.redisson.api.RedissonClient;
import org.springframework.context.annotation.Bean;

@Data
public class RedisConfig {

    // 用户验证码 key
    public static final String USER_CODE_KEY = "user:code";
    // 用户token key
    public static final String USER_TOKEN_KEY = "user:token";
    //用户token过期时间
    public static final long USER_TOKEN_EXPIRE_TIME = 60 * 60 * 8L;
    //用户验证码过期时间
    public static final long USER_CODE_EXPIRE_TIME = 300L;
    //用户信息 key
    public static final String USER_INFO_KEY = "user:info";
    //用户信息过期时间
    public static final long USER_INFO_EXPIRE_TIME = 60 * 60 * 8L;
    //商品列表 key
    public static final String PRODUCT_List_KEY = "product:list";
    //商品列表过期时间
    public static final long PRODUCT_INFO_EXPIRE_TIME = 60 * 60 * 2L;
    //商品信息 key
    public static final String PRODUCT_INFO_KEY = "product:info";
    //空值过期时间
    public static final long NULL_EXPIRE_TIME = 60*5L;
    //订单信息 key
    public static final String ORDER_INFO_KEY = "order:info";
    //购物车信息 key
    public static final String CART_INFO_KEY = "cart:info";
    //购物车过期时间
    public static final long CART_INFO_EXPIRE_TIME = 60 * 60 * 2L;
    //收货地址信息 key
    public static final String ADDRESS_INFO_KEY = "address:info";
    //收货地址过期时间
    public static final long ADDRESS_INFO_EXPIRE_TIME = 60 * 60 * 2L;
    //订单信息过期时间
    public static final long ORDER_INFO_EXPIRE_TIME = 60 * 60 * 2L;
    //订单列表 key
    public static final String ORDER_LIST_KEY = "order:list";
    //订单列表过期时间
    public static final long ORDER_LIST_EXPIRE_TIME = 60 * 60 * 8L;
    //商品锁 key
    public static final String PRODUCT_LOCK_KEY = "product:lock";
}
