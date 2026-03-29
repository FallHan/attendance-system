package com.example.attendance.entity;

/**
 * 考勤记录实体类
 */
public class AttendanceRecord {
    private String studentId;   // 学号
    private String date;        // 打卡日期，格式 yyyy-MM-dd
    private String status;      // 状态：正常、迟到、缺勤等

    // 无参构造方法
    public AttendanceRecord() {}

    // 全参构造方法
    public AttendanceRecord(String studentId, String date, String status) {
        this.studentId = studentId;
        this.date = date;
        this.status = status;
    }

    // ---------- getter 和 setter ----------
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}