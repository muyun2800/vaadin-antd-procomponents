
package com.muyun.vaadin.antd.procomponents.form.datepicker;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.muyun.vaadin.antd.datepicker.DatePicker;
import com.muyun.vaadin.antd.form.BaseFormItem;

import cn.hutool.core.date.LocalDateTimeUtil;

/**
 * 日期选择表单字段。
 * <p>
 * 基于 antd DatePicker 的日期选择器，值类型为 {@link LocalDate}。
 */
public class ProFormDatePicker extends BaseFormItem<ProFormDatePicker, LocalDate> {
    /**
     * 内部日期选择器组件
     */
    protected DatePicker datePicker = new DatePicker();

    /**
     * 默认构造函数，启用可清除。
     */
    public ProFormDatePicker() {
        this.datePicker.setAllowClear(Boolean.valueOf(true));
        this.add(this.datePicker);
    }

    /**
     * 获取内部日期选择器组件。
     *
     * @return 日期选择器组件
     */
    public DatePicker getField() {
        return this.datePicker;
    }

    /**
     * 设置占位符。
     *
     * @param placeholder 占位符文本
     * @return 当前组件实例，支持链式调用
     */
    public ProFormDatePicker setPlaceholder(String placeholder) {
        this.datePicker.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormDatePicker setInitialValue(LocalDate initialValue) {
        LocalDateTime localDateTime = LocalDateTimeUtil.of(initialValue);
        this.datePicker.setDefaultValue(localDateTime);
        this.datePicker.setValue(localDateTime);
        return this;
    }

    @Override
    public LocalDate getEmptyValue() {
        return null;
    }

    @Override
    public LocalDate getValue() {
        if (this.datePicker.getValue() == null) {
            return null;
        }
        return this.datePicker.getValue().toLocalDate();
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.datePicker.setInputReadOnly(Boolean.valueOf(readOnly));
    }
}
