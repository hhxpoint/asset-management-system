<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="编辑分类"/>
    <jsp:param name="active" value="category"/>
</jsp:include>

<div class="card">
    <div class="card-header">
        <h4>✏️ 编辑分类</h4>
        <a href="${pageContext.request.contextPath}/do?module=category&action=list" class="btn btn-outline">← 返回列表</a>
    </div>

    <form action="${pageContext.request.contextPath}/do" method="post" style="max-width:600px;">
        <input type="hidden" name="module" value="category">
        <input type="hidden" name="action" value="doEdit">
        <input type="hidden" name="id" value="${category.id}">

        <div class="form-group">
            <label>分类名称 <span class="required">*</span></label>
            <input type="text" name="name" class="form-control" value="${category.name}" required>
        </div>
        <div class="form-group">
            <label>父分类</label>
            <select name="parentId" class="form-control">
                <option value="0" ${category.parentId == 0 ? 'selected' : ''}>顶级分类</option>
                <c:forEach items="${topList}" var="top">
                    <option value="${top.id}" ${category.parentId == top.id ? 'selected' : ''}>${top.name}</option>
                </c:forEach>
            </select>
        </div>
        <div class="form-group">
            <label>分类描述</label>
            <textarea name="description" class="form-control">${category.description}</textarea>
        </div>

        <div style="text-align:center;margin-top:20px;">
            <button type="submit" class="btn btn-primary" style="padding:12px 40px;">✅ 保存修改</button>
        </div>
    </form>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
