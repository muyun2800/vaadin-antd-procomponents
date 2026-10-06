
package com.muyun.vaadin.antd.procomponents.form.datepicker;

import java.time.LocalDateTime;

import com.muyun.vaadin.antd.datepicker.DatePicker;
import com.muyun.vaadin.antd.datepicker.enums.PickerMode;
import com.muyun.vaadin.antd.form.BaseFormItem;

/**
 * 年选择表单字段。
 * <p>
 * 基于 antd DatePicker（picker=year）的年选择器，值类型为 {@link Integer}（年份）。
 */
public class ProFormDateYearPicker extends BaseFormItem<ProFormDateYearPicker, Integer> {
    /** 内部日期选择器组件 */
    DatePicker datePicker = new DatePicker(PickerMode.YEAR);

    /**
     * 默认构造函数，启用可清除。
     */
    public ProFormDateYearPicker() {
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
    public ProFormDateYearPicker setPlaceholder(String placeholder) {
        this.datePicker.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormDateYearPicker setInitialValue(Integer year) {
        LocalDateTime localDateTime = LocalDateTime.of(year, 5, 20, 0, 0, 0);
        this.datePicker.setDefaultValue(localDateTime);
        this.datePicker.setValue(localDateTime);
        return this;
    }

    @Override
    public Integer getEmptyValue() {
        return null;
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.datePicker.setInputReadOnly(Boolean.valueOf(readOnly));
    }

    @Override
    public Integer getValue() {
        if (this.datePicker.getValue() == null) {
            return null;
        }
        return this.datePicker.getValue().getYear();
    }
}
