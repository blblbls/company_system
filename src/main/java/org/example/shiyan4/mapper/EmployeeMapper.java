package org.example.shiyan4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.shiyan4.pojo.Employee;

@Mapper // 标记为 MyBatis 组件
public interface EmployeeMapper extends BaseMapper<Employee> {
    // 继承 BaseMapper 后，自动拥有增删改查能力，无需写额外方法
}