package org.example.shiyan4.pojo;

import lombok.Data;
import lombok.experimental.Accessors;



@Data
@Accessors(chain = true)
public class Employee {
    private Integer id;
    private String name;
    private String password;
    private Integer age;
    private String sex;
    private String phone;
    private String birth;

    // 对应数据库 employee 表中的字段
    private Integer role; // 角色ID
    private Integer departid; // 部门ID

    private String createtime;
    private String updatetime;
    private Integer version;
    private Integer deleted;
    private String empimage;

    // >>>>>>>> 新增的字段 (用于页面显示) <<<<<<<<
    // 用于存放查询出来的部门名称 (对应页面 th:text="${emp.departName}")
    private String departName;

    // 用于存放查询出来的角色名称 (对应页面 th:text="${emp.roleName}")
    private String roleName;
}