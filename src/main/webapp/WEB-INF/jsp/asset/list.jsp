<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="资产管理"/>
    <jsp:param name="active" value="asset"/>
</jsp:include>

<% if ("addSuccess".equals(request.getParameter("msg"))) { %>
<div class="alert alert-success">✅ 资产添加成功</div>
<% } else if ("editSuccess".equals(request.getParameter("msg"))) { %>
<div class="alert alert-success">✅ 资产更新成功</div>
<% } else if ("deleteSuccess".equals(request.getParameter("msg"))) { %>
<div class="alert alert-success">✅ 资产删除成功</div>
<% } %>

<!-- 搜索栏 -->
<div class="search-bar">
    <form action="${pageContext.request.contextPath}/do" method="get" style="display:flex;flex-wrap:wrap;gap:12px;align-items:flex-end;width:100%;">
        <input type="hidden" name="module" value="asset">
        <input type="hidden" name="action" value="list">
        <div class="form-group">
            <label>资产编号</label>
            <input type="text" name="assetCode" class="form-control" value="${searchAssetCode}" placeholder="输入编号">
        </div>
        <div class="form-group">
            <label>资产名称</label>
            <input type="text" name="name" class="form-control" value="${searchName}" placeholder="输入名称">
        </div>
        <div class="form-group">
            <label>分类</label>
            <select name="categoryId" class="form-control">
                <option value="">全部分类</option>
                <c:forEach items="${categoryList}" var="cat">
                    <option value="${cat.id}" ${searchCategoryId == cat.id ? 'selected' : ''}>${cat.name}</option>
                </c:forEach>
            </select>
        </div>
        <div class="form-group">
            <label>状态</label>
            <select name="status" class="form-control">
                <option value="">全部状态</option>
                <option value="1" ${searchStatus == '1' ? 'selected' : ''}>在用</option>
                <option value="2" ${searchStatus == '2' ? 'selected' : ''}>闲置</option>
                <option value="3" ${searchStatus == '3' ? 'selected' : ''}>维修</option>
                <option value="4" ${searchStatus == '4' ? 'selected' : ''}>报废</option>
                <option value="5" ${searchStatus == '5' ? 'selected' : ''}>借出</option>
            </select>
        </div>
        <div class="form-group">
            <label>部门</label>
            <input type="text" name="department" class="form-control" value="${searchDepartment}" placeholder="输入部门">
        </div>
        <div class="form-group">
            <button type="submit" class="btn btn-primary">🔍 搜索</button>
            <a href="${pageContext.request.contextPath}/do?module=asset&action=list" class="btn btn-outline">重置</a>
        </div>
    </form>
</div>

<!-- 资产列表 -->
<div class="card">
    <div class="card-header">
        <h4>📦 资产列表 (共 ${assetList.size()} 条)</h4>
        <a href="${pageContext.request.contextPath}/do?module=asset&action=add" class="btn btn-primary">➕ 新增资产</a>
    </div>
    <div class="table-container">
        <table>
            <thead>
                <tr>
                    <th>资产编号</th>
                    <th>资产名称</th>
                    <th>分类</th>
                    <th>规格型号</th>
                    <th>购入价格</th>
                    <th>当前价值</th>
                    <th>存放位置</th>
                    <th>部门</th>
                    <th>状态</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${assetList}" var="asset">
                <tr>
                    <td><strong>${asset.assetCode}</strong></td>
                    <td>${asset.name}</td>
                    <td>${asset.categoryName}</td>
                    <td>${asset.specification}</td>
                    <td>¥<fmt:formatNumber value="${asset.purchasePrice}" type="number" maxFractionDigits="2"/></td>
                    <td>¥<fmt:formatNumber value="${asset.currentValue}" type="number" maxFractionDigits="2"/></td>
                    <td>${asset.location}</td>
                    <td>${asset.department}</td>
                    <td>
                        <span class="status-badge status-${asset.status}">
                            ${asset.statusText}
                        </span>
                    </td>
                    <td>
                        <div class="action-bar">
                            <a href="${pageContext.request.contextPath}/do?module=asset&action=view&id=${asset.id}" class="btn btn-sm btn-info">详情</a>
                            <a href="${pageContext.request.contextPath}/do?module=asset&action=edit&id=${asset.id}" class="btn btn-sm btn-warning">编辑</a>
                            <a href="javascript:void(0)" onclick="confirmDelete('${asset.id}')" class="btn btn-sm btn-danger">删除</a>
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
    if (confirm('确定要删除该资产吗？此操作不可恢复！')) {
        window.location.href = '${pageContext.request.contextPath}/do?module=asset&action=delete&id=' + id;
    }
}
</script>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
