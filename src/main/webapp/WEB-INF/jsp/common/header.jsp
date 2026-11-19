<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${param.title} - 固定资产管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="wrapper">
    <!-- 侧边栏 -->
    <nav class="sidebar">
        <div class="sidebar-header">
            <h2>🏢 资产管理</h2>
        </div>
        <ul class="nav-menu">
            <li><a href="${pageContext.request.contextPath}/do?module=main&action=index" 
                   class="${param.active == 'dashboard' ? 'active' : ''}">
                <span class="icon">📊</span> 首页仪表盘</a></li>
            <li><a href="${pageContext.request.contextPath}/do?module=asset&action=list" 
                   class="${param.active == 'asset' ? 'active' : ''}">
                <span class="icon">📦</span> 资产管理</a></li>
            <li><a href="${pageContext.request.contextPath}/do?module=category&action=list" 
                   class="${param.active == 'category' ? 'active' : ''}">
                <span class="icon">📁</span> 分类管理</a></li>
            <li><a href="${pageContext.request.contextPath}/do?module=record&action=list" 
                   class="${param.active == 'record' ? 'active' : ''}">
                <span class="icon">📋</span> 操作记录</a></li>
            <% if ("admin".equals(session.getAttribute("role"))) { %>
            <li><a href="${pageContext.request.contextPath}/do?module=user&action=list" 
                   class="${param.active == 'user' ? 'active' : ''}">
                <span class="icon">👥</span> 用户管理</a></li>
            <% } %>
        </ul>
    </nav>
    
    <!-- 主内容区 -->
    <div class="main-content">
        <header class="topbar">
            <div class="topbar-left">
                <h3>${param.title}</h3>
            </div>
            <div class="topbar-right">
                <span>👤 <%= session.getAttribute("realName") %></span>
                <span class="badge"><%= session.getAttribute("role") %></span>
                <a href="${pageContext.request.contextPath}/do?module=user&action=changePwd" class="topbar-link">修改密码</a>
                <a href="${pageContext.request.contextPath}/do?module=user&action=logout" class="topbar-link logout">退出登录</a>
            </div>
        </header>
        <div class="content">
