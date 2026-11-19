<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp">
    <jsp:param name="title" value="新增资产"/>
    <jsp:param name="active" value="asset"/>
</jsp:include>

<div class="card">
    <div class="card-header">
        <h4>➕ 新增固定资产</h4>
        <a href="${pageContext.request.contextPath}/do?module=asset&action=list" class="btn btn-outline">← 返回列表</a>
    </div>

    <% if (request.getAttribute("error") != null) { %>
    <div class="alert alert-error">❌ ${error}</div>
    <% } %>

    <form action="${pageContext.request.contextPath}/do" method="post" enctype="multipart/form-data">
        <input type="hidden" name="module" value="asset">
        <input type="hidden" name="action" value="doAdd">

        <div style="display:grid;grid-template-columns:1fr 1fr;gap:16px;">
            <div class="form-group">
                <label>资产编号 <span class="required">*</span></label>
                <input type="text" name="assetCode" class="form-control" value="${assetCode}" readonly>
            </div>
            <div class="form-group">
                <label>资产名称 <span class="required">*</span></label>
                <input type="text" name="name" class="form-control" required placeholder="请输入资产名称">
            </div>
            <div class="form-group">
                <label>资产分类 <span class="required">*</span></label>
                <select name="categoryId" class="form-control" required>
                    <option value="">请选择分类</option>
                    <c:forEach items="${categoryList}" var="cat">
                        <option value="${cat.id}">${cat.name}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <label>规格型号</label>
                <input type="text" name="specification" class="form-control" placeholder="请输入规格型号">
            </div>
            <div class="form-group">
                <label>购入日期</label>
                <input type="date" name="purchaseDate" class="form-control">
            </div>
            <div class="form-group">
                <label>购入价格 <span class="required">*</span></label>
                <input type="number" name="purchasePrice" class="form-control" step="0.01" min="0" required placeholder="0.00">
            </div>
            <div class="form-group">
                <label>当前价值 <span class="required">*</span></label>
                <input type="number" name="currentValue" class="form-control" step="0.01" min="0" required placeholder="0.00">
            </div>
            <div class="form-group">
                <label>折旧率(%)</label>
                <input type="number" name="depreciationRate" class="form-control" step="0.01" min="0" max="100" value="10">
            </div>
            <div class="form-group">
                <label>存放位置</label>
                <input type="text" name="location" class="form-control" placeholder="如: A栋301室">
            </div>
            <div class="form-group">
                <label>使用部门</label>
                <input type="text" name="department" class="form-control" placeholder="如: 技术部">
            </div>
            <div class="form-group">
                <label>负责人</label>
                <input type="text" name="responsiblePerson" class="form-control" placeholder="请输入负责人姓名">
            </div>
            <div class="form-group">
                <label>供应商</label>
                <input type="text" name="supplier" class="form-control" placeholder="请输入供应商">
            </div>
            <div class="form-group">
                <label>质保到期日</label>
                <input type="date" name="warrantyDate" class="form-control">
            </div>
            <div class="form-group">
                <label>状态</label>
                <select name="status" class="form-control">
                    <option value="1">在用</option>
                    <option value="2">闲置</option>
                    <option value="3">维修</option>
                </select>
            </div>
            <div class="form-group" style="grid-column: span 2;">
                <label>资产图片</label>
                <input type="file" name="imageFile" class="form-control" accept="image/*">
            </div>
            <div class="form-group" style="grid-column: span 2;">
                <label>备注</label>
                <textarea name="remark" class="form-control" placeholder="请输入备注信息"></textarea>
            </div>
        </div>

        <div style="text-align:center;margin-top:20px;">
            <button type="submit" class="btn btn-primary" style="padding:12px 40px;">✅ 确认添加</button>
            <a href="${pageContext.request.contextPath}/do?module=asset&action=list" class="btn btn-outline" style="padding:12px 40px;">取消</a>
        </div>
    </form>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"/>
