package com.expense.tracker.service;

import com.expense.tracker.entity.Expense;

import java.util.List;
import java.util.Map;

/**
 * 支出服务接口，定义支出相关的业务逻辑方法
 */
public interface ExpenseService {

    /**
     * 获取所有支出记录
     * @return 支出记录列表，按日期降序排序
     */
    List<Expense> getAllExpenses();

    /**
     * 添加新的支出记录
     * @param expense 支出记录对象
     * @return 新添加的支出记录ID
     */
    Integer addExpense(Expense expense);

    /**
     * 根据ID删除支出记录
     * @param id 支出记录ID
     */
    void deleteExpense(Integer id);

    /**
     * 获取当月各类别支出总额
     * @return 类别总额列表
     */
    List<Map<String, Object>> getCurrentMonthCategoryTotals();

    /**
     * 获取各类别支出总额，支持按不同时间范围查询
     * @param timeRange 时间范围，可选值：week（按周）、month（按月）、day（按日）
     * @return 类别总额列表
     */
    List<Map<String, Object>> getCategoryTotals(String timeRange);
}