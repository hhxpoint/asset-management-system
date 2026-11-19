<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="编辑资产"/>
    <jsp:param name="active" value="asset"/>
</jsp:include>

<div class="card">
    <div class="card-header">
        <h4>✏️ 编辑资产 - ${asset.assetCode}</h4>
        <a href="${pageContext.request.contextPath}/do?module=asset&action=list" class="btn btn-outline">← 返回列表</a>
    </div>

    <form action="${pageContext.request.contextPath}/do" method="post">
        <input type="hidden" name="module" value="asset">
        <input type="hidden" name="action" value="doEdit">
        <input type="hidden" name="id" value="${asset.id}">

        <div style="display:grid;grid-template-columns:1fr 1fr;gap:16px;">
            <div class="form-group">
                <label>资产编号</label>
                <input type="text" class="form-control" value="${asset.assetCode}" readonly>
            </div>
            <div class="form-group">
                <label>资产名称 <span class="required">*</span></label>
                <input type="text" name="name" class="form-control" value="${asset.name}" required>
            </div>
            <div class="form-group">
                <label>资产分类 <span class="required">*</span></label>
                <select name="categoryId" class="form-control" required>
                    <c:forEach items="${categoryList}" var="cat">
                        <option value="${cat.id}" ${asset.categoryId == cat.id ? 'selected' : ''}>${cat.name}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <label>规格型号</label>
                <input type="text" name="specification" class="form-control" value="${asset.specification}">
            </div>
            <div class="form-group">
                <label>购入日期</label>
                <input type="date" name="purchaseDate" class="form-control" 
                       value="<fmt:formatDate value='${asset.purchaseDate}' pattern='yyyy-MM-dd'/>">
            </div>
            <div class="form-group">
                <label>购入价格</label>
                <input type="number" name="purchasePrice" class="form-control" step="0.01" value="${asset.purchasePrice}">
            </div>
            <div class="form-group">
                <label>当前价值</label>
                <input type="number" name="currentValue" class="form-control" step="0.01" value="${asset.currentValue}">
            </div>
            <div class="form-group">
                <label>折旧率(%)</label>
                <input type="number" name="depreciationRate" class="form-control" step="0.01" value="${asset.depreciationRate}">
            </div>
            <div class="form-group">
                <label>存放位置</label>
                <input type="text" name="location" class="form-control" value="${asset.location}">
            </div>
            <div class="form-group">
                <label>使用部门</label>
                <input type="text" name="department" class="form-control" value="${asset.department}">
            </div>
            <div class="form-group">
                <label>负责人</label>
                <input type="text" name="responsiblePerson" class="form-control" value="${asset.responsiblePerson}">
            </div>
            <div class="form-group">
                <label>供应商</label>
                <input type="text" name="supplier" class="form-control" value="${asset.supplier}">
            </div>
            <div class="form-group">
                <label>质保到期日</label>
                <input type="date" name="warrantyDate" class="form-control"
                       value="<fmt:formatDate value='${asset.warrantyDate}' pattern='yyyy-MM-dd'/>">
            </div>
            <div class="form-group">
                <label>状态</label>
                <select name="status" class="form-control">
                    <option value="1" ${asset.status == 1 ? 'selected' : ''}>在用</option>
                    <option value="2" ${asset.status == 2 ? 'selected' : ''}>闲置</option>
                    <option value="3" ${asset.status == 3 ? 'selected' : ''}>维修</option>
                    <option value="4" ${asset.status == 4 ? 'selected' : ''}>报废</option>
                    <option value="5" ${asset.status == 5 ? 'selected' : ''}>借出</option>
                </select>
            </div>
            <div class="form-group" style="grid-column: span 2;">
                <label>备注</label>
                <textarea name="remark" class="form-control">${asset.remark}</textarea>
            </div>
        </div>

        <div style="text-align:center;margin-top:20px;">
            <button type="submit" class="btn btn-primary" style="padding:12px 40px;">✅ 保存修改</button>
            <a href="${pageContext.request.contextPath}/do?module=asset&action=list" class="btn btn-outline" style="padding:12px 40px;">取消</a>
        </div>
    </form>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
