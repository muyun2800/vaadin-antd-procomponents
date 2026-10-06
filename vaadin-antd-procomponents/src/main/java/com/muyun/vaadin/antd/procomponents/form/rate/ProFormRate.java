
package com.muyun.vaadin.antd.procomponents.form.rate;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;
import com.muyun.vaadin.antd.rate.Rate;

/**
 * 评分表单字段。
 * <p>
 * 基于 antd Rate 的评分组件，值类型为 {@link Number}。
 */
public class ProFormRate extends BaseFormItem<ProFormRate, Number>
    implements CommonFormProps<ProFormRate> {
    /** 内部评分组件 */
    Rate rate = new Rate();

    /**
     * 默认构造函数。
     */
    public ProFormRate() {
        this.add(this.rate);
    }

    /**
     * 获取内部评分组件。
     */
    public Rate getField() {
        return this.rate;
    }

    @Override
    public ProFormRate setInitialValue(Number initialValue) {
        this.rate.setValue(initialValue);
        this.rate.setDefaultValue(initialValue);
        return this;
    }

    @Override
    public Double getValue() {
        return this.rate.getValue();
    }

    @Override
    public Double getEmptyValue() {
        return null;
    }

    @Override
    public ProFormRate setWidth(String width) {
        this.rate.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormRate setWidth(WidthType width) {
        this.rate.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    /**
     * 设置占位符（评分无占位符，不做处理）。
     */
    @Override
    public ProFormRate setPlaceholder(String placeholder) {
        return this;
    }

    @Override
    public ProFormRate setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormRate setDisabled(Boolean disabled) {
        this.rate.setDisabled(disabled);
        return this;
    }
}
