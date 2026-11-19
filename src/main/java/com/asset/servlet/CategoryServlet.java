package com.asset.servlet;

import com.asset.dao.AssetCategoryDao;
import com.asset.model.AssetCategory;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 资产分类管理Servlet
 */
public class CategoryServlet {
    private AssetCategoryDao categoryDao = new AssetCategoryDao();

    /**
     * 分类列表
     */
    public void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<AssetCategory> categoryList = categoryDao.findAll();
        List<AssetCategory> topList = categoryDao.findTopLevel();
        request.setAttribute("categoryList", categoryList);
        request.setAttribute("topList", topList);
        request.getRequestDispatcher("/WEB-INF/jsp/category/list.jsp").forward(request, response);
    }

    /**
     * 跳转到添加分类页面
     */
    public void add(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<AssetCategory> topList = categoryDao.findTopLevel();
        request.setAttribute("topList", topList);
        request.getRequestDispatcher("/WEB-INF/jsp/category/add.jsp").forward(request, response);
    }

    /**
     * 执行添加分类
     */
    public void doAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String parentIdStr = request.getParameter("parentId");
        int parentId = (parentIdStr != null && !parentIdStr.isEmpty()) ? Integer.parseInt(parentIdStr) :0;

        AssetCategory category = new AssetCategory(name, description, parentId);
        categoryDao.insert(category);
        response.sendRedirect(request.getContextPath() + "/do?module=category&action=list&msg=addSuccess");
    }

    /**
     * 跳转到编辑分类页面
     */
    public void edit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        AssetCategory category = categoryDao.findById(id);
        List<AssetCategory> topList = categoryDao.findTopLevel();
        request.setAttribute("category", category);
        request.setAttribute("topList", topList);
        request.getRequestDispatcher("/WEB-INF/jsp/category/edit.jsp").forward(request, response);
    }

    /**
     * 执行更新分类
     */
    public void doEdit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String parentIdStr = request.getParameter("parentId");
        int parentId = (parentIdStr != null && !parentIdStr.isEmpty()) ? Integer.parseInt(parentIdStr) :0;

        AssetCategory category = categoryDao.findById(id);
        if (category != null) {
            category.setName(name);
            category.setDescription(description);
            category.setParentId(parentId);
            categoryDao.update(category);
        }
        response.sendRedirect(request.getContextPath() + "/do?module=category&action=list&msg=editSuccess");
    }

    /**
     * 删除分类
     */
    public void delete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        categoryDao.delete(id);
        response.sendRedirect(request.getContextPath() + "/do?module=category&action=list&msg=deleteSuccess");
    }
}
