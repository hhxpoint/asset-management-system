package com.asset.model;

import java.io.Serializable;
import java.util.Date;

/**
 * 资产操作记录实体类
 * 对应数据库 asset_record 表
 */
public class AssetRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer assetId;
    private String assetName;       // 资产名称(关联查询)
    private String assetCode;       // 资产编号(关联查询)
    private String operationType;   // 入库/领用/归还/调拨/维修/报废/盘点
    private Integer operatorId;
    private String operatorName;    // 操作人姓名(关联查询)
    private Date operateTime;
    private String fromLocation;
    private String toLocation;
    private String fromDepartment;
    private String toDepartment;
    private String remark;

    public AssetRecord() {}

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getAssetId() { return assetId; }
    public void setAssetId(Integer assetId) { this.assetId = assetId; }

    public String getAssetName() { return assetName; }
    public void setAssetName(String assetName) { this.assetName = assetName; }

    public String getAssetCode() { return assetCode; }
    public void setAssetCode(String assetCode) { this.assetCode = assetCode; }

    public String getOperationType() { return operationType; }
    public void setOperationType(String operationType) { this.operationType = operationType; }

    public Integer getOperatorId() { return operatorId; }
    public void setOperatorId(Integer operatorId) { this.operatorId = operatorId; }

    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }

    public Date getOperateTime() { return operateTime; }
    public void setOperateTime(Date operateTime) { this.operateTime = operateTime; }

    public String getFromLocation() { return fromLocation; }
    public void setFromLocation(String fromLocation) { this.fromLocation = fromLocation; }

    public String getToLocation() { return toLocation; }
    public void setToLocation(String toLocation) { this.toLocation = toLocation; }

    public String getFromDepartment() { return fromDepartment; }
    public void setFromDepartment(String fromDepartment) { this.fromDepartment = fromDepartment; }

    public String getToDepartment() { return toDepartment; }
    public void setToDepartment(String toDepartment) { this.toDepartment = toDepartment; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}
