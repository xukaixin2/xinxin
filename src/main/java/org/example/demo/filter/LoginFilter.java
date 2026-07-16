package org.example.demo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.demo.config.AuthType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
@Order(1)

public class LoginFilter implements Filter {

    /**
     * 不拦截的路径
     */
    private static final List<String> WHITE_LIST = List.of(
            "/auth/",       // 登录接口
            "/login.html",  // 登录页
            "/swagger",     // Swagger
            "/v3/api-docs"  // OpenAPI JSON
    );

    /**
     * 接口路径 -> 所需权限码映射
     */
    private static final Map<String, String> PERM_MAP = Map.ofEntries(
            Map.entry("/addarea", "area:add"),
            Map.entry("/modifyarea", "area:edit"),
            Map.entry("/removearea", "area:delete"),
            Map.entry("/addshop", "shop:add"),
            Map.entry("/modifyshop", "shop:edit"),
            Map.entry("/removeshop", "shop:delete"),
            Map.entry("/additem", "item:add"),
            Map.entry("/modifyitem", "item:edit"),
            Map.entry("/removeitem", "item:delete")
    );

    @Value("${auth.mode:simple}")
    private String authMode;

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp,
                         FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;
        String path = request.getRequestURI();

        // 白名单放行
        for (String white : WHITE_LIST) {
            if (path.contains(white)) {
                chain.doFilter(req, resp);
                return;
            }
        }

        AuthType mode = AuthType.valueOf(authMode.toUpperCase());

        if (mode == AuthType.SIMPLE) {
            // 简单模式：检查 Session
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("userId") == null) {
                response.sendRedirect("/login.html");
                return;
            }

            // 权限检查
            for (Map.Entry<String, String> entry : PERM_MAP.entrySet()) {
                if (path.contains(entry.getKey())) {
                    @SuppressWarnings("unchecked")
                    Set<String> permissions = (Set<String>) session.getAttribute("permissions");
                    if (permissions == null || !permissions.contains(entry.getValue())) {
                        response.setStatus(403);
                        response.setContentType("application/json;charset=UTF-8");
                        response.getWriter().write("{\"success\":false,\"msg\":\"无权限\"}");
                        return;
                    }
                    break;
                }
            }

            chain.doFilter(req, resp);
            return;
        }

        // SSO 模式：后续实现 SsoAuthProvider 后启用
        // SsoAuthProvider provider = SpringContextHolder.getBean(SsoAuthProvider.class);
        // SsoAuthProvider.UserInfo user = provider.resolveUser(request);
        // if (user == null) {
        //     response.sendRedirect(provider.getLoginUrl());
        //     return;
        // }
        // request.getSession().setAttribute("userId", user.getUserId());

        chain.doFilter(req, resp);
    }
}
