package com.example.dormitory.controller.base;

import com.example.dormitory.common.ResponseResult;
import com.example.dormitory.entity.Admin;
import com.example.dormitory.entity.Student;
import com.example.dormitory.repository.AdminRepository;
import com.example.dormitory.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/base")
public class LoginController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AdminRepository adminRepository;

    @PostMapping("/login")
    public ResponseResult<Map<String, Object>> login(@RequestParam("account") String account, @RequestParam("password") String password) {
        // 先从学生表查询
        Student student = studentRepository.findByUserAccount(account);
        // 学生不存在则从管理员表查询
        if (student == null) {
            Admin admin = adminRepository.findByUserAccount(account);
            if (admin == null) {
                return ResponseResult.error(404, "用户不存在");
            }
            // 检查管理员密码
            String storedPassword = admin.getUserPassword();
            if (storedPassword == null) {
                storedPassword = admin.getInitialPassword();
            }
            if (!storedPassword.equals(password)) {
                return ResponseResult.error(401, "密码错误");
            }
            // 检查管理员是否被删除
            if (admin.getIsDelete() != null && admin.getIsDelete() == 1) {
                return ResponseResult.error(403, "用户已被删除");
            }
            // 登录成功，返回管理员信息
            Map<String, Object> result = new HashMap<>();
            result.put("id", admin.getId());
            result.put("userAccount", admin.getUserAccount());
            result.put("userRole", admin.getUserRole());
            result.put("name", admin.getName());
            result.put("sex", admin.getSex());
            return ResponseResult.success("登录成功", result);
        } else {
            // 检查学生密码
            String storedPassword = student.getUserPassword();
            if (storedPassword == null) {
                storedPassword = student.getInitialPassword();
            }
            if (!storedPassword.equals(password)) {
                return ResponseResult.error(401, "密码错误");
            }
            // 检查学生是否被删除
            if (student.getIsDelete() != null && student.getIsDelete() == 1) {
                return ResponseResult.error(403, "用户已被删除");
            }
            // 登录成功，返回学生信息
            Map<String, Object> result = new HashMap<>();
            result.put("id", student.getId());
            result.put("userAccount", student.getUserAccount());
            result.put("userRole", student.getUserRole());
            result.put("name", student.getName());
            result.put("sex", student.getSex());
            result.put("tel", student.getTel());
            result.put("className", student.getClassName());
            result.put("collegeName", student.getCollegeName());
            return ResponseResult.success("登录成功", result);
        }
    }
}