package com.asset.servlet;

import com.asset.dao.AssetDao;
import com.asset.dao.AssetRecordDao;
import com.asset.dao.AssetCategoryDao;
import com.asset.model.Asset;
import com.asset.model.AssetRecord;
import com.asset.model.AssetCategory;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 资产管理Servlet
 * 处理资产的增删改查、搜索、图片上传等操作
 */
public class AssetServlet {
    private AssetDao assetDao = new AssetDao();
    private AssetRecordDao recordDao = new AssetRecordDao();
    private AssetCategoryDao categoryDao = new AssetCategoryDao();

    /**
     * 资产列表（支持搜索）
     */
    public void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String assetCode = request.getParameter("assetCode");
        String name = request.getParameter("name");
        String categoryIdStr = request.getParameter("categoryId");
        String statusStr = request.getParameter("status");
        String department = request.getParameter("department");

        Integer categoryId = (categoryIdStr != null && !categoryIdStr.isEmpty()) ? Integer.parseInt(categoryIdStr) : null;
        Integer status = (statusStr != null && !statusStr.isEmpty()) ? Integer.parseInt(statusStr) : null;

        List<Asset> assetList = assetDao.search(assetCode, name, categoryId, status, department);
        List<AssetCategory> categoryList = categoryDao.findAll();

        request.setAttribute("assetList", assetList);
        request.setAttribute("categoryList", categoryList);
        request.setAttribute("searchAssetCode", assetCode);
        request.setAttribute("searchName", name);
        request.setAttribute("searchCategoryId", categoryIdStr);
        request.setAttribute("searchStatus", statusStr);
        request.setAttribute("searchDepartment", department);
        request.getRequestDispatcher("/WEB-INF/jsp/asset/list.jsp").forward(request, response);
    }

    /**
     * 跳转到添加资产页面
     */
    public void add(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<AssetCategory> categoryList = categoryDao.findAll();
        request.setAttribute("categoryList", categoryList);
        request.setAttribute("assetCode", assetDao.generateAssetCode());
        request.getRequestDispatcher("/WEB-INF/jsp/asset/add.jsp").forward(request, response);
    }

    /**
     * 执行添加资产（支持文件上传）
     */
    public void doAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 处理文件上传
        String imagePath = null;
        try {
            Part filePart = request.getPart("imageFile");
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = UUID.randomUUID().toString() + getExtension(filePart.getSubmittedFileName());
                String uploadPath = request.getServletContext().getRealPath("/upload");
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdirs();
                filePart.write(uploadPath + File.separator + fileName);
                imagePath = "/upload/" + fileName;
            }
        } catch (Exception e) {
            // 文件上传失败不影响资产添加
            e.printStackTrace();
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        HttpSession session = request.getSession();

        Asset asset = new Asset();
        asset.setAssetCode(request.getParameter("assetCode"));
        asset.setName(request.getParameter("name"));
        asset.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
        asset.setSpecification(request.getParameter("specification"));
        try {
            String purchaseDate = request.getParameter("purchaseDate");
            if (purchaseDate != null && !purchaseDate.isEmpty()) {
                asset.setPurchaseDate(sdf.parse(purchaseDate));
            }
        } catch (Exception e) { e.printStackTrace(); }
        asset.setPurchasePrice(new BigDecimal(request.getParameter("purchasePrice")));
        asset.setCurrentValue(new BigDecimal(request.getParameter("currentValue")));
        asset.setDepreciationRate(new BigDecimal(request.getParameter("depreciationRate")));
        asset.setLocation(request.getParameter("location"));
        asset.setDepartment(request.getParameter("department"));
        asset.setResponsiblePerson(request.getParameter("responsiblePerson"));
        asset.setSupplier(request.getParameter("supplier"));
        try {
            String warrantyDate = request.getParameter("warrantyDate");
            if (warrantyDate != null && !warrantyDate.isEmpty()) {
                asset.setWarrantyDate(sdf.parse(warrantyDate));
            }
        } catch (Exception e) { e.printStackTrace(); }
        asset.setImagePath(imagePath);
        asset.setStatus(Integer.parseInt(request.getParameter("status")));
        asset.setRemark(request.getParameter("remark"));
        asset.setCreateBy((Integer) session.getAttribute("userId"));

        int id = assetDao.insert(asset);
        if (id > 0) {
            // 记录入库操作
            AssetRecord record = new AssetRecord();
            record.setAssetId(id);
            record.setOperationType("入库");
            record.setOperatorId((Integer) session.getAttribute("userId"));
            record.setRemark("新增资产入库");
            recordDao.insert(record);

            response.sendRedirect(request.getContextPath() + "/do?module=asset&action=list&msg=addSuccess");
        } else {
            request.setAttribute("error", "添加资产失败");
            add(request, response);
        }
    }

    /**
     * 查看资产详情
     */
    public void view(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Asset asset = assetDao.findById(id);
        List<AssetRecord> recordList = recordDao.findByAssetId(id);
        request.setAttribute("asset", asset);
        request.setAttribute("recordList", recordList);
        request.getRequestDispatcher("/WEB-INF/jsp/asset/view.jsp").forward(request, response);
    }

    /**
     * 跳转到编辑资产页面
     */
    public void edit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Asset asset = assetDao.findById(id);
        List<AssetCategory> categoryList = categoryDao.findAll();
        request.setAttribute("asset", asset);
        request.setAttribute("categoryList", categoryList);
        request.getRequestDispatcher("/WEB-INF/jsp/asset/edit.jsp").forward(request, response);
    }

    /**
     * 执行更新资产
     */
    public void doEdit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        Asset asset = assetDao.findById(id);
        if (asset != null) {
            asset.setName(request.getParameter("name"));
            asset.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
            asset.setSpecification(request.getParameter("specification"));
            try {
                String purchaseDate = request.getParameter("purchaseDate");
                if (purchaseDate != null && !purchaseDate.isEmpty()) {
                    asset.setPurchaseDate(sdf.parse(purchaseDate));
                }
            } catch (Exception e) { e.printStackTrace(); }
            asset.setPurchasePrice(new BigDecimal(request.getParameter("purchasePrice")));
            asset.setCurrentValue(new BigDecimal(request.getParameter("currentValue")));
            asset.setDepreciationRate(new BigDecimal(request.getParameter("depreciationRate")));
            asset.setLocation(request.getParameter("location"));
            asset.setDepartment(request.getParameter("department"));
            asset.setResponsiblePerson(request.getParameter("responsiblePerson"));
            asset.setSupplier(request.getParameter("supplier"));
            try {
                String warrantyDate = request.getParameter("warrantyDate");
                if (warrantyDate != null && !warrantyDate.isEmpty()) {
                    asset.setWarrantyDate(sdf.parse(warrantyDate));
                }
            } catch (Exception e) { e.printStackTrace(); }
            asset.setStatus(Integer.parseInt(request.getParameter("status")));
            asset.setRemark(request.getParameter("remark"));
            assetDao.update(asset);
        }
        response.sendRedirect(request.getContextPath() + "/do?module=asset&action=list&msg=editSuccess");
    }

    /**
     * 删除资产
     */
    public void delete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        assetDao.delete(id);
        response.sendRedirect(request.getContextPath() + "/do?module=asset&action=list&msg=deleteSuccess");
    }

    /**
     * 资产领用
     */
    public void claim(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        HttpSession session = request.getSession();

        Asset asset = assetDao.findById(id);
        if (asset != null) {
            String newLocation = request.getParameter("newLocation");
            String newDepartment = request.getParameter("newDepartment");

            AssetRecord record = new AssetRecord();
            record.setAssetId(id);
            record.setOperationType("领用");
            record.setOperatorId((Integer) session.getAttribute("userId"));
            record.setFromLocation(asset.getLocation());
            record.setToLocation(newLocation);
            record.setFromDepartment(asset.getDepartment());
            record.setToDepartment(newDepartment);
            record.setRemark(request.getParameter("remark"));
            recordDao.insert(record);

            asset.setLocation(newLocation);
            asset.setDepartment(newDepartment);
            asset.setStatus(1);
            assetDao.update(asset);
        }
        response.sendRedirect(request.getContextPath() + "/do?module=asset&action=view&id=" + id);
    }

    /**
     * 资产归还
     */
    public void returnAsset(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        HttpSession session = request.getSession();

        Asset asset = assetDao.findById(id);
        if (asset != null) {
            AssetRecord record = new AssetRecord();
            record.setAssetId(id);
            record.setOperationType("归还");
            record.setOperatorId((Integer) session.getAttribute("userId"));
            record.setFromLocation(asset.getLocation());
            record.setToLocation(request.getParameter("toLocation"));
            record.setRemark(request.getParameter("remark"));
            recordDao.insert(record);

            asset.setLocation(request.getParameter("toLocation"));
            asset.setStatus(2); // 闲置
            assetDao.update(asset);
        }
        response.sendRedirect(request.getContextPath() + "/do?module=asset&action=view&id=" + id);
    }

    /**
     * 资产调拨
     */
    public void transfer(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        HttpSession session = request.getSession();

        Asset asset = assetDao.findById(id);
        if (asset != null) {
            String toLocation = request.getParameter("toLocation");
            String toDepartment = request.getParameter("toDepartment");

            AssetRecord record = new AssetRecord();
            record.setAssetId(id);
            record.setOperationType("调拨");
            record.setOperatorId((Integer) session.getAttribute("userId"));
            record.setFromLocation(asset.getLocation());
            record.setToLocation(toLocation);
            record.setFromDepartment(asset.getDepartment());
            record.setToDepartment(toDepartment);
            record.setRemark(request.getParameter("remark"));
            recordDao.insert(record);

            asset.setLocation(toLocation);
            asset.setDepartment(toDepartment);
            assetDao.update(asset);
        }
        response.sendRedirect(request.getContextPath() + "/do?module=asset&action=view&id=" + id);
    }

    /**
     * 资产报废
     */
    public void scrap(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        HttpSession session = request.getSession();

        Asset asset = assetDao.findById(id);
        if (asset != null) {
            AssetRecord record = new AssetRecord();
            record.setAssetId(id);
            record.setOperationType("报废");
            record.setOperatorId((Integer) session.getAttribute("userId"));
            record.setRemark(request.getParameter("remark"));
            recordDao.insert(record);

            asset.setStatus(4);
            asset.setCurrentValue(BigDecimal.ZERO);
            assetDao.update(asset);
        }
        response.sendRedirect(request.getContextPath() + "/do?module=asset&action=list");
    }

    private String getExtension(String fileName) {
        if (fileName == null) return "";
        int dot = fileName.lastIndexOf('.');
        return dot >= 0 ? fileName.substring(dot) : "";
    }
}
