<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>固定资产管理系统 - 登录</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>
<div class="login-container">
    <div class="login-box">
        <div class="login-header">
            <h1>🏢 固定资产管理系统</h1>
            <p>Fixed Asset Management System</p>
        </div>
        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error">
                <i>⚠</i> <%= request.getAttribute("error") %>
            </div>
        <% } %>
        <form action="${pageContext.request.contextPath}/do" method="post" id="loginForm">
            <input type="hidden" name="module" value="user">
            <input type="hidden" name="action" value="login">
            <div class="form-group">
                <label for="username">
                    <span class="icon">👤</span> 用户名
                </label>
                <input type="text" id="username" name="username" 
                       value="${username != null ? username : ''}"
                       placeholder="请输入用户名" required autofocus>
            </div>
            <div class="form-group">
                <label for="password">
                    <span class="icon">🔒</span> 密码
                </label>
                <input type="password" id="password" name="password" 
                       placeholder="请输入密码" required>
            </div>
            <div class="form-group">
                <button type="submit" class="btn btn-primary btn-block">登 录</button>
            </div>
            <div class="login-footer">
                <p>默认账号: admin / admin123</p>
            </div>
        </form>
    </div>
</div>
<script>
document.getElementById('loginForm').addEventListener('submit', function(e) {
    var username = document.getElementById('username').value.trim();
    var password = document.getElementById('password').value.trim();
    if (!username || !password) {
        e.preventDefault();
        alert('请输入用户名和密码');
    }
});
</script>
</body>
</html>
