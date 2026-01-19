package com.example.dormitory.controller.admin;

import com.example.dormitory.common.ResponseResult;
import com.example.dormitory.entity.Student;
import com.example.dormitory.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/getUserList")
    public ResponseResult getUserList() {
        List<Student> students = studentRepository.findAll();
        
        // 转换为前端需要的数据格式
        List<Map<String, Object>> userList = new ArrayList<>();
        for (Student student : students) {
            Map<String, Object> userMap = new HashMap<>();
            userMap.put("id", student.getId());
            userMap.put("userAccount", student.getUserAccount());
            userMap.put("userName", student.getName());
            userMap.put("sex", student.getSex());
            userMap.put("className", student.getClassName());
            userMap.put("collegeName", student.getCollegeName());
            userMap.put("dormitoryName", null); // 当前无宿舍信息，返回null
            userList.add(userMap);
        }
        
        return ResponseResult.success(userList);
    }
}