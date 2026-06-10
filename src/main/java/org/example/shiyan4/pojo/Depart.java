package org.example.shiyan4.pojo;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Depart {
    @TableId(type = IdType.AUTO) // 主键自增
    private Integer id;
    private String name;
}