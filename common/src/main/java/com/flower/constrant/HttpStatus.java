package com.flower.constrant;

/**
 * Mã trạng thái phản hồi
 *
 * @author ruoyi
 */
public class HttpStatus {
    /**
     * Thao tác thành công
     */
    public static final int SUCCESS = 200;

    /**
     * Tạo đối tượng thành công
     */
    public static final int CREATED = 201;

    /**
     * Yêu cầu đã được chấp nhận
     */
    public static final int ACCEPTED = 202;

    /**
     * Thao tác đã thành công nhưng không có dữ liệu trả về
     */
    public static final int NO_CONTENT = 204;

    /**
     * Tài nguyên đã bị xóa
     */
    public static final int MOVED_PERM = 301;

    /**
     * Chuyển hướng
     */
    public static final int SEE_OTHER = 303;

    /**
     * Tài nguyên không thay đổi
     */
    public static final int NOT_MODIFIED = 304;

    /**
     * Danh sách tham số không hợp lệ (thiếu tham số hoặc sai định dạng)
     */
    public static final int BAD_REQUEST = 400;

    /**
     * Chưa được xác thực
     */
    public static final int UNAUTHORIZED = 401;

    /**
     * Truy cập bị hạn chế hoặc thông tin xác thực đã hết hạn
     */
    public static final int FORBIDDEN = 403;

    /**
     * Không tìm thấy tài nguyên hoặc dịch vụ
     */
    public static final int NOT_FOUND = 404;

    /**
     * Phương thức HTTP không được phép
     */
    public static final int BAD_METHOD = 405;

    /**
     * Tài nguyên xung đột hoặc đang bị khóa
     */
    public static final int CONFLICT = 409;

    /**
     * Kiểu dữ liệu hoặc kiểu phương tiện không được hỗ trợ
     */
    public static final int UNSUPPORTED_TYPE = 415;

    /**
     * Lỗi nội bộ hệ thống
     */
    public static final int ERROR = 500;

    /**
     * Giao diện chưa được triển khai
     */
    public static final int NOT_IMPLEMENTED = 501;

    /**
     * Thông báo cảnh báo hệ thống
     */
    public static final int WARN = 601;
}
