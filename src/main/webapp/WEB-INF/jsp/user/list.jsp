<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="用户管理"/>
    <jsp:param name="active" value="user"/>
</jsp:include>

<% if ("addSuccess".equals(request.getParameter("msg"))) { %>
<div class="alert alert-success">✅ 用户添加成功</div>
<% } else if ("editSuccess".equals(request.getParameter("msg"))) { %>
<div class="alert alert-success">✅ 用户更新成功</div>
<% } else if ("deleteSuccess".equals(request.getParameter("msg"))) { %>
<div class="alert alert-success">✅ 用户删除成功</div>
<% } %>

<div class="card">
    <div class="card-header">
        <h4>👥 用户列表</h4>
        <a href="${pageContext.request.contextPath}/do?module=user&action=add" class="btn btn-primary">➕ 新增用户</a>
    </div>
    <div class="table-container">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>用户名</th>
                    <th>真实姓名</th>
                    <th>角色</th>
                    <th>部门</th>
                    <th>联系电话</th>
                    <th>邮箱</th>
                    <th>状态</th>
                    <th>创建时间</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${userList}" var="user">
                <tr>
                    <td>${user.id}</td>
                    <td><strong>${user.username}</strong></td>
                    <td>${user.realName}</td>
                    <td>
                        <span class="badge">${user.role}</span>
                    </td>
                    <td>${user.department}</td>
                    <td>${user.phone}</td>
                    <td>${user.email}</td>
                    <td>
                        <span class="status-badge ${user.status == 1 ? 'status-1' : 'status-4'}">
                            ${user.status == 1 ? '启用' : '禁用'}
                        </span>
                    </td>
                    <td><fmt:formatDate value="${user.createTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                    <td>
                        <div class="action-bar">
                            <a href="${pageContext.request.contextPath}/do?module=user&action=edit&id=${user.id}" class="btn btn-sm btn-warning">编辑</a>
                            <a href="javascript:void(0)" onclick="confirmDelete('${user.id}')" class="btn btn-sm btn-danger">删除</a>
                        </div>
                    </td>
                </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<script>
function confirmDelete(id) {
    if (confirm('确定要删除该用户吗？')) {
        window.location.href = '${pageContext.request.contextPath}/do?module=user&action=delete&id=' + id;
    }
}
</script>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
