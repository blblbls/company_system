package org.example.shiyan4.controller;



import org.example.shiyan4.pojo.Roles;
import org.example.shiyan4.service.RolesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RolesService rolesService;

    /**
     * 列表页
     */
    @GetMapping("/list")
    public String list(Model model) {
        List<Roles> list = rolesService.list();
        model.addAttribute("roles", list);
        return "role/list";
    }

    /**
     * 新增页
     */
    @GetMapping("/add")
    public String addPage() {
        return "role/add";
    }

    /**
     * 保存角色
     */
    @PostMapping("/save")
    public String save(Roles roles) {
        rolesService.save(roles);
        return "redirect:/role/list";
    }

    /**
     * 编辑页
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Roles role = rolesService.getById(id);
        model.addAttribute("role", role);
        return "role/edit";
    }

    /**
     * 更新角色
     */
    @PostMapping("/update")
    public String update(Roles roles) {
        rolesService.updateById(roles);
        return "redirect:/role/list";
    }

    /**
     * 删除角色
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        rolesService.removeById(id);
        return "redirect:/role/list";
    }
}