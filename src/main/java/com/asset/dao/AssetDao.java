package com.asset.dao;

import com.asset.model.Asset;
import com.asset.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 资产数据访问层
 * 使用JDBC实现资产CRUD及高级查询
 */
public class AssetDao {

    /**
     * 生成资产编号: ZC-年份-四位序号
     */
    public String generateAssetCode() {
        String sql = "SELECT asset_code FROM asset ORDER BY id DESC LIMIT 1";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                String lastCode = rs.getString("asset_code");
                if (lastCode != null && lastCode.length() >= 13) {
                    int num = Integer.parseInt(lastCode.substring(lastCode.length() - 4));
                    return String.format("ZC-%d-%04d", java.time.Year.now().getValue(), num + 1);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return String.format("ZC-%d-0001", java.time.Year.now().getValue());
    }

    /**
     * 查询所有资产（关联分类名称）
     */
    public List<Asset> findAll() {
        String sql = "SELECT a.*, c.name AS category_name FROM asset a " +
                     "LEFT JOIN asset_category c ON a.category_id = c.id " +
                     "ORDER BY a.create_time DESC";
        return executeQuery(sql);
    }

    /**
     * 分页查询资产
     */
    public List<Asset> findByPage(int pageNum, int pageSize) {
        String sql = "SELECT a.*, c.name AS category_name FROM asset a " +
                     "LEFT JOIN asset_category c ON a.category_id = c.id " +
                     "ORDER BY a.create_time DESC LIMIT ?, ?";
        List<Asset> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, (pageNum - 1) * pageSize);
            ps.setInt(2, pageSize);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRowToAsset(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 条件查询（支持名称、编号、分类、状态、部门）
     */
    public List<Asset> search(String assetCode, String name, Integer categoryId, Integer status, String department) {
        StringBuilder sql = new StringBuilder(
            "SELECT a.*, c.name AS category_name FROM asset a " +
            "LEFT JOIN asset_category c ON a.category_id = c.id WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (assetCode != null && !assetCode.trim().isEmpty()) {
            sql.append(" AND a.asset_code LIKE ?");
            params.add("%" + assetCode.trim() + "%");
        }
        if (name != null && !name.trim().isEmpty()) {
            sql.append(" AND a.name LIKE ?");
            params.add("%" + name.trim() + "%");
        }
        if (categoryId != null && categoryId > 0) {
            sql.append(" AND a.category_id = ?");
            params.add(categoryId);
        }
        if (status != null && status > 0) {
            sql.append(" AND a.status = ?");
            params.add(status);
        }
        if (department != null && !department.trim().isEmpty()) {
            sql.append(" AND a.department LIKE ?");
            params.add("%" + department.trim() + "%");
        }
        sql.append(" ORDER BY a.create_time DESC");

        List<Asset> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRowToAsset(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 查询资产总数
     */
    public int getTotalCount() {
        String sql = "SELECT COUNT(*) FROM asset";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return 0;
    }

    /**
     * 根据ID查询资产
     */
    public Asset findById(int id) {
        String sql = "SELECT a.*, c.name AS category_name FROM asset a " +
                     "LEFT JOIN asset_category c ON a.category_id = c.id WHERE a.id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) return mapRowToAsset(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return null;
    }

    /**
     * 添加资产
     */
    public int insert(Asset asset) {
        String sql = "INSERT INTO asset (asset_code, name, category_id, specification, purchase_date, " +
                     "purchase_price, current_value, depreciation_rate, location, department, " +
                     "responsible_person, supplier, warranty_date, image_path, status, remark, create_by) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, asset.getAssetCode());
            ps.setString(2, asset.getName());
            ps.setInt(3, asset.getCategoryId());
            ps.setString(4, asset.getSpecification());
            ps.setDate(5, asset.getPurchaseDate() != null ? new java.sql.Date(asset.getPurchaseDate().getTime()) : null);
            ps.setBigDecimal(6, asset.getPurchasePrice());
            ps.setBigDecimal(7, asset.getCurrentValue());
            ps.setBigDecimal(8, asset.getDepreciationRate());
            ps.setString(9, asset.getLocation());
            ps.setString(10, asset.getDepartment());
            ps.setString(11, asset.getResponsiblePerson());
            ps.setString(12, asset.getSupplier());
            ps.setDate(13, asset.getWarrantyDate() != null ? new java.sql.Date(asset.getWarrantyDate().getTime()) : null);
            ps.setString(14, asset.getImagePath());
            ps.setInt(15, asset.getStatus() != null ? asset.getStatus() : 1);
            ps.setString(16, asset.getRemark());
            ps.setInt(17, asset.getCreateBy());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) return keys.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, ps, conn);
        }
        return -1;
    }

    /**
     * 更新资产
     */
    public int update(Asset asset) {
        String sql = "UPDATE asset SET name=?, category_id=?, specification=?, purchase_date=?, " +
                     "purchase_price=?, current_value=?, depreciation_rate=?, location=?, department=?, " +
                     "responsible_person=?, supplier=?, warranty_date=?, status=?, remark=? WHERE id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, asset.getName());
            ps.setInt(2, asset.getCategoryId());
            ps.setString(3, asset.getSpecification());
            ps.setDate(4, asset.getPurchaseDate() != null ? new java.sql.Date(asset.getPurchaseDate().getTime()) : null);
            ps.setBigDecimal(5, asset.getPurchasePrice());
            ps.setBigDecimal(6, asset.getCurrentValue());
            ps.setBigDecimal(7, asset.getDepreciationRate());
            ps.setString(8, asset.getLocation());
            ps.setString(9, asset.getDepartment());
            ps.setString(10, asset.getResponsiblePerson());
            ps.setString(11, asset.getSupplier());
            ps.setDate(12, asset.getWarrantyDate() != null ? new java.sql.Date(asset.getWarrantyDate().getTime()) : null);
            ps.setInt(13, asset.getStatus() != null ? asset.getStatus() : 1);
            ps.setString(14, asset.getRemark());
            ps.setInt(15, asset.getId());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, ps, conn);
        }
        return 0;
    }

    /**
     * 删除资产
     */
    public int delete(int id) {
        // 先删除关联的操作记录
        String sql1 = "DELETE FROM asset_record WHERE asset_id = ?";
        String sql2 = "DELETE FROM asset WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps1 = null;
        PreparedStatement ps2 = null;
        try {
            conn = DBUtil.getConnection();
            conn.setAutoCommit(false);
            ps1 = conn.prepareStatement(sql1);
            ps1.setInt(1, id);
            ps1.executeUpdate();
            ps2 = conn.prepareStatement(sql2);
            ps2.setInt(1, id);
            int rows = ps2.executeUpdate();
            conn.commit();
            return rows;
        } catch (SQLException e) {
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
        } finally {
            DBUtil.close(null, ps1, null);
            DBUtil.close(null, ps2, conn);
        }
        return 0;
    }

    /**
     * 按分类统计资产数量
     */
    public List<Object[]> countByCategory() {
        String sql = "SELECT c.name, COUNT(a.id) AS cnt FROM asset a " +
                     "RIGHT JOIN asset_category c ON a.category_id = c.id " +
                     "WHERE c.parent_id = 0 GROUP BY c.id, c.name ORDER BY cnt DESC";
        List<Object[]> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Object[]{rs.getString("name"), rs.getInt("cnt")});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 按状态统计资产数量
     */
    public List<Object[]> countByStatus() {
        String sql = "SELECT status, COUNT(*) AS cnt FROM asset GROUP BY status";
        List<Object[]> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                int s = rs.getInt("status");
                String statusText;
                switch (s) {
                    case 1: statusText = "在用"; break;
                    case 2: statusText = "闲置"; break;
                    case 3: statusText = "维修"; break;
                    case 4: statusText = "报废"; break;
                    case 5: statusText = "借出"; break;
                    default: statusText = "未知";
                }
                list.add(new Object[]{statusText, rs.getInt("cnt")});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 统计资产总价值
     */
    public double getTotalValue() {
        String sql = "SELECT SUM(current_value) FROM asset WHERE status != 4";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return 0;
    }

    /**
     * 统计资产总数
     */
    public int getAssetCount() {
        String sql = "SELECT COUNT(*) FROM asset";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return 0;
    }

    private List<Asset> executeQuery(String sql) {
        List<Asset> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRowToAsset(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    private Asset mapRowToAsset(ResultSet rs) throws SQLException {
        Asset asset = new Asset();
        asset.setId(rs.getInt("id"));
        asset.setAssetCode(rs.getString("asset_code"));
        asset.setName(rs.getString("name"));
        asset.setCategoryId(rs.getInt("category_id"));
        try { asset.setCategoryName(rs.getString("category_name")); } catch (SQLException ignored) {}
        asset.setSpecification(rs.getString("specification"));
        asset.setPurchaseDate(rs.getDate("purchase_date"));
        asset.setPurchasePrice(rs.getBigDecimal("purchase_price"));
        asset.setCurrentValue(rs.getBigDecimal("current_value"));
        asset.setDepreciationRate(rs.getBigDecimal("depreciation_rate"));
        asset.setLocation(rs.getString("location"));
        asset.setDepartment(rs.getString("department"));
        asset.setResponsiblePerson(rs.getString("responsible_person"));
        asset.setSupplier(rs.getString("supplier"));
        asset.setWarrantyDate(rs.getDate("warranty_date"));
        asset.setImagePath(rs.getString("image_path"));
        asset.setStatus(rs.getInt("status"));
        asset.setRemark(rs.getString("remark"));
        asset.setCreateTime(rs.getTimestamp("create_time"));
        asset.setUpdateTime(rs.getTimestamp("update_time"));
        asset.setCreateBy(rs.getInt("create_by"));
        return asset;
    }
}
