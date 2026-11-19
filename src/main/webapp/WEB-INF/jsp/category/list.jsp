<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="分类管理"/>
    <jsp:param name="active" value="category"/>
</jsp:include>

<% if ("addSuccess".equals(request.getParameter("msg"))) { %>
<div class="alert alert-success">✅ 分类添加成功</div>
<% } else if ("editSuccess".equals(request.getParameter("msg"))) { %>
<div class="alert alert-success">✅ 分类更新成功</div>
<% } else if ("deleteSuccess".equals(request.getParameter("msg"))) { %>
<div class="alert alert-success">✅ 分类删除成功</div>
<% } %>

<div class="card">
    <div class="card-header">
        <h4>📁 分类列表</h4>
        <a href="${pageContext.request.contextPath}/do?module=category&action=add" class="btn btn-primary">➕ 新增分类</a>
    </div>
    <div class="table-container">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>分类名称</th>
                    <th>描述</th>
                    <th>父分类</th>
                    <th>状态</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${categoryList}" var="cat">
                <tr>
                    <td>${cat.id}</td>
                    <td><strong>${cat.name}</strong></td>
                    <td>${cat.description}</td>
                    <td>
                        <c:choose>
                            <c:when test="${cat.parentId == 0}">— (顶级分类)</c:when>
                            <c:otherwise>
                                <c:forEach items="${topList}" var="top">
                                    <c:if test="${top.id == cat.parentId}">${top.name}</c:if>
                                </c:forEach>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <span class="status-badge ${cat.status == 1 ? 'status-1' : 'status-4'}">
                            ${cat.status == 1 ? '启用' : '禁用'}
                        </span>
                    </td>
                    <td>
                        <div class="action-bar">
                            <a href="${pageContext.request.contextPath}/do?module=category&action=edit&id=${cat.id}" class="btn btn-sm btn-warning">编辑</a>
                            <a href="javascript:void(0)" onclick="confirmDelete('${cat.id}')" class="btn btn-sm btn-danger">删除</a>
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
    if (confirm('确定要删除该分类吗？')) {
        window.location.href = '${pageContext.request.contextPath}/do?module=category&action=delete&id=' + id;
    }
}
</script>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
