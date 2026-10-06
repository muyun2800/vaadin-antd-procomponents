
package com.muyun.vaadin.antd.procomponents.form.datepicker;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.muyun.vaadin.antd.datepicker.DatePicker;
import com.muyun.vaadin.antd.datepicker.enums.PickerMode;
import com.muyun.vaadin.antd.form.BaseFormItem;

import cn.hutool.core.date.LocalDateTimeUtil;

/**
 * 季度选择表单字段。
 * <p>
 * 基于 antd DatePicker（picker=quarter）的季度选择器，值类型为 {@link LocalDate}， 显示格式为 {@code yyyy-'Q'Q}。
 */
public class ProFormDateQuaterPicker extends BaseFormItem<ProFormDateQuaterPicker, LocalDate> {
    /** 内部日期选择器组件 */
    DatePicker datePicker = new DatePicker();

    /**
     * 默认构造函数，设置 picker 为 quarter 模式并启用可清除。
     */
    public ProFormDateQuaterPicker() {
        this.datePicker.setPicker(PickerMode.QUARTER);
        this.datePicker.setAllowClear(Boolean.valueOf(true));
        this.add(this.datePicker);
    }

    /**
     * 获取内部日期选择器组件。
     */
    public DatePicker getField() {
        return this.datePicker;
    }

    /**
     * 设置占位符。
     */
    public ProFormDateQuaterPicker setPlaceholder(String placeholder) {
        this.datePicker.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormDateQuaterPicker setInitialValue(LocalDate initialValue) {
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

    /**
     * 获取格式化后的显示值（{@code yyyy-'Q'Q}）。
     *
     * @return 格式化的季度字符串，值为空时返回 null
     */
    public String getDisplayValue() {
        if (this.getValue() == null) {
            return null;
        }
        LocalDate value = this.getValue();
        return LocalDateTimeUtil.format(value, "yyyy-'Q'Q");
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.datePicker.setInputReadOnly(Boolean.valueOf(readOnly));
    }
}
