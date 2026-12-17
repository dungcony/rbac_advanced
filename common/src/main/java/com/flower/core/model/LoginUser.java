package com.flower.core.model;

import com.alibaba.fastjson2.annotation.JSONField;
import com.flower.core.entity.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serial;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Quyền danh tính người dùng đăng nhập
 *
 * @author dungcony
 */
@Getter
@Setter
public class LoginUser implements UserDetails {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * ID người dùng
     */
    private Long userId;

    /**
     * ID phòng ban
     */
    private Long deptId;

    /**
     * Mã định danh duy nhất của người dùng
     */
    private String token;

    /**
     * Thời gian đăng nhập
     */
    private Long loginTime;

    /**
     * Thời gian hết hạn
     */
    private Long expireTime;

    /**
     * Địa chỉ IP đăng nhập
     */
    private String ipaddr;

    /**
     * Địa điểm đăng nhập
     */
    private String loginLocation;

    /**
     * Loại trình duyệt
     */
    private String browser;

    /**
     * Hệ điều hành
     */
    private String os;

    /**
     * Danh sách quyền hạn
     */
    private Set<String> permissions;

    /**
     * Thông tin người dùng
     */
    private User user;

    public LoginUser() {
    }

    public LoginUser(User user, Set<String> permissions) {
        this.user = user;
        this.permissions = permissions;
    }

    public LoginUser(Long userId, Long deptId, User user, Set<String> permissions) {
        this.userId = userId;
        this.deptId = deptId;
        this.user = user;
        this.permissions = permissions;
    }

    @JSONField(serialize = false)
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUserName();
    }

    /**
     * Tài khoản có chưa hết hạn không, hết hạn sẽ không thể xác thực
     */
    @JSONField(serialize = false)
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * Chỉ định người dùng có được mở khóa không, người dùng bị khóa không thể xác thực danh tính
     *
     */
    @JSONField(serialize = false)
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * Cho biết thông tin xác thực (mật khẩu) của người dùng có chưa hết hạn không, thông tin xác thực hết hạn sẽ ngăn xác thực
     *
     */
    @JSONField(serialize = false)
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * Có khả dụng không, người dùng bị vô hiệu hóa không thể xác thực danh tính
     *
     */
    @JSONField(serialize = false)
    @Override
    public boolean isEnabled() {
        return true;
    }


    @Override
    @JSONField(serialize = false)
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (permissions == null || permissions.isEmpty()) {
            return Collections.emptyList();
        }
        return permissions.stream()
                .filter(Objects::nonNull)
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }
}
