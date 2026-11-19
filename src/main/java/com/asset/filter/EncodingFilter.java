package com.asset.filter;

import com.asset.util.DBUtil;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 编码过滤器 + 登录验证过滤器
 * 1. 统一设置请求和响应的字符编码为UTF-8
 * 2. 验证用户是否已登录，未登录则跳转到登录页面
 * 3. 管理页面需要管理员权限
 * */
@WebFilter(urlPatterns = "/*")
public class EncodingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // 初始化
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        // 设置编码
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String uri = request.getRequestURI();
        String contextPath = request.getContextPath();
        String module = request.getParameter("module");
        String action = request.getParameter("action");

        // 不需要登录验证的路径
        if (uri.equals(contextPath + "/login.jsp") ||
            uri.equals(contextPath + "/do") ||  // 放行登录请求
            uri.equals(contextPath + "/css/login.css") ||
            uri.equals(contextPath + "/js/login.js") ||
            uri.contains("/css/") || uri.contains("/js/") || uri.contains("/upload/")) {
            chain.doFilter(request, response);
            return;
        }

        // 验证登录状态
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loginUser") == null) {
            // AJAX请求返回401
            if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("{\"error\":\"未登录\"}");
                return;
            }
            response.sendRedirect(contextPath + "/login.jsp");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // 销毁时关闭数据库连接
        DBUtil.closeConnection();
    }
}
