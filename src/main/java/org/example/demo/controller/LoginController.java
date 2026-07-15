package org.example.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.example.demo.config.AuthType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class LoginController {
    /**
     * 简单模式：内置账号（示例，后续改数据库）
     */
    private static final Map<String, String> SIMPLE_USERS = Map.of(
            "admin", "123456"
    );
    @Value("${auth.mode:simple}")
    private String authMode;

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
            if (SIMPLE_USERS.containsKey(username)
                    && SIMPLE_USERS.get(username).equals(password)) {
                session.setAttribute("userId", username);
                session.setAttribute("userName", username);
                return Map.of("success", true);
            }
            return Map.of("success", false, "msg", "账号或密码错误");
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
                "userName", session.getAttribute("userName")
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
