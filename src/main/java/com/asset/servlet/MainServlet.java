package com.asset.servlet;

import com.asset.dao.AssetDao;
import com.asset.dao.AssetCategoryDao;
import com.asset.dao.AssetRecordDao;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 主页Servlet - 处理首页仪表盘数据
 */
public class MainServlet {
    private AssetDao assetDao = new AssetDao();
    private AssetCategoryDao categoryDao = new AssetCategoryDao();
    private AssetRecordDao recordDao = new AssetRecordDao();

    /**
     * 首页仪表盘
     */
    public void index(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 统计数据
        int assetCount = assetDao.getAssetCount();
        double totalValue = assetDao.getTotalValue();
        List<Object[]> categoryStats = assetDao.countByCategory();
        List<Object[]> statusStats = assetDao.countByStatus();

        request.setAttribute("assetCount", assetCount);
        request.setAttribute("totalValue", totalValue);
        request.setAttribute("categoryStats", categoryStats);
        request.setAttribute("statusStats", statusStats);
        request.getRequestDispatcher("/WEB-INF/jsp/main/index.jsp").forward(request, response);
    }
}
