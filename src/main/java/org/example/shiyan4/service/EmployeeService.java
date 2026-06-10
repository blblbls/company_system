package org.example.shiyan4.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.shiyan4.pojo.Employee;
import java.util.List;
import java.util.Map;

public interface EmployeeService extends IService<Employee> {
    // 查询员工列表（用于分页前的全量数据获取）
    List<Employee> getEmployeeList();

    // 条件查询
    List<Employee> get(String name, Integer dId, Integer rId);

    // 根据ID查询单个员工
    Employee getEmployeeByID(int id);

    // 更新员工
    void update(Employee employee);

    // 删除员工
    void delete(int id);

    // 添加员工
    void add(Employee employee);

    // 统计报表数据
    List<Map<String, Employee>> groupByDepartNameStatistics();
}