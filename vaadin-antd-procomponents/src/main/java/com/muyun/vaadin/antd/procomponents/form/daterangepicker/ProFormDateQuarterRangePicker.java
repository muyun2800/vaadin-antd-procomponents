
package com.muyun.vaadin.antd.procomponents.form.daterangepicker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import com.muyun.vaadin.antd.datepicker.DateRangePicker;
import com.muyun.vaadin.antd.datepicker.enums.PickerMode;
import com.muyun.vaadin.antd.form.BaseFormItem;

import cn.hutool.core.date.LocalDateTimeUtil;

/**
 * 季度范围选择表单字段。
 * <p>
 * 基于 antd DatePicker.RangePicker（picker=quarter）的季度范围选择器， 值类型为 {@code List<LocalDate>}，显示格式为 {@code yyyy-'Q'Q}。
 */
public class ProFormDateQuarterRangePicker extends BaseFormItem<ProFormDateQuarterRangePicker, List<LocalDate>> {
    /** 内部日期范围选择器组件 */
    protected DateRangePicker dateRangePicker = new DateRangePicker(PickerMode.QUARTER);

    /**
     * 默认构造函数，启用可清除。
     */
    public ProFormDateQuarterRangePicker() {
        this.dateRangePicker.setAllowClear(Boolean.valueOf(true));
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
    public ProFormDateQuarterRangePicker setPlaceholder(String placeholder) {
        this.dateRangePicker.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormDateQuarterRangePicker setInitialValue(List<LocalDate> initialValueList) {
        List<LocalDateTime> localDateTimeList = initialValueList.stream().map(LocalDateTimeUtil::of).toList();
        this.dateRangePicker.setDefaultValue(localDateTimeList);
        this.dateRangePicker.setValue(localDateTimeList);
        return this;
    }

    @Override
    public List<LocalDate> getEmptyValue() {
        return Collections.emptyList();
    }

    @Override
    public List<LocalDate> getValue() {
        List<LocalDateTime> localDateTimeList = this.dateRangePicker.getValue();
        return localDateTimeList.stream().map(LocalDateTime::toLocalDate).toList();
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.dateRangePicker.setInputReadOnly(Boolean.valueOf(readOnly));
    }

    /**
     * 获取格式化后的显示值列表（{@code yyyy-'Q'Q}）。
     */
    public List<String> getDisplayValue() {
        if (this.getValue() == null) {
            return Collections.emptyList();
        }
        return this.getValue().stream().map(item -> LocalDateTimeUtil.format(item, "yyyy-'Q'Q")).toList();
    }
}
