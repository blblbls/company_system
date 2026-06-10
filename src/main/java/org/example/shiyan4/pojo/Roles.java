package org.example.shiyan4.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Roles {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private String perms; // 权限字符串
}