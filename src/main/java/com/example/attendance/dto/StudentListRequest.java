package com.example.attendance.dto;

/**
 * 学生列表查询请求参数
 */
public class StudentListRequest {
    private String className;   // 班级名称
    private Integer page;       // 页码（前端不传时默认为1）

    // 无参构造方法
    public StudentListRequest() {}

    // 全参构造方法
    public StudentListRequest(String className, Integer page) {
        this.className = className;
        this.page = page;
    }

    // ---------- getter 和 setter ----------
    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }
}