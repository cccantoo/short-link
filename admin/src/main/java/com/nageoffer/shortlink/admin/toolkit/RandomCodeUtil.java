package com.nageoffer.shortlink.admin.toolkit;

import java.security.SecureRandom;

/**
 * 分组ID随机生成器
 */
public final class RandomCodeUtil {

    /** 默认长度 */
    private static final int DEFAULT_LENGTH = 6;

    /** 字符池：数字 + 大小写字母 */
    private static final String CHAR_POOL =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /** 安全随机数 */
    private static final SecureRandom RANDOM = new SecureRandom();

    /**
     * 生成 6 位随机码（数字 + 字母）
     */
    public static String generateCode() {
        return generateCode(DEFAULT_LENGTH);
    }

    /**
     * 生成随机分组ID
     *
     * @param length 随机码长度
     * @return 分组ID
     */
    public static String generateCode(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("length must be positive");
        }

        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(CHAR_POOL.length());
            sb.append(CHAR_POOL.charAt(index));
        }
        return sb.toString();
    }

}
