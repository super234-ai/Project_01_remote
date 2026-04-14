package com.expense.tracker.service.impl;

import com.expense.tracker.entity.Expense;
import com.expense.tracker.exception.ServiceException;
import com.expense.tracker.mapper.ExpenseMapper;
import com.expense.tracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 支出服务实现类，实现支出相关的业务逻辑
 */
@Service
public class ExpenseServiceImpl implements ExpenseService {

    /**
     * 支出数据访问接口
     */
    @Autowired
    private ExpenseMapper expenseMapper;

    /**
     * 获取所有支出记录
     * @return 支出记录列表，按日期降序排序
     */
    @Override
    public List<Expense> getAllExpenses() {
        try {
            return expenseMapper.findAll();
        } catch (Exception e) {
            throw new ServiceException("获取支出记录失败", e);
        }
    }

    /**
     * 添加新的支出记录
     * @param expense 支出记录对象
     * @return 新添加的支出记录ID
     */
    @Override
    public Integer addExpense(Expense expense) {
        try {
            // 业务逻辑验证
            if (expense.getAmount() == null || expense.getAmount().doubleValue() <= 0) {
                throw new ServiceException("支出金额必须大于0");
            }
            if (expense.getCategory() == null || expense.getCategory().trim().isEmpty()) {
                throw new ServiceException("支出类别不能为空");
            }
            if (expense.getDate() == null) {
                throw new ServiceException("支出日期不能为空");
            }
            
            expenseMapper.insert(expense);
            return expense.getId();
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("添加支出记录失败", e);
        }
    }

    /**
     * 根据ID删除支出记录
     * @param id 支出记录ID
     */
    @Override
    public void deleteExpense(Integer id) {
        try {
            if (id == null || id <= 0) {
                throw new ServiceException("无效的支出记录ID");
            }
            
            int result = expenseMapper.deleteById(id);
            if (result == 0) {
                throw new ServiceException("支出记录不存在");
            }
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("删除支出记录失败", e);
        }
    }

    /**
     * 获取当月各类别支出总额
     * @return 类别总额列表
     */
    @Override
    public List<java.util.Map<String, Object>> getCurrentMonthCategoryTotals() {
        try {
            System.out.println("开始获取当月支出统计");
            List<java.util.Map<String, Object>> result = expenseMapper.getCurrentMonthCategoryTotals();
            System.out.println("获取当月支出统计成功，结果数量：" + result.size());
            return result;
        } catch (Exception e) {
            System.out.println("获取当月支出统计失败：" + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("获取当月支出统计失败", e);
        }
    }

    /**
     * 获取各类别支出总额，支持按不同时间范围查询
     * @param timeRange 时间范围，可选值：week（按周）、month（按月）、day（按日）
     * @return 类别总额列表
     */
    @Override
    public List<java.util.Map<String, Object>> getCategoryTotals(String timeRange) {
        try {
            System.out.println("开始获取支出统计，时间范围：" + timeRange);
            List<java.util.Map<String, Object>> result = expenseMapper.getCategoryTotals(timeRange);
            System.out.println("获取支出统计成功，结果数量：" + result.size());
            return result;
        } catch (Exception e) {
            System.out.println("获取支出统计失败：" + e.getMessage());
            e.printStackTrace();
            throw new ServiceException("获取支出统计失败", e);
        }
    }
}