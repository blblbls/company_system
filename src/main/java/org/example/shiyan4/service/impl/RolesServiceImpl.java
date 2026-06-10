package org.example.shiyan4.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.shiyan4.dao.RolesDao;
import org.example.shiyan4.pojo.Roles;
import org.example.shiyan4.service.RolesService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RolesServiceImpl extends ServiceImpl<RolesDao, Roles> implements RolesService {

    @Override
    public List<Roles> getRoleList() {
        // 直接调用 MyBatis-Plus 父类的 list() 方法查询所有
        return this.list();
    }
}