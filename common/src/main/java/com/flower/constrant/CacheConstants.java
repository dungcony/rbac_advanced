package com.flower.constrant;

/**
 * Hằng số key bộ nhớ đệm
 *
 * @author ruoyi
 */
public class CacheConstants {
    /**
     * Redis key người dùng đăng nhập
     */
    public static final String LOGIN_TOKEN_KEY = "login_tokens:";

    /**
     * Redis key mã xác thực
     */
    public static final String CAPTCHA_CODE_KEY = "captcha_codes:";

    /**
     * Cache key quản lý tham số
     */
    public static final String SYS_CONFIG_KEY = "sys_config:";

    /**
     * Cache key quản lý từ điển
     */
    public static final String SYS_DICT_KEY = "sys_dict:";

    /**
     * Redis key chống gửi trùng lặp
     */
    public static final String REPEAT_SUBMIT_KEY = "repeat_submit:";

    /**
     * Redis key giới hạn lưu lượng
     */
    public static final String RATE_LIMIT_KEY = "rate_limit:";

    /**
     * Redis key số lần nhập sai mật khẩu tài khoản đăng nhập
     */
    public static final String PWD_ERR_CNT_KEY = "pwd_err_cnt:";
}
