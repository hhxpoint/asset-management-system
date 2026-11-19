<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="修改密码"/>
    <jsp:param name="active" value=""/>
</jsp:include>

<div class="card">
    <div class="card-header">
        <h4>🔑 修改密码</h4>
    </div>

    <% if (request.getAttribute("error") != null) { %>
    <div class="alert alert-error">❌ ${error}</div>
    <% } %>
    <% if (request.getAttribute("success") != null) { %>
    <div class="alert alert-success">✅ ${success}</div>
    <% } %>

    <form action="${pageContext.request.contextPath}/do" method="post" style="max-width:500px;">
        <input type="hidden" name="module" value="user">
        <input type="hidden" name="action" value="doChangePwd">

        <div class="form-group">
            <label>原密码 <span class="required">*</span></label>
            <input type="password" name="oldPwd" class="form-control" required placeholder="请输入原密码">
        </div>
        <div class="form-group">
            <label>新密码 <span class="required">*</span></label>
            <input type="password" name="newPwd" class="form-control" required placeholder="请输入新密码" minlength="6">
        </div>
        <div class="form-group">
            <label>确认新密码 <span class="required">*</span></label>
            <input type="password" name="confirmPwd" class="form-control" required placeholder="请再次输入新密码">
        </div>

        <div style="text-align:center;margin-top:20px;">
            <button type="submit" class="btn btn-primary" style="padding:12px 40px;">✅ 确认修改</button>
        </div>
    </form>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
