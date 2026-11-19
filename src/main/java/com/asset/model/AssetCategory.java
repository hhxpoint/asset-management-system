package com.asset.model;

import java.io.Serializable;
import java.util.Date;

/**
 * 资产分类实体类
 * 对应数据库 asset_category 表
 */
public class AssetCategory implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String name;
    private String description;
    private Integer parentId;
    private Date createTime;
    private Integer status;

    public AssetCategory() {}

    public AssetCategory(String name, String description, Integer parentId) {
        this.name = name;
        this.description = description;
        this.parentId = parentId;
        this.status = 1;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getParentId() { return parentId; }
    public void setParentId(Integer parentId) { this.parentId = parentId; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
}
