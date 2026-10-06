
package com.muyun.vaadin.antd.procomponents.form.daterangepicker;

import java.time.LocalTime;
import java.util.Collections;
import java.util.List;

import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.timepicker.TimeRangePicker;

/**
 * 时间范围选择表单字段。
 * <p>
 * 基于 antd TimePicker.RangePicker 的时间范围选择器，值类型为 {@code List<LocalTime>}。
 */
public class ProFormTimeRangePicker extends BaseFormItem<ProFormTimeRangePicker, List<LocalTime>> {
    /** 内部时间范围选择器组件 */
    protected TimeRangePicker timeRangePicker = new TimeRangePicker();

    /**
     * 默认构造函数，启用可清除。
     */
    public ProFormTimeRangePicker() {
        this.timeRangePicker.setAllowClear(Boolean.valueOf(true));
        this.add(this.timeRangePicker);
    }

    /**
     * 获取内部时间范围选择器组件。
     */
    public TimeRangePicker getField() {
        return this.timeRangePicker;
    }

    /**
     * 设置占位符。
     */
    public ProFormTimeRangePicker setPlaceholder(String placeholder) {
        this.timeRangePicker.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormTimeRangePicker setInitialValue(List<LocalTime> initialValueList) {
        this.timeRangePicker.setDefaultValue(initialValueList);
        this.timeRangePicker.setValue(initialValueList);
        return this;
    }

    @Override
    public List<LocalTime> getEmptyValue() {
        return Collections.emptyList();
    }

    @Override
    public List<LocalTime> getValue() {
        if (this.timeRangePicker.getValue() == null) {
            return Collections.emptyList();
        }
        return this.timeRangePicker.getValue();
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.timeRangePicker.setInputReadOnly(Boolean.valueOf(readOnly));
    }
}
