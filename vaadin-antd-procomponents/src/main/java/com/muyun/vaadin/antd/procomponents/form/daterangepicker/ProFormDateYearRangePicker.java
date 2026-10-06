
package com.muyun.vaadin.antd.procomponents.form.daterangepicker;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import com.muyun.vaadin.antd.datepicker.DateRangePicker;
import com.muyun.vaadin.antd.datepicker.enums.PickerMode;
import com.muyun.vaadin.antd.form.BaseFormItem;

/**
 * 年范围选择表单字段。
 * <p>
 * 基于 antd DatePicker.RangePicker（picker=year）的年范围选择器， 值类型为 {@code List<Integer>}（年份列表）。
 */
public class ProFormDateYearRangePicker extends BaseFormItem<ProFormDateYearRangePicker, List<Integer>> {
    /** 内部日期范围选择器组件 */
    protected DateRangePicker dateRangePicker = new DateRangePicker(PickerMode.YEAR);

    /**
     * 默认构造函数，启用可清除。
     */
    public ProFormDateYearRangePicker() {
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
    public ProFormDateYearRangePicker setPlaceholder(String placeholder) {
        this.dateRangePicker.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormDateYearRangePicker setInitialValue(List<Integer> initialValueList) {
        List<LocalDateTime> localDateTimeList =
            initialValueList.stream().map(year -> LocalDateTime.of(year, 5, 20, 0, 0, 0)).toList();
        this.dateRangePicker.setDefaultValue(localDateTimeList);
        this.dateRangePicker.setValue(localDateTimeList);
        return this;
    }

    @Override
    public List<Integer> getEmptyValue() {
        return Collections.emptyList();
    }

    @Override
    public List<Integer> getValue() {
        if (this.dateRangePicker.getValue() == null) {
            return Collections.emptyList();
        }
        List<LocalDateTime> localDateTimeList = this.dateRangePicker.getValue();
        return localDateTimeList.stream().map(LocalDateTime::getYear).toList();
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.dateRangePicker.setInputReadOnly(Boolean.valueOf(readOnly));
    }
}
