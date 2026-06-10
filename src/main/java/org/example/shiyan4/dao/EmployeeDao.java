package org.example.shiyan4.dao;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.shiyan4.pojo.Employee;

@Mapper
public interface EmployeeDao extends BaseMapper<Employee> {
}