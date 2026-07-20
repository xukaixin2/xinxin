package org.example.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.example.demo.config.AuthType;
import org.example.demo.dao.UserDao;
import org.example.demo.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/auth")
public class LoginController {

    @Value("${auth.mode:simple}")
    private String authMode;



    private final UserDao userDao;

    public LoginController(UserDao userDao) {
        this.userDao = userDao;
    }

    /**
     * 登录
     */
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body,
                                     HttpServletRequest request) {
        AuthType mode = AuthType.valueOf(authMode.toUpperCase());
        HttpSession session = request.getSession();

        if (mode == AuthType.SIMPLE) {
            String username = body.get("username");
            String password = body.get("password");

            User user = userDao.queryByUsername(username);
            if (user == null || !user.getPassword().equals(password)) {
                return Map.of("success", false, "msg", "账号或密码错误");
            }
            if (!"正常".equals(user.getStatus())) {
                return Map.of("success", false, "msg", "账号已禁用请联系管理员");
            }

            Set<String> perms = userDao.queryPermissionsByRoleId(user.getRoleId());

            session.setAttribute("userId", user.getUserId());
            session.setAttribute("userName", user.getUsername());
            session.setAttribute("roleName", user.getRoleName());
            session.setAttribute("permissions", perms);

            return Map.of("success", true);
        }

        // SSO 模式由 Filter 处理，不会走到这里
        return Map.of("success", false, "msg", "请通过SSO登录");
    }

    /**
     * 获取当前登录用户
     */
    @GetMapping("/current-user")
    public Map<String, Object> currentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            return Map.of("loggedIn", false);
        }
        return Map.of(
                "loggedIn", true,
                "userId", session.getAttribute("userId"),
                "userName", session.getAttribute("userName"),
                "roleName", session.getAttribute("roleName")
        );
    }

    /**
     * 登出
     */
    @PostMapping("/logout")
    public Map<String, Object> logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return Map.of("success", true);
    }

}
