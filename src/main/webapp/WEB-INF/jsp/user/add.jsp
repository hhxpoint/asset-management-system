<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="新增用户"/>
    <jsp:param name="active" value="user"/>
</jsp:include>

<div class="card">
    <div class="card-header">
        <h4>➕ 新增用户</h4>
        <a href="${pageContext.request.contextPath}/do?module=user&action=list" class="btn btn-outline">← 返回列表</a>
    </div>

    <% if (request.getAttribute("error") != null) { %>
    <div class="alert alert-error">❌ ${error}</div>
    <% } %>

    <form action="${pageContext.request.contextPath}/do" method="post" style="max-width:600px;">
        <input type="hidden" name="module" value="user">
        <input type="hidden" name="action" value="doAdd">

        <div class="form-group">
            <label>用户名 <span class="required">*</span></label>
            <input type="text" name="username" class="form-control" value="${username}" required placeholder="请输入用户名">
        </div>
        <div class="form-group">
            <label>密码 <span class="required">*</span></label>
            <input type="password" name="password" class="form-control" required placeholder="请输入密码">
        </div>
        <div class="form-group">
            <label>真实姓名 <span class="required">*</span></label>
            <input type="text" name="realName" class="form-control" required placeholder="请输入真实姓名">
        </div>
        <div class="form-group">
            <label>角色</label>
            <select name="role" class="form-control">
                <option value="user">普通用户</option>
                <option value="admin">管理员</option>
            </select>
        </div>
        <div class="form-group">
            <label>部门</label>
            <input type="text" name="department" class="form-control" placeholder="请输入部门">
        </div>
        <div class="form-group">
            <label>联系电话</label>
            <input type="text" name="phone" class="form-control" placeholder="请输入联系电话">
        </div>
        <div class="form-group">
            <label>邮箱</label>
            <input type="email" name="email" class="form-control" placeholder="请输入邮箱">
        </div>

        <div style="text-align:center;margin-top:20px;">
            <button type="submit" class="btn btn-primary" style="padding:12px 40px;">✅ 确认添加</button>
        </div>
    </form>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
