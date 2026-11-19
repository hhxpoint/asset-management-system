<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="编辑用户"/>
    <jsp:param name="active" value="user"/>
</jsp:include>

<div class="card">
    <div class="card-header">
        <h4>✏️ 编辑用户 - ${user.username}</h4>
        <a href="${pageContext.request.contextPath}/do?module=user&action=list" class="btn btn-outline">← 返回列表</a>
    </div>

    <form action="${pageContext.request.contextPath}/do" method="post" style="max-width:600px;">
        <input type="hidden" name="module" value="user">
        <input type="hidden" name="action" value="doEdit">
        <input type="hidden" name="id" value="${user.id}">

        <div class="form-group">
            <label>用户名</label>
            <input type="text" class="form-control" value="${user.username}" readonly>
        </div>
        <div class="form-group">
            <label>真实姓名 <span class="required">*</span></label>
            <input type="text" name="realName" class="form-control" value="${user.realName}" required>
        </div>
        <div class="form-group">
            <label>角色</label>
            <select name="role" class="form-control">
                <option value="user" ${user.role == 'user' ? 'selected' : ''}>普通用户</option>
                <option value="admin" ${user.role == 'admin' ? 'selected' : ''}>管理员</option>
            </select>
        </div>
        <div class="form-group">
            <label>部门</label>
            <input type="text" name="department" class="form-control" value="${user.department}">
        </div>
        <div class="form-group">
            <label>联系电话</label>
            <input type="text" name="phone" class="form-control" value="${user.phone}">
        </div>
        <div class="form-group">
            <label>邮箱</label>
            <input type="email" name="email" class="form-control" value="${user.email}">
        </div>

        <div style="text-align:center;margin-top:20px;">
            <button type="submit" class="btn btn-primary" style="padding:12px 40px;">✅ 保存修改</button>
        </div>
    </form>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
