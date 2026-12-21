package com.flower.utils;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

/**
 * lớp tiện ích uuid
 *
 * @author dungcony
 */
public class IdUtils {
    /**
     * Lấy UUID ngẫu nhiên
     *
     * @return UUID ngẫu nhiên
     */
    public static String randomUUID() {
        return UUID.randomUUID().toString();
    }

    /**
     * dạng đơn giản không có dấu “-”
     *
     * @return
     */
    public static String randomSimpleUUID() {
        return simple(UUID.randomUUID());
    }

    /**
     * UUID rút gọn, đã bỏ dấu gạch ngang
     *
     * @return UUID rút gọn, đã bỏ dấu gạch ngang
     */
    public static String simple(UUID uuid) {
        long msb = uuid.getMostSignificantBits();
        long lsb = uuid.getLeastSignificantBits();
        return digits(msb >> 32, 8)
                + digits(msb >> 16, 4)
                + digits(msb, 4)
                + digits(lsb >> 48, 4)
                + digits(lsb, 12);
    }

    private static String digits(long val, int digits) {
        long hi = 1L << (digits * 4);
        return Long.toHexString(hi | (val & (hi - 1))).substring(1);
    }

    /**
     * UUID v4 nhanh, không dùng SecureRandom. Không dùng cho token bảo mật.
     */
    public static UUID fastUUID() {
        ThreadLocalRandom r = ThreadLocalRandom.current();
        return new UUID(
                (r.nextLong() & 0xFFFFFFFFFFFF0FFFL) | 0x4000L,
                (r.nextLong() & 0x3FFFFFFFFFFFFFFFL) | 0x8000000000000000L);
    }

    /**
     * UUID rút gọn, đã bỏ dấu gạch ngang, sử dụng ThreadLocalRandom hiệu năng tốt hơn để tạo UUID
     *
     * @return UUID rút gọn, đã bỏ dấu gạch ngang
     */
    public static String fastSimpleUUID() {
        return simple(fastUUID());
    }
}
