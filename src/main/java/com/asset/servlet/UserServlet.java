package com.asset.servlet;

import com.asset.dao.UserDao;
import com.asset.model.User;
import com.asset.util.MD5Util;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * 用户管理Servlet
 * 处理用户登录、注册、增删改查等操作
 */
public class UserServlet {
    private UserDao userDao = new UserDao();

    /**
     * 用户登录
     */
    public void login(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            request.setAttribute("error", "用户名和密码不能为空");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        String encryptedPwd = MD5Util.md5(password);
        
        // 调试日志
        System.out.println("===== 登录调试 =====");
        System.out.println("用户名: " + username);
        System.out.println("输入密码: " + password);
        System.out.println("MD5加密: " + encryptedPwd);
        
        User user = userDao.login(username, encryptedPwd);
        
        System.out.println("查询结果: " + (user != null ? "找到用户" : "未找到用户"));
        System.out.println("===================");

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("loginUser", user);
            session.setAttribute("userId", user.getId());
            session.setAttribute("username", user.getUsername());
            session.setAttribute("realName", user.getRealName());
            session.setAttribute("role", user.getRole());
            response.sendRedirect(request.getContextPath() + "/do?module=main&action=index");
        } else {
            // 尝试查找用户看看数据库中密码是什么
            User testUser = userDao.findByUsername(username);
            if (testUser != null) {
                System.out.println("数据库中用户存在，密码是: " + testUser.getPassword());
                request.setAttribute("error", "用户名或密码错误 (调试: 输入MD5=" + encryptedPwd + ", 数据库=" + testUser.getPassword() + ")");
            } else {
                request.setAttribute("error", "用户名或密码错误 (调试: 用户不存在)");
            }
            request.setAttribute("username", username);
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }

    /**
     * 用户注销
     */
    public void logout(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }

    /**
     * 用户列表
     */
    public void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<User> userList = userDao.findAll();
        request.setAttribute("userList", userList);
        request.getRequestDispatcher("/WEB-INF/jsp/user/list.jsp").forward(request, response);
    }

    /**
     * 跳转到添加用户页面
     */
    public void add(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/jsp/user/add.jsp").forward(request, response);
    }

    /**
     * 执行添加用户
     */
    public void doAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String realName = request.getParameter("realName");
        String role = request.getParameter("role");
        String department = request.getParameter("department");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");

        if (userDao.existsByUsername(username)) {
            request.setAttribute("error", "用户名已存在");
            request.setAttribute("username", username);
            request.getRequestDispatcher("/WEB-INF/jsp/user/add.jsp").forward(request, response);
            return;
        }

        User user = new User(username, MD5Util.md5(password), realName, role);
        user.setDepartment(department);
        user.setPhone(phone);
        user.setEmail(email);

        int id = userDao.insert(user);
        if (id > 0) {
            response.sendRedirect(request.getContextPath() + "/do?module=user&action=list&msg=addSuccess");
        } else {
            request.setAttribute("error", "添加用户失败");
            request.getRequestDispatcher("/WEB-INF/jsp/user/add.jsp").forward(request, response);
        }
    }

    /**
     * 跳转到编辑用户页面
     */
    public void edit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        User user = userDao.findById(id);
        request.setAttribute("user", user);
        request.getRequestDispatcher("/WEB-INF/jsp/user/edit.jsp").forward(request, response);
    }

    /**
     * 执行更新用户
     */
    public void doEdit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String realName = request.getParameter("realName");
        String role = request.getParameter("role");
        String department = request.getParameter("department");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");

        User user = userDao.findById(id);
        if (user != null) {
            user.setRealName(realName);
            user.setRole(role);
            user.setDepartment(department);
            user.setPhone(phone);
            user.setEmail(email);
            userDao.update(user);
        }
        response.sendRedirect(request.getContextPath() + "/do?module=user&action=list&msg=editSuccess");
    }

    /**
     * 删除用户
     */
    public void delete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        userDao.delete(id);
        response.sendRedirect(request.getContextPath() + "/do?module=user&action=list&msg=deleteSuccess");
    }

    /**
     * 修改密码页面
     */
    public void changePwd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/jsp/user/changePwd.jsp").forward(request, response);
    }

    /**
     * 执行修改密码
     */
    public void doChangePwd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        int userId = (int) session.getAttribute("userId");
        String oldPwd = request.getParameter("oldPwd");
        String newPwd = request.getParameter("newPwd");
        String confirmPwd = request.getParameter("confirmPwd");

        User user = userDao.findById(userId);
        if (user == null || !MD5Util.verify(oldPwd, user.getPassword())) {
            request.setAttribute("error", "原密码错误");
            request.getRequestDispatcher("/WEB-INF/jsp/user/changePwd.jsp").forward(request, response);
            return;
        }
        if (!newPwd.equals(confirmPwd)) {
            request.setAttribute("error", "两次输入的新密码不一致");
            request.getRequestDispatcher("/WEB-INF/jsp/user/changePwd.jsp").forward(request, response);
            return;
        }

        userDao.updatePassword(userId, MD5Util.md5(newPwd));
        request.setAttribute("success", "密码修改成功，请重新登录");
        request.getRequestDispatcher("/WEB-INF/jsp/user/changePwd.jsp").forward(request, response);
    }
}
