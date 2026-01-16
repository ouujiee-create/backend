package com.example.dormitory.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "admin")
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 管理员唯一标识
    private String userAccount; // 登录账号
    private String userPassword; // 密码（加密存储）
    private String initialPassword; // 初始密码
    private String userRole; // 权限标识
    private String name; // 管理员姓名
    private Integer sex; // 性别(0=女,1=男)
    private Date createTime; // 创建时间
    private Date updateTime; // 更新时间
    private Integer isDelete; // 逻辑删除标识(0=正常,1=已删除)

    // 无参构造函数
    public Admin() {
    }

    // 有参构造函数
    public Admin(Long id, String userAccount, String userPassword, String initialPassword, String userRole, String name, Integer sex, Date createTime, Date updateTime, Integer isDelete) {
        this.id = id;
        this.userAccount = userAccount;
        this.userPassword = userPassword;
        this.initialPassword = initialPassword;
        this.userRole = userRole;
        this.name = name;
        this.sex = sex;
        this.createTime = createTime;
        this.updateTime = updateTime;
        this.isDelete = isDelete;
    }

    // getter和setter方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserAccount() {
        return userAccount;
    }

    public void setUserAccount(String userAccount) {
        this.userAccount = userAccount;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getInitialPassword() {
        return initialPassword;
    }

    public void setInitialPassword(String initialPassword) {
        this.initialPassword = initialPassword;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSex() {
        return sex;
    }

    public void setSex(Integer sex) {
        this.sex = sex;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public Integer getIsDelete() {
        return isDelete;
    }

    public void setIsDelete(Integer isDelete) {
        this.isDelete = isDelete;
    }
}