package com.example.attendance.service;

import com.example.attendance.entity.Student;

/**
 * 学生业务逻辑接口
 */
public interface StudentService {
    /**
     * 新增学生
     * @param student 学生对象
     * @return 成功消息
     */
    String createStudent(Student student);
}