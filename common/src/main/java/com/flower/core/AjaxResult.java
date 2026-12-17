package com.flower.core;

import com.flower.constrant.HttpStatus;
import com.flower.utils.StringUtils;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.util.HashMap;
import java.util.Objects;

/**
 * Gửi/nhận yêu cầu thông qua API
 *
 */
@NoArgsConstructor
public class AjaxResult extends HashMap<String, Object> {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Mã trạng thái
     */
    public static final String CODE_TAG = "code";

    /**
     * Nội dung phản hồi
     */
    public static final String MSG_TAG = "msg";

    /**
     * Đối tượng dữ liệu
     */
    public static final String DATA_TAG = "data";

    /**
     * Khởi tạo một đối tượng AjaxResult mới.
     *
     * @param code mã trạng thái
     * @param msg  nội dung phản hồi
     */
    public AjaxResult(int code, String msg) {
        super.put(CODE_TAG, code);
        super.put(MSG_TAG, msg);
    }

    /**
     * Khởi tạo một đối tượng AjaxResult mới.
     *
     * @param code mã trạng thái
     * @param msg  nội dung phản hồi
     * @param data đối tượng dữ liệu
     */
    public AjaxResult(int code, String msg, Object data) {
        super.put(CODE_TAG, code);
        super.put(MSG_TAG, msg);
        if (StringUtils.isNotNull(data)) {
            super.put(DATA_TAG, data);
        }
    }


    // --------------------- SUCESS METHOD -----------------------//

    /**
     * Tạo phản hồi thành công.
     *
     * @return phản hồi thành công
     */
    public static AjaxResult success() {
        return AjaxResult.success("Hành động thành công");
    }

    /**
     * Tạo phản hồi thành công kèm dữ liệu.
     *
     * @return phản hồi thành công
     */
    public static AjaxResult success(Object data) {
        return AjaxResult.success("Hành động thành công", data);
    }

    /**
     * Tạo phản hồi thành công với thông báo tùy chỉnh.
     *
     * @param msg nội dung phản hồi
     * @return phản hồi thành công
     */
    public static AjaxResult success(String msg) {
        return AjaxResult.success(msg, null);
    }

    /**
     * Tạo phản hồi thành công với thông báo và dữ liệu.
     *
     * @param msg  nội dung phản hồi
     * @param data đối tượng dữ liệu
     * @return phản hồi thành công
     */
    public static AjaxResult success(String msg, Object data) {
        return new AjaxResult(HttpStatus.SUCCESS, msg, data);
    }

    //---------------------------- WARN METHOD -----------------------//

    /**
     * Tạo phản hồi cảnh báo.
     *
     * @param msg nội dung phản hồi
     * @return phản hồi cảnh báo
     */
    public static AjaxResult warn(String msg) {
        return AjaxResult.warn(msg, null);
    }

    /**
     * Tạo phản hồi cảnh báo kèm dữ liệu.
     *
     * @param msg  nội dung phản hồi
     * @param data đối tượng dữ liệu
     * @return phản hồi cảnh báo
     */
    public static AjaxResult warn(String msg, Object data) {
        return new AjaxResult(HttpStatus.WARN, msg, data);
    }

    // ---------------------------- ERROR METHOD -----------------------//

    /**
     * Tạo phản hồi lỗi.
     *
     * @return phản hồi lỗi
     */
    public static AjaxResult error() {
        return AjaxResult.error("hành động thất bại");
    }

    /**
     * Tạo phản hồi lỗi với thông báo tùy chỉnh.
     *
     * @param msg nội dung phản hồi
     * @return phản hồi lỗi
     */
    public static AjaxResult error(String msg) {
        return AjaxResult.error(msg, null);
    }

    /**
     * Tạo phản hồi lỗi kèm dữ liệu.
     *
     * @param msg  nội dung phản hồi
     * @param data đối tượng dữ liệu
     * @return phản hồi lỗi
     */
    public static AjaxResult error(String msg, Object data) {
        return new AjaxResult(HttpStatus.ERROR, msg, data);
    }

    /**
     * Tạo phản hồi lỗi với mã trạng thái tùy chỉnh.
     *
     * @param code mã trạng thái
     * @param msg  nội dung phản hồi
     * @return phản hồi lỗi
     */
    public static AjaxResult error(int code, String msg) {
        return new AjaxResult(code, msg, null);
    }

    /**
     * Kiểm tra đây có phải phản hồi thành công hay không.
     *
     * @return true nếu là phản hồi thành công
     */
    public boolean isSuccess() {
        return Objects.equals(HttpStatus.SUCCESS, this.get(CODE_TAG));
    }

    /**
     * Kiểm tra đây có phải phản hồi cảnh báo hay không.
     *
     * @return true nếu là phản hồi cảnh báo
     */
    public boolean isWarn() {
        return Objects.equals(HttpStatus.WARN, this.get(CODE_TAG));
    }

    /**
     * Kiểm tra đây có phải phản hồi lỗi hay không.
     *
     * @return true nếu là phản hồi lỗi
     */
    public boolean isError() {
        return Objects.equals(HttpStatus.ERROR, this.get(CODE_TAG));
    }

    /**
     * Hỗ trợ gọi phương thức theo chuỗi.
     *
     * @param key   khóa
     * @param value giá trị
     * @return đối tượng dữ liệu hiện tại
     */
    @Override
    public AjaxResult put(String key, Object value) {
        super.put(key, value);
        return this;
    }
}
