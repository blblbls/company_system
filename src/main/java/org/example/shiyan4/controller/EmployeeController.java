package org.example.shiyan4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page; // 1. 导入分页类
import org.example.shiyan4.pojo.Employee;
import org.example.shiyan4.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/emp")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    /**
     * 列表页 (修复版：配合前端分页组件)
     */
    @GetMapping("/list")
    public String list(Model model) {
        // 1. 构造分页对象：当前页为1，每页显示5条数据
        Page<Employee> page = new Page<>(1, 5);

        // 2. 执行分页查询 (注意：这里调用的是 page 方法)
        // 第二个参数 null 表示没有查询条件，如果需要根据姓名查询，可以构建 QueryWrapper
        employeeService.page(page, null);

        // 3. 关键修复：将分页对象放入模型，键名必须与 HTML 中的 ${pageData} 一致
        model.addAttribute("pageData", page);

        return "emp/list";
    }

    /**
     * 新增页
     */
    @GetMapping("/add")
    public String addPage() {
        return "emp/add";
    }

    /**
     * 保存员工 (修复了路径映射，通常与表单提交地址一致)
     */
    @PostMapping("/add") // 原 "/save" 改为 "/add"，除非你的 HTML 表单特意指向 /save
    public String save(Employee employee) {
        employeeService.save(employee);
        return "redirect:/emp/list";
    }

    /**
     * 编辑页
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Employee emp = employeeService.getById(id);
        model.addAttribute("emp", emp);
        return "emp/edit";
    }

    /**
     * 更新员工
     */
    @PostMapping("/update")
    public String update(Employee employee) {
        employeeService.updateById(employee);
        return "redirect:/emp/list";
    }

    /**
     * 删除员工
     * 注意：建议后续改为 PostMapping 以提高安全性
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        employeeService.removeById(id);
        return "redirect:/emp/list";
    }
}