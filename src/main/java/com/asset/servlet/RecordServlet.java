package com.asset.servlet;

import com.asset.dao.AssetRecordDao;
import com.asset.model.AssetRecord;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 资产操作记录Servlet
 */
public class RecordServlet {
    private AssetRecordDao recordDao = new AssetRecordDao();

    /**
     * 记录列表（支持搜索）
     */
    public void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String assetCode = request.getParameter("assetCode");
        String operationType = request.getParameter("operationType");
        String operatorIdStr = request.getParameter("operatorId");

        Integer operatorId = null;
        if (operatorIdStr != null && !operatorIdStr.isEmpty()) {
            try { operatorId = Integer.parseInt(operatorIdStr); } catch (NumberFormatException ignored) {}
        }

        List<AssetRecord> recordList = recordDao.search(assetCode, operationType, operatorId);
        request.setAttribute("recordList", recordList);
        request.setAttribute("searchAssetCode", assetCode);
        request.setAttribute("searchOperationType", operationType);
        request.getRequestDispatcher("/WEB-INF/jsp/record/list.jsp").forward(request, response);
    }
}
