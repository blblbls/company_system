package org.example.shiyan4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.shiyan4.pojo.Depart;
import org.example.shiyan4.service.DepartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dep")
public class DepartController {

    @Autowired
    private DepartService departService;

    /**
     * 跳转到部门列表页面 (GET请求)
     * 对应路径: http://localhost:8084/dep/list
     */
    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "5") Integer size,
                       Model model) {
        // 1. 创建分页对象
        Page<Depart> departPage = new Page<>(page, size);
        // 2. 执行分页查询
        departService.page(departPage);

        // 3. 关键修复：将变量名改为 "pageData" 以匹配 HTML 模板的预期
        // 注意：MyBatis Plus 分页对象中，列表数据实际存储在 getRecords() 中
        model.addAttribute("pageData", departPage);

        return "dep/list";
    }

    /**
     * 跳转到新增页面
     * 对应路径: http://localhost:8084/dep/toAdd
     */
    @GetMapping("/toAdd")
    public String toAdd() {
        return "dep/add";
    }

    /**
     * 执行新增操作 (POST请求)
     */
    @PostMapping("/add")
    public String add(Depart depart) {
        departService.save(depart);
        // 保存成功后重定向回列表页
        return "redirect:/dep/list";
    }

    /**
     * 跳转到编辑页面
     * 对应路径: http://localhost:8084/dep/toEdit?id=1
     */
    @GetMapping("/toEdit")
    public String toEdit(Integer id, Model model) {
        Depart depart = departService.getById(id);
        model.addAttribute("depart", depart);
        return "dep/edit";
    }

    /**
     * 执行修改操作
     */
    @PostMapping("/edit")
    public String edit(Depart depart) {
        departService.updateById(depart);
        return "redirect:/dep/list";
    }

    /**
     * 删除操作
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        departService.removeById(id);
        return "redirect:/dep/list";
    }
}