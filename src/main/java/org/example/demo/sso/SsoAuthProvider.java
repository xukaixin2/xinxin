package org.example.demo.sso;

import jakarta.servlet.http.HttpServletRequest;

/**
 * SSO认证提供者接口，后续对接OA/企业微信时实现此类即可
 */

public interface SsoAuthProvider {
    /**
     * 从请求中解析用户身份
     * @return 用户信息（userId+userName），解析失败返回 null
     */
    UserInfo resolveUser(HttpServletRequest request);

    /**
     * 获取登录页跳转地址（SSO登录页或授权URL）
     */
    String getLoginUrl();

    /**
     * 获取登出地址
     */
    String getLogoutUrl();

    class UserInfo {
        private String userId;
        private String userName;

        public UserInfo(String userId, String userName) {
            this.userId = userId;
            this.userName = userName;
        }
        public String getUserId() { return userId; }
        public String getUserName() { return userName; }
    }

}
