package com.expense.tracker.controller;

import com.expense.tracker.entity.Expense;
import com.expense.tracker.exception.ServiceException;
import com.expense.tracker.mapper.ExpenseMapper;
import com.expense.tracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 支出控制器，处理支出相关的 RESTful API 请求
 * 提供支出记录的增删改查操作
 */
@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*")
public class ExpenseController {

    /**
     * 支出服务接口，用于业务逻辑处理
     */
    @Autowired
    private ExpenseService expenseService;

    /**
     * 获取所有支出记录
     * @return 支出记录列表，按日期降序排序
     */
    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    /**
     * 添加新的支出记录
     * @param expense 支出记录对象，包含金额、类别、日期和备注
     * @return 新添加的支出记录ID
     */
    @PostMapping
    public Integer addExpense(@RequestBody Expense expense) {
        return expenseService.addExpense(expense);
    }

    /**
     * 根据ID删除支出记录
     * @param id 支出记录ID
     */
    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Integer id) {
        expenseService.deleteExpense(id);
    }

    /**
     * 获取各类别支出总额，支持按不同时间范围查询
     * @param timeRange 时间范围，可选值：week（按周）、month（按月）、day（按日）
     * @return 类别总额列表，包含类别名称和对应总金额
     */
    @GetMapping("/category-totals")
    public java.util.List<java.util.Map<String, Object>> getCategoryTotals(@RequestParam(value = "timeRange", defaultValue = "month") String timeRange) {
        return expenseService.getCategoryTotals(timeRange);
    }

    /**
     * 异常处理方法，处理Service层抛出的异常
     * @param e ServiceException异常
     * @return 错误响应
     */
    @ExceptionHandler(ServiceException.class)
    public ResponseEntity<String> handleServiceException(ServiceException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    /**
     * 异常处理方法，处理其他未捕获的异常
     * @param e 异常
     * @return 错误响应
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        return new ResponseEntity<>("系统内部错误", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}