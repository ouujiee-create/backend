package com.example.dormitory.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 学生唯一标识
    private String userAccount; // 登录账号(学号)
    private String userPassword; // 密码（加密存储）
    private String initialPassword; // 初始密码
    private String userRole; // 权限标识
    private String name; // 学生姓名
    private Integer sex; // 性别(0=女,1=男)
    private String tel; // 联系电话
    private String className; // 所属班级(仅学生)
    private String collegeName; // 所属学院(仅学生)
    private Date createTime; // 创建时间
    private Date updateTime; // 更新时间
    private Integer isDelete; // 逻辑删除标识(0=正常,1=已删除)

    // 无参构造函数
    public Student() {
    }

    // 有参构造函数
    public Student(Long id, String userAccount, String userPassword, String initialPassword, String userRole, String name, Integer sex, String tel, String className, String collegeName, Date createTime, Date updateTime, Integer isDelete) {
        this.id = id;
        this.userAccount = userAccount;
        this.userPassword = userPassword;
        this.initialPassword = initialPassword;
        this.userRole = userRole;
        this.name = name;
        this.sex = sex;
        this.tel = tel;
        this.className = className;
        this.collegeName = collegeName;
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

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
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