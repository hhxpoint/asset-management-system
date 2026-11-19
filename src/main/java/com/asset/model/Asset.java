package com.asset.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 固定资产实体类
 * 对应数据库 asset 表
 */
public class Asset implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String assetCode;       // 资产编号
    private String name;            // 资产名称
    private Integer categoryId;     // 分类ID
    private String categoryName;    // 分类名称(关联查询)
    private String specification;   // 规格型号
    private Date purchaseDate;      // 购入日期
    private BigDecimal purchasePrice; // 购入价格
    private BigDecimal currentValue;  // 当前价值
    private BigDecimal depreciationRate; // 折旧率
    private String location;        // 存放位置
    private String department;      // 使用部门
    private String responsiblePerson; // 负责人
    private String supplier;        // 供应商
    private Date warrantyDate;      // 质保到期日
    private String imagePath;       // 资产图片路径
    private Integer status;         // 1-在用, 2-闲置, 3-维修, 4-报废, 5-借出
    private String remark;          // 备注
    private Date createTime;
    private Date updateTime;
    private Integer createBy;

    public Asset() {}

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getAssetCode() { return assetCode; }
    public void setAssetCode(String assetCode) { this.assetCode = assetCode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getSpecification() { return specification; }
    public void setSpecification(String specification) { this.specification = specification; }

    public Date getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(Date purchaseDate) { this.purchaseDate = purchaseDate; }

    public BigDecimal getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(BigDecimal purchasePrice) { this.purchasePrice = purchasePrice; }

    public BigDecimal getCurrentValue() { return currentValue; }
    public void setCurrentValue(BigDecimal currentValue) { this.currentValue = currentValue; }

    public BigDecimal getDepreciationRate() { return depreciationRate; }
    public void setDepreciationRate(BigDecimal depreciationRate) { this.depreciationRate = depreciationRate; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getResponsiblePerson() { return responsiblePerson; }
    public void setResponsiblePerson(String responsiblePerson) { this.responsiblePerson = responsiblePerson; }

    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }

    public Date getWarrantyDate() { return warrantyDate; }
    public void setWarrantyDate(Date warrantyDate) { this.warrantyDate = warrantyDate; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public String getStatusText() {
        if (status == null) return "未知";
        switch (status) {
            case 1: return "在用";
            case 2: return "闲置";
            case 3: return "维修";
            case 4: return "报废";
            case 5: return "借出";
            default: return "未知";
        }
    }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }

    public Integer getCreateBy() { return createBy; }
    public void setCreateBy(Integer createBy) { this.createBy = createBy; }
}
