package com.expense.tracker.entity;

import java.math.BigDecimal;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 支出实体类，对应数据库 expenses 表
 * 用于存储个人支出记录的详细信息
 */
public class Expense {
    /**
     * 支出记录ID，自增主键
     */
    private Integer id;
    
    /**
     * 支出金额，精确到两位小数
     */
    private BigDecimal amount;
    
    /**
     * 支出类别，如餐饮、交通、购物等
     */
    private String category;
    
    /**
     * 支出日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    
    /**
     * 支出备注信息
     */
    private String note;

    /**
     * 获取支出记录ID
     * @return 支出记录ID
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置支出记录ID
     * @param id 支出记录ID
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 获取支出金额
     * @return 支出金额
     */
    public BigDecimal getAmount() {
        return amount;
    }

    /**
     * 设置支出金额
     * @param amount 支出金额
     */
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    /**
     * 获取支出类别
     * @return 支出类别
     */
    public String getCategory() {
        return category;
    }

    /**
     * 设置支出类别
     * @param category 支出类别
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * 获取支出日期
     * @return 支出日期
     */
    public Date getDate() {
        return date;
    }

    /**
     * 设置支出日期
     * @param date 支出日期
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * 获取支出备注
     * @return 支出备注
     */
    public String getNote() {
        return note;
    }

    /**
     * 设置支出备注
     * @param note 支出备注
     */
    public void setNote(String note) {
        this.note = note;
    }
}