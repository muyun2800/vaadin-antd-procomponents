
package com.muyun.vaadin.antd.procomponents.form.datepicker;

import java.time.LocalTime;

import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.timepicker.TimePicker;

/**
 * 时间选择表单字段。
 * <p>
 * 基于 antd TimePicker 的时间选择器，值类型为 {@link LocalTime}。
 */
public class ProFormTimePicker extends BaseFormItem<ProFormTimePicker, LocalTime> {
    /** 内部时间选择器组件 */
    TimePicker timePicker = new TimePicker();

    /**
     * 默认构造函数，启用可清除。
     */
    public ProFormTimePicker() {
        this.timePicker.setAllowClear(Boolean.valueOf(true));
        this.add(this.timePicker);
    }

    /**
     * 获取内部时间选择器组件。
     */
    public TimePicker getField() {
        return this.timePicker;
    }

    /**
     * 设置占位符。
     */
    public ProFormTimePicker setPlaceholder(String placeholder) {
        this.timePicker.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormTimePicker setInitialValue(LocalTime initialValue) {
        this.timePicker.setDefaultValue(initialValue);
        this.timePicker.setValue(initialValue);
        return this;
    }

    @Override
    public LocalTime getEmptyValue() {
        return null;
    }

    @Override
    public LocalTime getValue() {
        return this.timePicker.getValue();
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.timePicker.setInputReadOnly(Boolean.valueOf(readOnly));
    }
}
