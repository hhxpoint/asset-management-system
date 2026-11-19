package com.asset.dao;

import com.asset.model.AssetRecord;
import com.asset.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 资产操作记录数据访问层
 */
public class AssetRecordDao {

    /**
     * 查询所有记录（关联资产和操作人信息）
     */
    public List<AssetRecord> findAll() {
        String sql = "SELECT r.*, a.name AS asset_name, a.asset_code, u.real_name AS operator_name " +
                     "FROM asset_record r " +
                     "LEFT JOIN asset a ON r.asset_id = a.id " +
                     "LEFT JOIN user u ON r.operator_id = u.id " +
                     "ORDER BY r.operate_time DESC";
        return executeQuery(sql);
    }

    /**
     * 分页查询
     */
    public List<AssetRecord> findByPage(int pageNum, int pageSize) {
        String sql = "SELECT r.*, a.name AS asset_name, a.asset_code, u.real_name AS operator_name " +
                     "FROM asset_record r " +
                     "LEFT JOIN asset a ON r.asset_id = a.id " +
                     "LEFT JOIN user u ON r.operator_id = u.id " +
                     "ORDER BY r.operate_time DESC LIMIT ?, ?";
        List<AssetRecord> list = new ArrayList<>();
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
                list.add(mapRowToRecord(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 根据资产ID查询操作记录
     */
    public List<AssetRecord> findByAssetId(int assetId) {
        String sql = "SELECT r.*, a.name AS asset_name, a.asset_code, u.real_name AS operator_name " +
                     "FROM asset_record r " +
                     "LEFT JOIN asset a ON r.asset_id = a.id " +
                     "LEFT JOIN user u ON r.operator_id = u.id " +
                     "WHERE r.asset_id = ? ORDER BY r.operate_time DESC";
        List<AssetRecord> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, assetId);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRowToRecord(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 条件查询
     */
    public List<AssetRecord> search(String assetCode, String operationType, Integer operatorId) {
        StringBuilder sql = new StringBuilder(
            "SELECT r.*, a.name AS asset_name, a.asset_code, u.real_name AS operator_name " +
            "FROM asset_record r " +
            "LEFT JOIN asset a ON r.asset_id = a.id " +
            "LEFT JOIN user u ON r.operator_id = u.id WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (assetCode != null && !assetCode.trim().isEmpty()) {
            sql.append(" AND a.asset_code LIKE ?");
            params.add("%" + assetCode.trim() + "%");
        }
        if (operationType != null && !operationType.trim().isEmpty()) {
            sql.append(" AND r.operation_type = ?");
            params.add(operationType.trim());
        }
        if (operatorId != null && operatorId > 0) {
            sql.append(" AND r.operator_id = ?");
            params.add(operatorId);
        }
        sql.append(" ORDER BY r.operate_time DESC");

        List<AssetRecord> list = new ArrayList<>();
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
                list.add(mapRowToRecord(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    /**
     * 查询记录总数
     */
    public int getTotalCount() {
        String sql = "SELECT COUNT(*) FROM asset_record";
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
     * 添加操作记录
     */
    public int insert(AssetRecord record) {
        String sql = "INSERT INTO asset_record (asset_id, operation_type, operator_id, from_location, " +
                     "to_location, from_department, to_department, remark) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, record.getAssetId());
            ps.setString(2, record.getOperationType());
            ps.setInt(3, record.getOperatorId());
            ps.setString(4, record.getFromLocation());
            ps.setString(5, record.getToLocation());
            ps.setString(6, record.getFromDepartment());
            ps.setString(7, record.getToDepartment());
            ps.setString(8, record.getRemark());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, ps, conn);
        }
        return 0;
    }

    private List<AssetRecord> executeQuery(String sql) {
        List<AssetRecord> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRowToRecord(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    private AssetRecord mapRowToRecord(ResultSet rs) throws SQLException {
        AssetRecord r = new AssetRecord();
        r.setId(rs.getInt("id"));
        r.setAssetId(rs.getInt("asset_id"));
        try { r.setAssetName(rs.getString("asset_name")); } catch (SQLException ignored) {}
        try { r.setAssetCode(rs.getString("asset_code")); } catch (SQLException ignored) {}
        r.setOperationType(rs.getString("operation_type"));
        r.setOperatorId(rs.getInt("operator_id"));
        try { r.setOperatorName(rs.getString("operator_name")); } catch (SQLException ignored) {}
        r.setOperateTime(rs.getTimestamp("operate_time"));
        r.setFromLocation(rs.getString("from_location"));
        r.setToLocation(rs.getString("to_location"));
        r.setFromDepartment(rs.getString("from_department"));
        r.setToDepartment(rs.getString("to_department"));
        r.setRemark(rs.getString("remark"));
        return r;
    }
}
