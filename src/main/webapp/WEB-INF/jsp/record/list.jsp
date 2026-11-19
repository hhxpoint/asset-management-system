<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="操作记录"/>
    <jsp:param name="active" value="record"/>
</jsp:include>

<!-- 搜索栏 -->
<div class="search-bar">
    <form action="${pageContext.request.contextPath}/do" method="get" style="display:flex;flex-wrap:wrap;gap:12px;align-items:flex-end;width:100%;">
        <input type="hidden" name="module" value="record">
        <input type="hidden" name="action" value="list">
        <div class="form-group">
            <label>资产编号</label>
            <input type="text" name="assetCode" class="form-control" value="${searchAssetCode}" placeholder="输入编号">
        </div>
        <div class="form-group">
            <label>操作类型</label>
            <select name="operationType" class="form-control">
                <option value="">全部类型</option>
                <option value="入库" ${searchOperationType == '入库' ? 'selected' : ''}>入库</option>
                <option value="领用" ${searchOperationType == '领用' ? 'selected' : ''}>领用</option>
                <option value="归还" ${searchOperationType == '归还' ? 'selected' : ''}>归还</option>
                <option value="调拨" ${searchOperationType == '调拨' ? 'selected' : ''}>调拨</option>
                <option value="维修" ${searchOperationType == '维修' ? 'selected' : ''}>维修</option>
                <option value="报废" ${searchOperationType == '报废' ? 'selected' : ''}>报废</option>
            </select>
        </div>
        <div class="form-group">
            <button type="submit" class="btn btn-primary">🔍 搜索</button>
            <a href="${pageContext.request.contextPath}/do?module=record&action=list" class="btn btn-outline">重置</a>
        </div>
    </form>
</div>

<!-- 记录列表 -->
<div class="card">
    <div class="card-header">
        <h4>📋 操作记录列表 (共 ${recordList.size()} 条)</h4>
    </div>
    <div class="table-container">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>资产编号</th>
                    <th>资产名称</th>
                    <th>操作类型</th>
                    <th>操作人</th>
                    <th>原位置</th>
                    <th>目标位置</th>
                    <th>原部门</th>
                    <th>目标部门</th>
                    <th>备注</th>
                    <th>操作时间</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${recordList}" var="record">
                <tr>
                    <td>${record.id}</td>
                    <td><strong>${record.assetCode}</strong></td>
                    <td>${record.assetName}</td>
                    <td>
                        <span class="badge badge-${record.operationType == '入库' ? 'success' : 
                            record.operationType == '报废' ? 'danger' : 
                            record.operationType == '领用' ? 'primary' : 
                            record.operationType == '归还' ? 'info' : 'warning'}">
                            ${record.operationType}
                        </span>
                    </td>
                    <td>${record.operatorName}</td>
                    <td>${record.fromLocation != null ? record.fromLocation : '-'}</td>
                    <td>${record.toLocation != null ? record.toLocation : '-'}</td>
                    <td>${record.fromDepartment != null ? record.fromDepartment : '-'}</td>
                    <td>${record.toDepartment != null ? record.toDepartment : '-'}</td>
                    <td>${record.remark != null ? record.remark : '-'}</td>
                    <td><fmt:formatDate value="${record.operateTime}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
                </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
