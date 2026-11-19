package com.asset.listener;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

/**
 * 应用监听器
 * 监听ServletContext和HttpSession的生命周期事件
 * 用于系统初始化和在线用户统计
 * */
@WebListener
public class AppListener implements ServletContextListener,
        HttpSessionListener, HttpSessionAttributeListener {

    private static int onlineCount = 0;

    /**
     * 应用启动初始化
     */
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("=== 固定资产管理系统启动 ===");
        System.out.println("数据库: asset_management (MySQL)");
        System.out.println("默认管理员: admin / admin123");
        System.out.println("系统初始化完成!");
        sce.getServletContext().setAttribute("onlineCount", 0);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("=== 固定资产管理系统关闭 ===");
    }

    /**
     * Session创建 - 在线用户数+1
     */
    @Override
    public void sessionCreated(HttpSessionEvent se) {
        synchronized (AppListener.class) {
            onlineCount++;
            se.getSession().getServletContext().setAttribute("onlineCount", onlineCount);
        }
    }

    /**
     * Session销毁 - 在线用户数-1
     */
    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        synchronized (AppListener.class) {
            onlineCount--;
            if (onlineCount < 0) onlineCount = 0;
            se.getSession().getServletContext().setAttribute("onlineCount", onlineCount);
        }
    }

    @Override
    public void attributeAdded(HttpSessionBindingEvent event) {}

    @Override
    public void attributeRemoved(HttpSessionBindingEvent event) {}

    @Override
    public void attributeReplaced(HttpSessionBindingEvent event) {}
}
