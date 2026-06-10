package org.example.shiyan4.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.shiyan4.pojo.Depart;
import java.util.List;

public interface DepartService extends IService<Depart> {
    // 获取所有部门列表
    List<Depart> getDepartList();
}