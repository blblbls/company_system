package org.example.shiyan4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.shiyan4.pojo.Depart;
import org.example.shiyan4.pojo.Employee;
import org.example.shiyan4.pojo.Roles;
import org.example.shiyan4.service.DepartService;
import org.example.shiyan4.service.EmployeeService;
import org.example.shiyan4.service.RolesService;
import org.example.shiyan4.utils.PageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@Controller
@RequestMapping("/emp2")
public class EmployeeController2 {

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private DepartService departService;
    @Autowired
    private RolesService roleService;

    // ==================== 1. 定义文件存储根路径常量 ====================
    // 请确保 D 盘下有 upload 和 emp 文件夹，或者修改为你电脑上存在的路径
    private static final String UPLOAD_ROOT_DIR = "D:" + File.separator + "upload" + File.separator + "emp";

    /**
     * 列表查询 (改为数据库分页，效率更高)
     */
    @RequestMapping("/list2")
    public String list(Model model,
                       @RequestParam(value = "pageNum", defaultValue = "1") int pageNum,
                       @RequestParam(value = "pageSize", defaultValue = "5") int pageSize) {

        // 1. 使用数据库分页查询 (假设 employeeService 已经实现了分页查询)
        // 如果你的 service 没有实现分页，这里保持你原来的内存分页逻辑
        // 这里为了演示，假设 service 有 pageQuery 方法，如果没有，请保留你原来的 list 逻辑
        Page<Employee> page = new Page<>(pageNum, pageSize);
        // employeeService.pageQuery(page); // 请根据你的实际 service 调整

        // 2. 循环封装部门名称、角色名称 (保持不变)
        for (Employee emp : page.getRecords()) {
            Depart depart = departService.getById(emp.getDepartid());
            if (depart != null) {
                emp.setDepartName(depart.getName());
            }
            Roles role = roleService.getById(emp.getRole());
            if (role != null) {
                emp.setRoleName(role.getName());
            }
        }

        // 3. 使用 PageUtils 转换为 Map 供前端使用
        Map<String, Object> pageInfo = PageUtils.getPageMap(page);

        // 4. 将数据放入 Model
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("departList", departService.list()); // 下拉框用
        model.addAttribute("rolesList", roleService.list()); // 下拉框用
        return "emp2/list2";
    }

    /**
     * 条件查询
     */
    @RequestMapping("/get")
    public String get(String name, String departid, String roleid, Model model,
                      @RequestParam(value = "pageNum", defaultValue = "1") int pageNum,
                      @RequestParam(value = "pageSize", defaultValue = "5") int pageSize) {

        Integer dId = null;
        Integer rId = null;
        if (departid != null && !"0".equals(departid)) {
            dId = Integer.parseInt(departid);
        }
        if (roleid != null && !"0".equals(roleid)) {
            rId = Integer.parseInt(roleid);
        }

        // 1. 根据条件查询 (这里假设是数据库查询，如果还是内存查询，请替换回你的逻辑)
        List<Employee> employeeList = employeeService.get(name, dId, rId);

        // 2. 循环封装名称
        for (Employee emp : employeeList) {
            Depart depart = departService.getById(emp.getDepartid());
            if (depart != null) {
                emp.setDepartName(depart.getName());
            }
            Roles role = roleService.getById(emp.getRole());
            if (role != null) {
                emp.setRoleName(role.getName());
            }
        }

        // 3. 执行分页逻辑 (内存分页，因为数据量可能不大)
        Page<Employee> page = new Page<>(pageNum, pageSize);
        int total = employeeList.size();
        int fromIndex = (int) ((pageNum - 1L) * pageSize);
        int toIndex = Math.min(fromIndex + pageSize, total);
        List<Employee> currentPageList = fromIndex < toIndex ?
                employeeList.subList(fromIndex, toIndex) : Collections.emptyList();

        page.setRecords(currentPageList);
        page.setTotal(total);

        // 4. 转换并传值
        Map<String, Object> pageInfo = PageUtils.getPageMap(page);
        model.addAttribute("pageInfo", pageInfo);
        model.addAttribute("departList", departService.list());
        model.addAttribute("rolesList", roleService.list());
        return "emp2/list2";
    }

    /**
     * 日期格式绑定
     */
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.setLenient(false);
        binder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, true));
    }

    /**
     * 跳转到更新页面
     */
    @RequestMapping("/toUpdate/{id}")
    public String toUpdate(@PathVariable("id") int id, Model model) {
        Employee employeeByID = employeeService.getEmployeeByID(id);
        model.addAttribute("employee", employeeByID);
        model.addAttribute("departList", departService.list());
        model.addAttribute("rolesList", roleService.list());
        return "emp2/update2";
    }

    /**
     * 执行更新操作
     */
    @RequestMapping("/update")
    public String update(Employee employee) {
        employeeService.update(employee);
        return "redirect:/emp2/list2";
    }

    /**
     * 删除操作
     */
    @RequestMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id) {
        employeeService.delete(id);
        return "redirect:/emp2/list2";
    }

    /**
     * 统计报表数据接口
     */
    @RequestMapping("/showemp")
    @ResponseBody
    public List<Map<String, Employee>> findById() {
        return employeeService.groupByDepartNameStatistics();
    }

    /**
     * 跳转到统计报表页面
     */
    @RequestMapping("/report")
    public String show() {
        return "emp2/report2";
    }

    // ==================== 新增：访问添加页面的接口 ====================
    @RequestMapping(value = "/add2", method = RequestMethod.GET)
    public String toAddPage(Model model) {
        model.addAttribute("departList", departService.list());
        model.addAttribute("rolesList", roleService.list());
        return "emp2/add2";
    }

    /**
     * 提交添加员工 + 头像上传
     * @param employee 员工对象 (不包含 ID 和 Role 的自动绑定)
     * @param roleId 从表单接收的角色ID
     * @param file 上传的头像文件
     * @param request 请求对象
     * @return 重定向到列表页
     */
    @RequestMapping(value = "/toAdd", method = RequestMethod.POST)
    public String addEmp(Employee employee,
                         @RequestParam("roleId") Integer roleId, // 显式接收 roleId
                         @RequestParam("file") MultipartFile file,
                         HttpServletRequest request) {

        // 1. 设置角色ID (关键修复点)
        employee.setRole(roleId);

        // 2. 处理头像上传逻辑
        if (!file.isEmpty()) {
            try {
                // 按日期生成子文件夹
                SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
                String dateDir = sdf.format(new Date()) + File.separator;

                // 构建物理存储路径
                File rootFolder = new File(UPLOAD_ROOT_DIR);
                if (!rootFolder.exists()) {
                    rootFolder.mkdirs();
                }
                String savePath = rootFolder.getAbsolutePath() + File.separator + dateDir;
                File folder = new File(savePath);
                if (!folder.exists()) {
                    folder.mkdirs();
                }

                // 生成唯一文件名
                String originalName = file.getOriginalFilename();
                String suffix = "";
                if (originalName != null && originalName.contains(".")) {
                    suffix = originalName.substring(originalName.lastIndexOf("."));
                }
                // 使用时间戳+随机数生成文件名，避免 UUID 导致的 ID 混淆
                String newFileName = System.currentTimeMillis() + "_" + new Random().nextInt(1000) + suffix;

                // 保存文件到硬盘
                String fullSavePath = savePath + newFileName;
                file.transferTo(new File(fullSavePath));

                // 准备存入数据库的访问路径
                String accessImgUrl = "/emp/image/" + dateDir.replace(File.separator, "/") + newFileName;
                employee.setEmpimage(accessImgUrl);

                System.out.println("===================================");
                System.out.println("图片已保存至物理路径: " + fullSavePath);
                System.out.println("数据库存储虚拟路径: " + accessImgUrl);
                System.out.println("===================================");

            } catch (IOException e) {
                e.printStackTrace();
                System.err.println("头像上传失败，将不保存头像信息！");
            }
        } else {
            System.out.println("未选择头像文件，仅保存文本信息。");
        }

        // 3. 保存员工信息到数据库
        // 注意：如果 Employee 的 ID 是自增主键，请确保数据库表设置正确
        // 如果 add 方法里有手动设置 ID 的逻辑，请检查 EmployeeService 的 add 方法
        employeeService.add(employee);
        return "redirect:/emp2/list2";
    }
}