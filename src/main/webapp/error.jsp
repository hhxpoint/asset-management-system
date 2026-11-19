<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>错误 - 固定资产管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>
<div class="login-container">
    <div class="login-box" style="text-align:center;">
        <h2 style="color:#ff4d4f;margin-bottom:16px;">⚠️ 系统错误</h2>
        <p style="color:#666;margin-bottom:8px;">抱歉，系统处理请求时发生了错误</p>
        <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error" style="text-align:left;margin:16px 0;">
            <%= request.getAttribute("error") %>
        </div>
        <% } %>
        <% if (exception != null) { %>
        <div style="background:#f5f5f5;padding:12px;border-radius:8px;text-align:left;font-size:12px;color:#999;margin:16px 0;word-break:break-all;">
            <%= exception.getMessage() %>
        </div>
        <% } %>
        <a href="${pageContext.request.contextPath}/do?module=main&action=index" class="btn btn-primary btn-block" style="margin-top:16px;">
            返回首页
        </a>
    </div>
</div>
</body>
</html>
