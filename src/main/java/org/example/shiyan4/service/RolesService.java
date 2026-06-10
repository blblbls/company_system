package org.example.shiyan4.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.shiyan4.pojo.Roles;
import java.util.List;

public interface RolesService extends IService<Roles> {
    // 获取所有角色列表
    List<Roles> getRoleList();
}