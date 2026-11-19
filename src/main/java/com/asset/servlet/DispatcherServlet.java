package com.asset.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.Method;

/**
 * 中央控制器 Servlet
 * 所有请求通过 /do 路径进入，根据 action 参数分发到对应的处理方法
 * 这是整个系统的核心调度器，实现了前端控制器模式
 */
@WebServlet("/do")
public class DispatcherServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 设置编码
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // 获取操作类型和目标模块
        String module = request.getParameter("module");
        String action = request.getParameter("action");

        if (module == null || module.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            // 根据模块路由到对应的Servlet处理类
            String servletClassName = getServletClassName(module);
            Class<?> clazz = Class.forName(servletClassName);
            Object servletInstance = clazz.newInstance();

            // 通过反射调用对应的方法
            if (action != null && !action.isEmpty()) {
                String methodName = action.replace("-", "");
                Method method = clazz.getMethod(methodName,
                        HttpServletRequest.class, HttpServletResponse.class);
                method.invoke(servletInstance, request, response);
            } else {
                // 默认调用list方法
                Method method = clazz.getMethod("list",
                        HttpServletRequest.class, HttpServletResponse.class);
                method.invoke(servletInstance, request, response);
            }
        } catch (ClassNotFoundException e) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "模块不存在: " + module);
        } catch (NoSuchMethodException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "操作不存在: " + action);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "系统错误: " + e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    /**
     * 根据模块名获取对应的Servlet处理类全限定名
     */
    private String getServletClassName(String module) {
        switch (module) {
            case "user":     return "com.asset.servlet.UserServlet";
            case "asset":    return "com.asset.servlet.AssetServlet";
            case "category": return "com.asset.servlet.CategoryServlet";
            case "record":   return "com.asset.servlet.RecordServlet";
            case "main":     return "com.asset.servlet.MainServlet";
            default:         return "com.asset.servlet.MainServlet";
        }
    }
}
