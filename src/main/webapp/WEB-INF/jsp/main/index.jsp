<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="首页仪表盘"/>
    <jsp:param name="active" value="dashboard"/>
</jsp:include>

<!-- 统计卡片 -->
<div class="stat-cards">
    <div class="stat-card">
        <div class="stat-icon">📦</div>
        <div class="stat-info">
            <h3>${assetCount}</h3>
            <p>资产总数</p>
        </div>
    </div>
    <div class="stat-card">
        <div class="stat-icon">💰</div>
        <div class="stat-info">
            <h3>¥<fmt:formatNumber value="${totalValue}" type="number" maxFractionDigits="2"/></h3>
            <p>资产总价值</p>
        </div>
    </div>
    <div class="stat-card">
        <div class="stat-icon">👥</div>
        <div class="stat-info">
            <h3>${applicationScope.onlineCount != null ? applicationScope.onlineCount : 1}</h3>
            <p>在线用户</p>
        </div>
    </div>
</div>

<!-- 图表区 -->
<div class="charts-row">
    <div class="chart-box">
        <h4>📊 按分类统计</h4>
        <c:forEach items="${categoryStats}" var="stat">
            <div class="chart-item">
                <span>${stat[0]}</span>
                <span><strong>${stat[1]}</strong> 个</span>
            </div>
            <div class="chart-bar" style="width: ${stat[1] * 20 > 100 ? 100 : stat[1] * 20}%"></div>
        </c:forEach>
    </div>
    <div class="chart-box">
        <h4>📈 按状态统计</h4>
        <c:forEach items="${statusStats}" var="stat">
            <div class="chart-item">
                <span>${stat[0]}</span>
                <span><strong>${stat[1]}</strong> 个</span>
            </div>
            <div class="chart-bar" style="width: ${stat[1] * 10 > 100 ? 100 : stat[1] * 10}%"></div>
        </c:forEach>
    </div>
</div>

<!-- 快捷操作 -->
<div class="card">
    <div class="card-header">
        <h4>⚡ 快捷操作</h4>
    </div>
    <div class="action-bar">
        <a href="${pageContext.request.contextPath}/do?module=asset&action=add" class="btn btn-primary">➕ 新增资产</a>
        <a href="${pageContext.request.contextPath}/do?module=asset&action=list" class="btn btn-info">📦 资产列表</a>
        <a href="${pageContext.request.contextPath}/do?module=record&action=list" class="btn btn-outline">📋 操作记录</a>
        <a href="${pageContext.request.contextPath}/do?module=category&action=list" class="btn btn-outline">📁 分类管理</a>
    </div>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
