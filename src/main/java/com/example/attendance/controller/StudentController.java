package com.example.attendance.controller;

import com.example.attendance.dto.StudentListRequest;
import com.example.attendance.entity.AttendanceRecord;
import com.example.attendance.entity.Student;
import com.example.attendance.result.Result;
import com.example.attendance.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {

    // ---------- 模拟数据库（仅用于演示，供原有接口使用） ----------
    private List<Student> studentDB = new ArrayList<>();
    private List<AttendanceRecord> attendanceDB = new ArrayList<>();

    // ---------- 注入 Service（新增） ----------
    @Autowired
    private StudentService studentService;

    // 构造方法中初始化模拟数据（供原有接口使用）
    public StudentController() {
        studentDB.add(new Student("2023001", "张三", "软件工程1班", 20));
        studentDB.add(new Student("2023002", "李四", "软件工程1班", 21));
        studentDB.add(new Student("2023003", "王五", "软件工程2班", 20));
        studentDB.add(new Student("2023004", "赵六", "软件工程2班", 22));
    }

    // ---------- 原有接口（课堂练习） ----------
    @GetMapping("/student/info")
    public String getStudentInfo() {
        return "姓名：陈宇涵，学号：42411145，班级：计算机科学与技术3班";
    }

    @PostMapping("/student/attendance")
    public String attendance(@RequestBody String studentId) {
        return "学号为 " + studentId + " 的学生打卡成功！";
    }

    @GetMapping("/student/courses")
    public List<String> getCourses() {
        List<String> courses = new ArrayList<>();
        courses.add("Java程序设计");
        courses.add("数据库原理");
        courses.add("Web开发");
        courses.add("操作系统");
        return courses;
    }

    // ---------- 新任务一：学生信息查询（路径参数） ----------
    @GetMapping("/student/info/{studentId}")
    public Result<Student> getStudentByPath(@PathVariable String studentId) {
        Student student = null;
        for (Student s : studentDB) {
            if (s.getStudentId().equals(studentId)) {
                student = s;
                break;
            }
        }
        if (student == null) {
            return Result.error("未找到学号为 " + studentId + " 的学生");
        }
        return Result.success(student);
    }

    // ---------- 新任务二：学生列表查询（JSON体参数） ----------
    @PostMapping("/student/list")
    public Result<List<Student>> getStudentList(@RequestBody StudentListRequest request) {
        String className = request.getClassName();
        Integer page = request.getPage();
        if (page == null || page < 1) {
            page = 1;
        }

        List<Student> filtered = new ArrayList<>();
        for (Student s : studentDB) {
            if (s.getClassName().equals(className)) {
                filtered.add(s);
            }
        }

        int pageSize = 2;
        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, filtered.size());

        if (start >= filtered.size()) {
            return Result.success(new ArrayList<>());
        }

        List<Student> pageResult = filtered.subList(start, end);
        return Result.success(pageResult);
    }

    // ---------- 新任务三：考勤记录更新（JSON体参数） ----------
    @PostMapping("/attendance/update")
    public Result<String> updateAttendance(@RequestBody AttendanceRecord record) {
        attendanceDB.add(record);
        String message = "学号 " + record.getStudentId() + " 在 " + record.getDate() + " 打卡成功，状态：" + record.getStatus();
        return Result.success(message);
    }

    // ========== 新增：分层架构的学生创建接口 ==========
    /**
     * 新增学生（遵循分层架构）
     * POST /student/create
     * @param student 学生JSON对象
     * @return 统一响应
     */
    @PostMapping("/student/create")
    public Result<String> createStudent(@RequestBody Student student) {
        try {
            String msg = studentService.createStudent(student);
            return Result.success(msg);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}