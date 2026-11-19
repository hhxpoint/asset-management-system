<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="资产详情"/>
    <jsp:param name="active" value="asset"/>
</jsp:include>

<div class="card">
    <div class="card-header">
        <h4>📋 资产详情 - ${asset.assetCode}</h4>
        <div class="action-bar">
            <a href="${pageContext.request.contextPath}/do?module=asset&action=edit&id=${asset.id}" class="btn btn-warning">✏️ 编辑</a>
            <a href="${pageContext.request.contextPath}/do?module=asset&action=list" class="btn btn-outline">← 返回列表</a>
        </div>
    </div>

    <div style="display:grid;grid-template-columns:1fr 1fr;gap:0 40px;">
        <div class="detail-row">
            <div class="detail-label">资产编号</div>
            <div class="detail-value"><strong>${asset.assetCode}</strong></div>
        </div>
        <div class="detail-row">
            <div class="detail-label">资产名称</div>
            <div class="detail-value">${asset.name}</div>
        </div>
        <div class="detail-row">
            <div class="detail-label">资产分类</div>
            <div class="detail-value">${asset.categoryName}</div>
        </div>
        <div class="detail-row">
            <div class="detail-label">规格型号</div>
            <div class="detail-value">${asset.specification}</div>
        </div>
        <div class="detail-row">
            <div class="detail-label">购入日期</div>
            <div class="detail-value"><fmt:formatDate value="${asset.purchaseDate}" pattern="yyyy-MM-dd"/></div>
        </div>
        <div class="detail-row">
            <div class="detail-label">购入价格</div>
            <div class="detail-value">¥<fmt:formatNumber value="${asset.purchasePrice}" type="number" maxFractionDigits="2"/></div>
        </div>
        <div class="detail-row">
            <div class="detail-label">当前价值</div>
            <div class="detail-value">¥<fmt:formatNumber value="${asset.currentValue}" type="number" maxFractionDigits="2"/></div>
        </div>
        <div class="detail-row">
            <div class="detail-label">折旧率</div>
            <div class="detail-value">${asset.depreciationRate}%</div>
        </div>
        <div class="detail-row">
            <div class="detail-label">存放位置</div>
            <div class="detail-value">${asset.location}</div>
        </div>
        <div class="detail-row">
            <div class="detail-label">使用部门</div>
            <div class="detail-value">${asset.department}</div>
        </div>
        <div class="detail-row">
            <div class="detail-label">负责人</div>
            <div class="detail-value">${asset.responsiblePerson}</div>
        </div>
        <div class="detail-row">
            <div class="detail-label">供应商</div>
            <div class="detail-value">${asset.supplier}</div>
        </div>
        <div class="detail-row">
            <div class="detail-label">质保到期日</div>
            <div class="detail-value"><fmt:formatDate value="${asset.warrantyDate}" pattern="yyyy-MM-dd"/></div>
        </div>
        <div class="detail-row">
            <div class="detail-label">当前状态</div>
            <div class="detail-value">
                <span class="status-badge status-${asset.status}">${asset.statusText}</span>
            </div>
        </div>
        <div class="detail-row" style="grid-column:span 2;">
            <div class="detail-label">备注</div>
            <div class="detail-value">${asset.remark}</div>
        </div>
        <c:if test="${not empty asset.imagePath}">
        <div class="detail-row" style="grid-column:span 2;">
            <div class="detail-label">资产图片</div>
            <div class="detail-value">
                <img src="${pageContext.request.contextPath}${asset.imagePath}" class="asset-image" alt="资产图片">
            </div>
        </div>
        </c:if>
    </div>
</div>

<!-- 操作记录 -->
<div class="card">
    <div class="card-header">
        <h4>📜 操作记录</h4>
    </div>
    <div class="table-container">
        <table>
            <thead>
                <tr>
                    <th>操作类型</th>
                    <th>操作人</th>
                    <th>操作时间</th>
                    <th>原位置</th>
                    <th>目标位置</th>
                    <th>备注</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${recordList}" var="record">
                <tr>
                    <td><span class="status-badge status-1">${record.operationType}</span></td>
                    <td>${record.operatorName}</td>
                    <td><fmt:formatDate value="${record.operateTime}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
                    <td>${record.fromLocation}</td>
                    <td>${record.toLocation}</td>
                    <td>${record.remark}</td>
                </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
