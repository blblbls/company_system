package org.example.shiyan4.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.shiyan4.dao.EmployeeDao;
import org.example.shiyan4.pojo.Employee;
import org.example.shiyan4.service.EmployeeService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeDao, Employee> implements EmployeeService {

    @Override
    public List<Employee> getEmployeeList() {
        // 查询所有员工
        return this.list();
    }

    @Override
    public List<Employee> get(String name, Integer dId, Integer rId) {
        QueryWrapper<Employee> wrapper = new QueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            wrapper.like("name", name);
        }
        if (dId != null) {
            wrapper.eq("departid", dId);
        }
        if (rId != null) {
            wrapper.eq("role", rId);
        }
        return this.list(wrapper);
    }

    @Override
    public Employee getEmployeeByID(int id) {
        return this.getById(id);
    }

    @Override
    public void update(Employee employee) {
        this.updateById(employee);
    }

    @Override
    public void delete(int id) {
        this.removeById(id);
    }

    @Override
    public void add(Employee employee) {
        this.save(employee);
    }

    @Override
    public List<Map<String, Employee>> groupByDepartNameStatistics() {
        // 注意：这里通常需要自定义 SQL，或者简单的内存处理
        // 假设你的 Dao 层有对应方法，如果没有，这里先返回空或需补充 SQL
        // 为了代码完整性，这里暂时留空或抛出异常提示需完善
        return null;
    }
}