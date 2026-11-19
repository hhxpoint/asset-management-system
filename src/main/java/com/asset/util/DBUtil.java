package com.asset.util;

import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

/**
 * 数据库连接工具类
 * 使用JDBC连接MySQL数据库
 * 采用ThreadLocal管理Connection，支持事务
 */
public class DBUtil {

    private static String driver;
    private static String url;
    private static String username;
    private static String password;

    // ThreadLocal用于存储当前线程的数据库连接（事务支持）
    private static ThreadLocal<Connection> threadLocal = new ThreadLocal<>();

    static {
        try {
            Properties props = new Properties();
            InputStream is = DBUtil.class.getClassLoader().getResourceAsStream("db.properties");
            if (is != null) {
                props.load(is);
                driver = props.getProperty("jdbc.driver");
                url = props.getProperty("jdbc.url");
                username = props.getProperty("jdbc.username");
                password = props.getProperty("jdbc.password");
                Class.forName(driver);
            } else {
                // 默认配置
                driver = "com.mysql.cj.jdbc.Driver";
                url = "jdbc:mysql://localhost:3306/asset_management?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8&allowPublicKeyRetrieval=true";
                username = "root";
                password = "123456";
                Class.forName(driver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("数据库配置加载失败", e);
        }
    }

    /**
     * 获取数据库连接
     */
    public static Connection getConnection() throws SQLException {
        Connection conn = threadLocal.get();
        if (conn == null || conn.isClosed()) {
            conn = DriverManager.getConnection(url, username, password);
            threadLocal.set(conn);
        }
        return conn;
    }

    /**
     * 开启事务
     */
    public static void beginTransaction() throws SQLException {
        Connection conn = getConnection();
        conn.setAutoCommit(false);
    }

    /**
     * 提交事务
     */
    public static void commitTransaction() throws SQLException {
        Connection conn = threadLocal.get();
        if (conn != null) {
            conn.commit();
        }
    }

    /**
     * 回滚事务
     */
    public static void rollbackTransaction() throws SQLException {
        Connection conn = threadLocal.get();
        if (conn != null) {
            conn.rollback();
        }
    }

    /**
     * 关闭资源
     */
    public static void close(ResultSet rs, Statement stmt, Connection conn) {
        try {
            if (rs != null) rs.close();
        } catch (SQLException e) { e.printStackTrace(); }
        try {
            if (stmt != null) stmt.close();
        } catch (SQLException e) { e.printStackTrace(); }
        try {
            if (conn != null) {
                // 如果是从ThreadLocal获取的连接，不关闭（由Filter统一管理）
                // 这里关闭非ThreadLocal的连接
                Connection threadConn = threadLocal.get();
                if (conn != threadConn) {
                    conn.close();
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    /**
     * 关闭连接并从ThreadLocal移除
     */
    public static void closeConnection() {
        Connection conn = threadLocal.get();
        if (conn != null) {
            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException e) { e.printStackTrace(); }
            threadLocal.remove();
        }
    }
}
