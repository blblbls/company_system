package org.example.shiyan4.utils;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.HashMap;
import java.util.Map;

/**
 * 分页工具类
 * 用于将 MyBatis-Plus 的 Page 对象转换为前端 Thymeleaf 易于使用的 Map 格式
 */
public class PageUtils {

    // 定义 Map 的键名常量，方便统一调用
    public static final String LIST = "list";      // 当前页的数据列表
    public static final String TOTAL = "total";    // 总记录数
    public static final String PAGES = "pages";    // 总页数
    public static final String CURRENT = "current";// 当前页码 (MyBatis-Plus原生字段)
    public static final String SIZE = "size";      // 每页显示条数 (MyBatis-Plus原生字段)

    // 【新增】Thymeleaf 前端模板常用的字段名
    public static final String PAGE_NUM = "pageNum";
    public static final String PAGE_SIZE = "pageSize";

    private PageUtils() {}

    /**
     * 将 MyBatis-Plus 的 Page 对象转换为 Map
     * 注意：为了兼容 Thymeleaf 模板，这里使用 pageNum 而不是 current
     * @param page MyBatis-Plus 分页对象
     * @return 包含分页信息的 Map
     */
    public static <T> Map<String, Object> getPageMap(Page<T> page) {
        Map<String, Object> map = new HashMap<>(5);
        map.put(LIST, page.getRecords());
        map.put(TOTAL, page.getTotal());
        map.put(PAGES, page.getPages());
        // 【关键修改】HTML 中使用的是 pageInfo.pageNum，所以这里必须 put "pageNum"
        map.put(PAGE_NUM, page.getCurrent());
        // 【关键修改】HTML 中使用的是 pageInfo.pageSize，所以这里必须 put "pageSize"
        map.put(PAGE_SIZE, page.getSize());
        return map;
    }

    /**
     * 重载方法：如果你只想返回数据列表和总记录数（最简单的分页）
     */
    public static <T> Map<String, Object> getSimplePageMap(Page<T> page) {
        Map<String, Object> map = new HashMap<>(2);
        map.put(LIST, page.getRecords());
        map.put(TOTAL, page.getTotal());
        return map;
    }
}