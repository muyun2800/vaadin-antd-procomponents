
package com.muyun.vaadin.antd.procomponents.form.datepicker;

import java.time.LocalDateTime;

import com.muyun.vaadin.antd.datepicker.DatePicker;
import com.muyun.vaadin.antd.form.BaseFormItem;

/**
 * 日期时间选择表单字段。
 * <p>
 * 基于 antd DatePicker（showTime）的日期时间选择器，值类型为 {@link LocalDateTime}。
 */
public class ProFormDateTimePicker extends BaseFormItem<ProFormDateTimePicker, LocalDateTime> {
    /** 内部日期选择器组件 */
    DatePicker datePicker = new DatePicker();

    /**
     * 默认构造函数，启用时间选择与可清除。
     */
    public ProFormDateTimePicker() {
        this.datePicker.setShowTime(Boolean.valueOf(true));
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
     */
    public ProFormDateTimePicker setPlaceholder(String placeholder) {
        this.datePicker.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormDateTimePicker setInitialValue(LocalDateTime initialValue) {
        this.datePicker.setDefaultValue(initialValue);
        this.datePicker.setValue(initialValue);
        return this;
    }

    @Override
    public LocalDateTime getEmptyValue() {
        return null;
    }

    @Override
    public LocalDateTime getValue() {
        return this.datePicker.getValue();
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.datePicker.setInputReadOnly(Boolean.valueOf(readOnly));
    }
}
