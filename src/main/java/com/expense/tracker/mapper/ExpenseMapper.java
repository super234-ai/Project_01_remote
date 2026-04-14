package com.expense.tracker.mapper;

import com.expense.tracker.entity.Expense;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 支出数据访问接口，使用 MyBatis 实现
 * 提供支出记录的数据库操作方法
 */
@Mapper
public interface ExpenseMapper {

    /**
     * 查询所有支出记录，按日期降序排序
     * @return 支出记录列表
     */
    @Select("SELECT * FROM expenses ORDER BY date DESC")
    List<Expense> findAll();

    /**
     * 插入新的支出记录
     * @param expense 支出记录对象
     * @return 影响的行数
     */
    @Insert("INSERT INTO expenses (amount, category, date, note) VALUES (#{amount}, #{category}, #{date}, #{note})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Expense expense);

    /**
     * 根据ID删除支出记录
     * @param id 支出记录ID
     * @return 影响的行数
     */
    @Delete("DELETE FROM expenses WHERE id = #{id}")
    int deleteById(Integer id);

    /**
     * 获取当月各类别支出总额
     * @return 类别总额列表
     */
    @Select("SELECT category, SUM(amount) as total FROM expenses GROUP BY category")
    List<java.util.Map<String, Object>> getCurrentMonthCategoryTotals();

    /**
     * 获取各类别支出总额，支持按不同时间范围查询
     * @param timeRange 时间范围，可选值：week（按周）、month（按月）、day（按日）
     * @return 类别总额列表
     */
    @Select({"<script>",
            "SELECT category, SUM(amount) as total FROM expenses",
            "<where>",
            "<if test='timeRange == \"week\"'>",
            "DATE(date) >= DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY)",
            "</if>",
            "<if test='timeRange == \"month\"'>",
            "DATE(date) >= DATE_SUB(CURDATE(), INTERVAL DAYOFMONTH(CURDATE())-1 DAY)",
            "</if>",
            "<if test='timeRange == \"day\"'>",
            "DATE(date) = CURDATE()",
            "</if>",
            "</where>",
            "GROUP BY category",
            "</script>"})
    List<java.util.Map<String, Object>> getCategoryTotals(@Param("timeRange") String timeRange);
}