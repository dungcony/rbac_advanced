package com.flower.constrant;

import io.jsonwebtoken.Claims;

import java.util.Locale;

/**
 * Thông tin hằng số dùng chung
 *
 * @author dungcony
 */
public class Constants {
    /**
     * Bộ ký tự UTF-8
     */
    public static final String UTF8 = "UTF-8";

    /**
     * Bộ ký tự GBK
     */
    public static final String GBK = "GBK";

    /**
     * Ngôn ngữ hệ thống
     */
    public static final Locale DEFAULT_LOCALE = Locale.SIMPLIFIED_CHINESE;

    /**
     * Tên miền chính www
     */
    public static final String WWW = "www.";

    /**
     * Yêu cầu HTTP
     */
    public static final String HTTP = "http://";

    /**
     * Yêu cầu HTTPS
     */
    public static final String HTTPS = "https://";

    /**
     * Mã thành công dùng chung
     */
    public static final String SUCCESS = "0";

    /**
     * Mã thất bại dùng chung
     */
    public static final String FAIL = "1";

    /**
     * Đăng nhập thành công
     */
    public static final String LOGIN_SUCCESS = "Success";

    /**
     * Đăng xuất
     */
    public static final String LOGOUT = "Logout";

    /**
     * Đăng ký
     */
    public static final String REGISTER = "Register";

    /**
     * Đăng nhập thất bại
     */
    public static final String LOGIN_FAIL = "Error";

    /**
     * Mã nhận diện mọi quyền
     */
    public static final String ALL_PERMISSION = "*:*:*";

    /**
     * Mã quyền vai trò quản trị viên
     */
    public static final String SUPER_ADMIN = "admin";

    /**
     * Dấu phân cách quyền vai trò
     */
    public static final String ROLE_DELIMITER = ",";

    /**
     * Dấu phân cách mã quyền
     */
    public static final String PERMISSION_DELIMITER = ",";

    /**
     * Thời hạn hiệu lực mã xác minh (phút)
     */
    public static final Integer CAPTCHA_EXPIRATION = 2;

    /**
     * Token
     */
    public static final String TOKEN = "token";

    /**
     * Tiền tố token
     */
    public static final String TOKEN_PREFIX = "Bearer ";

    /**
     * Tiền tố token
     */
    public static final String LOGIN_USER_KEY = "login_user_key";

    /**
     * ID người dùng
     */
    public static final String JWT_USERID = "userid";

    /**
     * Tên người dùng
     */
    public static final String JWT_USERNAME = Claims.SUBJECT;

    /**
     * Ảnh đại diện người dùng
     */
    public static final String JWT_AVATAR = "avatar";

    /**
     * Thời gian tạo
     */
    public static final String JWT_CREATED = "created";

    /**
     * Quyền người dùng
     */
    public static final String JWT_AUTHORITIES = "authorities";

    /**
     * Tiền tố đường dẫn ánh xạ tài nguyên
     */
    public static final String RESOURCE_PREFIX = "/profile";

    /**
     * Gọi phương thức từ xa RMI
     */
    public static final String LOOKUP_RMI = "rmi:";

    /**
     * Gọi phương thức từ xa LDAP
     */
    public static final String LOOKUP_LDAP = "ldap:";

    /**
     * Gọi phương thức từ xa LDAPS
     */
    public static final String LOOKUP_LDAPS = "ldaps:";

    /**
     * Cấu hình danh sách cho phép tự nhận diện đối tượng JSON (chỉ cho phép phân tích các package được chỉ định; phạm vi càng nhỏ càng an toàn)
     */
    public static final String[] JSON_WHITELIST_STR = {"com.ruoyi"};

    /**
     * Cấu hình danh sách cho phép của tác vụ định kỳ (chỉ cho phép truy cập các package được chỉ định; có thể tự bổ sung khi cần)
     */
    public static final String[] JOB_WHITELIST_STR = {"com.ruoyi.quartz.task"};

    /**
     * Các ký tự không được phép trong tác vụ định kỳ
     */
    public static final String[] JOB_ERROR_STR = {"java.net.URL", "javax.naming.InitialContext", "org.yaml.snakeyaml",
            "org.springframework", "org.apache", "com.ruoyi.common.utils.file", "com.ruoyi.common.config", "com.ruoyi.generator"};

    /**
     * Các hằng số liên quan đến phòng ban
     */
    public static class Dept {
        /**
         * Quyền truy cập toàn bộ dữ liệu
         */
        public static final String DATA_SCOPE_ALL = "1";

        /**
         * Quyền truy cập dữ liệu tùy chỉnh
         */
        public static final String DATA_SCOPE_CUSTOM = "2";

        /**
         * Quyền truy cập dữ liệu của phòng ban
         */
        public static final String DATA_SCOPE_DEPT = "3";

        /**
         * Quyền truy cập dữ liệu của phòng ban và các cấp bên dưới
         */
        public static final String DATA_SCOPE_DEPT_AND_CHILD = "4";

        /**
         * Chỉ quyền truy cập dữ liệu của chính người dùng
         */
        public static final String DATA_SCOPE_SELF = "5";
    }
}
