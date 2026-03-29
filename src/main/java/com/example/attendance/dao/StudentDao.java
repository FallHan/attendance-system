package com.example.attendance.dao;

import com.example.attendance.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentDao {

    // 添加 final 修饰，表示该引用不会再被重新赋值
    private static final List<Student> studentList = new ArrayList<>();

    /**
     * 保存学生信息
     */
    public void insert(Student student) {
        studentList.add(student);
        System.out.println("已保存学生：" + student.getName());
    }

    // 如果暂时用不到 findAll()，可以直接删除或注释掉
    // 如果你希望保留，可以加 @SuppressWarnings 注解忽略警告
    @SuppressWarnings("unused")
    public List<Student> findAll() {
        return studentList;
    }
}