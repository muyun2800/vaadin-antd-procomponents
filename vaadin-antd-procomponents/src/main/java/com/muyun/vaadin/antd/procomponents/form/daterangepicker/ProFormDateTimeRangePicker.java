
package com.muyun.vaadin.antd.procomponents.form.daterangepicker;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import com.muyun.vaadin.antd.datepicker.DateRangePicker;
import com.muyun.vaadin.antd.form.BaseFormItem;

/**
 * 日期时间范围选择表单字段。
 * <p>
 * 基于 antd DatePicker.RangePicker（showTime）的日期时间范围选择器， 值类型为 {@code List<LocalDateTime>}。
 */
public class ProFormDateTimeRangePicker extends BaseFormItem<ProFormDateTimeRangePicker, List<LocalDateTime>> {
    /** 内部日期范围选择器组件 */
    protected DateRangePicker dateRangePicker = new DateRangePicker();

    /**
     * 默认构造函数，启用时间选择与可清除。
     */
    public ProFormDateTimeRangePicker() {
        this.dateRangePicker.setAllowClear(Boolean.valueOf(true));
        this.dateRangePicker.setShowTime(Boolean.valueOf(true));
        this.add(this.dateRangePicker);
    }

    /**
     * 获取内部日期范围选择器组件。
     */
    public DateRangePicker getField() {
        return this.dateRangePicker;
    }

    /**
     * 设置占位符。
     */
    public ProFormDateTimeRangePicker setPlaceholder(String placeholder) {
        this.dateRangePicker.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormDateTimeRangePicker setInitialValue(List<LocalDateTime> initialValueList) {
        this.dateRangePicker.setValue(initialValueList);
        return this;
    }

    @Override
    public List<LocalDateTime> getEmptyValue() {
        return Collections.emptyList();
    }

    @Override
    public List<LocalDateTime> getValue() {
        if (this.dateRangePicker.getValue() == null) {
            return Collections.emptyList();
        }
        return this.dateRangePicker.getValue();
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.dateRangePicker.setInputReadOnly(Boolean.valueOf(readOnly));
    }
}
