package com.flower.utils;

import com.flower.constrant.Constants;
import com.flower.constrant.HttpStatus;
import com.flower.core.entity.Role;
import com.flower.core.model.LoginUser;
import com.flower.exception.user.ServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.util.PatternMatchUtils;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Lớp tiện ích dịch vụ bảo mật
 */
public class SecurityUtils {

    /**
     * ID người dùng
     **/
    public static Long getUserId() {
        try {
            return getLoginUser().getUserId();
        } catch (Exception e) {
            throw new ServiceException("Ngoại lệ trong việc lấy ID người dùng", HttpStatus.UNAUTHORIZED);
        }
    }

    /**
     * Lấy ID phòng ban
     **/
    public static Long getDeptId() {
        try {
            return getLoginUser().getDeptId();
        } catch (Exception e) {
            throw new ServiceException("Ngoại lệ trong việc lấy ID bộ phận", HttpStatus.UNAUTHORIZED);
        }
    }

    /**
     * Lấy tài khoản người dùng
     **/
    public static String getUsername() {
        try {
            return getLoginUser().getUsername();
        } catch (Exception e) {
            throw new ServiceException("Ngoại lệ trong việc lấy tài khoản người dùng", HttpStatus.UNAUTHORIZED);
        }
    }

    /**
     * Lấy thông tin người dùng
     **/
    public static LoginUser getLoginUser() {
        try {
            return (LoginUser) getAuthentication().getPrincipal();
        } catch (Exception e) {
            throw new ServiceException("Ngoại lệ trong việc lấy thông tin người dùng ", HttpStatus.UNAUTHORIZED);
        }
    }

    /**
     * Lấy Authentication
     */
    public static Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    /**
     * Tạo mật khẩu BCryptPasswordEncoder
     *
     * @param password Mật khẩu
     * @return Chuỗi đã mã hóa
     */
    public static String encryptPassword(String password) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        return passwordEncoder.encode(password);
    }

    /**
     * Kiểm tra mật khẩu có giống nhau không
     *
     * @param rawPassword     Mật khẩu thực tế
     * @param encodedPassword Chuỗi sau khi mã hóa
     * @return Kết quả
     */
    public static boolean matchesPassword(String rawPassword, String encodedPassword) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

    /**
     * Có phải là quản trị viên không
     *
     * @return Kết quả
     */
    public static boolean isAdmin() {
        return isAdmin(getUserId());
    }

    /**
     * Có phải là quản trị viên không
     *
     * @param userId ID người dùng
     * @return Kết quả
     */
    public static boolean isAdmin(Long userId) {
        return userId != null && 1L == userId;
    }

    /**
     * Xác minh người dùng có quyền nào đó hay không
     *
     * @param permission Chuỗi quyền
     * @return Người dùng có quyền đó hay không
     */
    public static boolean hasPermi(String permission) {
        return hasPermi(getLoginUser().getPermissions(), permission);
    }

    /**
     * Kiểm tra có chứa quyền hay không
     *
     * @param authorities Danh sách quyền
     * @param permission  Chuỗi quyền
     * @return Người dùng có quyền đó hay không
     */
    public static boolean hasPermi(Collection<String> authorities, String permission) {
        return authorities.stream().filter(StringUtils::hasText)
                .anyMatch(x -> Constants.ALL_PERMISSION.equals(x) || PatternMatchUtils.simpleMatch(x, permission));
    }

    /**
     * Xác minh người dùng có sở hữu vai trò nào đó hay không
     *
     * @param role Định danh vai trò
     * @return Người dùng có vai trò đó hay không
     */
    public static boolean hasRole(String role) {
        Set<Role> roleList = getLoginUser().getUser().getRoles();
        Collection<String> roles = roleList.stream().map(Role::getRoleKey).collect(Collectors.toSet());
        return hasRole(roles, role);
    }

    /**
     * Kiểm tra có chứa vai trò hay không
     *
     * @param roles Danh sách vai trò
     * @param role  Vai trò
     * @return Người dùng có quyền của vai trò đó hay không
     */
    public static boolean hasRole(Collection<String> roles, String role) {
        return roles.stream().filter(StringUtils::hasText)
                .anyMatch(x -> Constants.SUPER_ADMIN.equals(x) || PatternMatchUtils.simpleMatch(x, role));
    }

}
