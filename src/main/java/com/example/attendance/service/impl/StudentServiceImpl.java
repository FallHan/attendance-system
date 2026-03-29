package com.example.attendance.service.impl;

import com.example.attendance.dao.StudentDao;
import com.example.attendance.entity.Student;
import com.example.attendance.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service  // 标记为 Service 组件，Spring 会管理它
public class StudentServiceImpl implements StudentService {

    @Autowired  // 自动注入 Dao 层对象
    private StudentDao studentDao;

    @Override
    public String createStudent(Student student) {
        // 业务校验：学号不能为空
        if (student.getStudentId() == null || student.getStudentId().trim().isEmpty()) {
            throw new RuntimeException("学号不能为空");
        }
        // 调用 Dao 层插入数据
        studentDao.insert(student);
        return "创建成功";
    }
}