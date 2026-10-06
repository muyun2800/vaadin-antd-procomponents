
package com.muyun.vaadin.antd.procomponents.table.data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.lang.func.Func1;
import cn.hutool.core.lang.func.LambdaUtil;

/**
 * ProTable 筛选条件映射。
 * <p>
 * 继承自 {@link HashMap}，用于存储 ProTable 搜索表单中的筛选条件。 提供类型安全的取值方法，支持按字符串键名或 Lambda 属性引用获取不同类型的值， 包括
 * String、Integer、Long、Double、Float、Boolean、LocalDateTime、LocalDate 和 Date。
 * </p>
 *
 * @see FetchParam
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
public class FilterMap extends HashMap<String, Object> {
    /**
     * 默认构造。
     */
    public FilterMap() {}

    /**
     * 构造并初始化一个筛选条件。
     *
     * @param key 筛选字段名
     * @param value 筛选值
     */
    public FilterMap(String key, Object value) {
        super.put(key, value);
    }

    /**
     * 按字符串键获取字符串值。
     *
     * @param key 筛选字段名
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public String getString(String key, String defaultValue) {
        if (this.get(key) == null) {
            return defaultValue;
        }
        return this.get(key).toString();
    }

    /**
     * 按 Lambda 属性引用获取字符串值。
     *
     * @param <T> 实体类型
     * @param <R> 属性类型
     * @param propertyGetter 属性引用 Lambda
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public <T, R> String getString(Func1<T, R> propertyGetter, String defaultValue) {
        String key = LambdaUtil.getFieldName(propertyGetter);
        return this.getString(key, defaultValue);
    }

    /**
     * 按字符串键获取整数值。
     *
     * @param key 筛选字段名
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public Integer getInteger(String key, Integer defaultValue) {
        if (this.get(key) == null) {
            return defaultValue;
        }
        return Integer.valueOf(this.get(key).toString());
    }

    /**
     * 按 Lambda 属性引用获取整数值。
     *
     * @param <T> 实体类型
     * @param <R> 属性类型
     * @param propertyGetter 属性引用 Lambda
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public <T, R> Integer getInteger(Func1<T, R> propertyGetter, Integer defaultValue) {
        String key = LambdaUtil.getFieldName(propertyGetter);
        return this.getInteger(key, defaultValue);
    }

    /**
     * 按字符串键获取长整型值。
     *
     * @param key 筛选字段名
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public Long getLong(String key, Long defaultValue) {
        if (this.get(key) == null) {
            return defaultValue;
        }
        return Long.valueOf(this.get(key).toString());
    }

    /**
     * 按 Lambda 属性引用获取长整型值。
     *
     * @param <T> 实体类型
     * @param <R> 属性类型
     * @param propertyGetter 属性引用 Lambda
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public <T, R> Long getLong(Func1<T, R> propertyGetter, Long defaultValue) {
        String key = LambdaUtil.getFieldName(propertyGetter);
        return this.getLong(key, defaultValue);
    }

    /**
     * 按字符串键获取双精度浮点值。
     *
     * @param key 筛选字段名
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public Double getDouble(String key, Double defaultValue) {
        if (this.get(key) == null) {
            return defaultValue;
        }
        return Double.valueOf(this.get(key).toString());
    }

    /**
     * 按 Lambda 属性引用获取双精度浮点值。
     *
     * @param <T> 实体类型
     * @param <R> 属性类型
     * @param propertyGetter 属性引用 Lambda
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public <T, R> Double getDouble(Func1<T, R> propertyGetter, Double defaultValue) {
        String key = LambdaUtil.getFieldName(propertyGetter);
        return this.getDouble(key, defaultValue);
    }

    /**
     * 按字符串键获取单精度浮点值。
     *
     * @param key 筛选字段名
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public Float getFloat(String key, Float defaultValue) {
        if (this.get(key) == null) {
            return defaultValue;
        }
        return Float.valueOf(this.get(key).toString());
    }

    /**
     * 按 Lambda 属性引用获取单精度浮点值。
     *
     * @param <T> 实体类型
     * @param <R> 属性类型
     * @param propertyGetter 属性引用 Lambda
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public <T, R> Float getFloat(Func1<T, R> propertyGetter, Float defaultValue) {
        String key = LambdaUtil.getFieldName(propertyGetter);
        return this.getFloat(key, defaultValue);
    }

    /**
     * 按字符串键获取布尔值。
     *
     * @param key 筛选字段名
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public Boolean getBoolean(String key, Boolean defaultValue) {
        if (this.get(key) == null) {
            return defaultValue;
        }
        return Boolean.valueOf(this.get(key).toString());
    }

    /**
     * 按 Lambda 属性引用获取布尔值。
     *
     * @param <T> 实体类型
     * @param <R> 属性类型
     * @param propertyGetter 属性引用 Lambda
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public <T, R> Boolean getBoolean(Func1<T, R> propertyGetter, Boolean defaultValue) {
        String key = LambdaUtil.getFieldName(propertyGetter);
        return this.getBoolean(key, defaultValue);
    }

    /**
     * 按字符串键获取 {@link LocalDateTime} 值。
     * <p>
     * 日期格式为 {@code yyyy-MM-dd HH:mm:ss}。
     * </p>
     *
     * @param key 筛选字段名
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public LocalDateTime getLocalDateTime(String key, LocalDateTime defaultValue) {
        if (this.get(key) == null) {
            return defaultValue;
        }
        return LocalDateTimeUtil.parse(this.get(key).toString(), "yyyy-MM-dd HH:mm:ss");
    }

    /**
     * 按 Lambda 属性引用获取 {@link LocalDateTime} 值。
     * <p>
     * 日期格式为 {@code yyyy-MM-dd HH:mm:ss}。
     * </p>
     *
     * @param <T> 实体类型
     * @param <R> 属性类型
     * @param propertyGetter 属性引用 Lambda
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public <T, R> LocalDateTime getLocalDateTime(Func1<T, R> propertyGetter, LocalDateTime defaultValue) {
        String key = LambdaUtil.getFieldName(propertyGetter);
        return this.getLocalDateTime(key, defaultValue);
    }

    /**
     * 按字符串键获取 {@link LocalDate} 值。
     * <p>
     * 日期格式为 {@code yyyy-MM-dd}。
     * </p>
     *
     * @param key 筛选字段名
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public LocalDate getLocalDate(String key, LocalDate defaultValue) {
        if (this.get(key) == null) {
            return defaultValue;
        }
        return LocalDateTimeUtil.parseDate(this.get(key).toString(), "yyyy-MM-dd");
    }

    /**
     * 按 Lambda 属性引用获取 {@link LocalDate} 值。
     * <p>
     * 日期格式为 {@code yyyy-MM-dd}。
     * </p>
     *
     * @param <T> 实体类型
     * @param <R> 属性类型
     * @param propertyGetter 属性引用 Lambda
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public <T, R> LocalDate getLocalDate(Func1<T, R> propertyGetter, LocalDate defaultValue) {
        String key = LambdaUtil.getFieldName(propertyGetter);
        return this.getLocalDate(key, defaultValue);
    }

    /**
     * 按字符串键获取 {@link Date} 值。
     * <p>
     * 日期格式为 {@code yyyy-MM-dd HH:mm:ss}。
     * </p>
     *
     * @param key 筛选字段名
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public Date getDate(String key, Date defaultValue) {
        if (this.get(key) == null) {
            return defaultValue;
        }
        return DateUtil.parse(this.get(key).toString(), "yyyy-MM-dd HH:mm:ss");
    }

    /**
     * 按 Lambda 属性引用获取 {@link Date} 值。
     * <p>
     * 日期格式为 {@code yyyy-MM-dd HH:mm:ss}。
     * </p>
     *
     * @param <T> 实体类型
     * @param <R> 属性类型
     * @param propertyGetter 属性引用 Lambda
     * @param defaultValue 默认值
     * @return 筛选值，若不存在则返回默认值
     */
    public <T, R> Date getDate(Func1<T, R> propertyGetter, Date defaultValue) {
        String key = LambdaUtil.getFieldName(propertyGetter);
        return this.getDate(key, defaultValue);
    }
}
