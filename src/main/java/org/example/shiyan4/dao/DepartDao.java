package org.example.shiyan4.dao;



import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.shiyan4.pojo.Depart;

@Mapper // 告诉 Spring 这是一个 Mapper 接口
public interface DepartDao extends BaseMapper<Depart> {
    // 继承了 BaseMapper，自动拥有 selectList, insert, deleteById 等方法
}