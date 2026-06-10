package org.example.shiyan4.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.shiyan4.dao.DepartDao;
import org.example.shiyan4.pojo.Depart;
import org.example.shiyan4.service.DepartService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartServiceImpl extends ServiceImpl<DepartDao, Depart> implements DepartService {

    @Override
    public List<Depart> getDepartList() {
        // 直接调用 MyBatis-Plus 父类的 list() 方法查询所有
        return this.list();
    }
}