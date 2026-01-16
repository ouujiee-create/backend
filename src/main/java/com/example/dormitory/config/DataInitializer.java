package com.example.dormitory.config;

import com.example.dormitory.entity.Admin;
import com.example.dormitory.entity.Student;
import com.example.dormitory.repository.AdminRepository;
import com.example.dormitory.repository.StudentRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AdminRepository adminRepository;

    @PostConstruct
    public void initData() {
        // 初始化学生数据
        if (studentRepository.findByUserAccount("2022001") == null) {
            Student student = new Student();
            student.setUserAccount("2022001");
            student.setInitialPassword("123456");
            student.setUserRole("student");
            student.setName("张三");
            student.setSex(1);
            student.setTel("13800138001");
            student.setClassName("计算机2201");
            student.setCollegeName("信息工程学院");
            student.setIsDelete(0);
            studentRepository.save(student);
            System.out.println("初始化学生数据成功: 2022001");
        }

        // 初始化管理员数据
        if (adminRepository.findByUserAccount("admin") == null) {
            Admin admin = new Admin();
            admin.setUserAccount("admin");
            admin.setInitialPassword("123456");
            admin.setUserRole("admin");
            admin.setName("系统管理员");
            admin.setSex(1);
            admin.setIsDelete(0);
            adminRepository.save(admin);
            System.out.println("初始化管理员数据成功: admin");
        }
    }
}