
package com.muyun.vaadin.antd.procomponents.form.switche;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;
import com.muyun.vaadin.antd.switche.Switch;

/**
 * 开关表单字段。
 * <p>
 * 基于 antd Switch 的开关组件，值类型为 {@link Boolean}。
 */
public class ProFormSwitch extends BaseFormItem<ProFormSwitch, Boolean>
    implements CommonFormProps<ProFormSwitch> {
    /** 内部开关组件 */
    Switch aSwitch = new Switch();

    /**
     * 默认构造函数。
     */
    public ProFormSwitch() {
        this.add(this.aSwitch);
    }

    /**
     * 获取内部开关组件。
     */
    public Switch getField() {
        return this.aSwitch;
    }

    @Override
    public ProFormSwitch setInitialValue(Boolean initialValue) {
        this.aSwitch.setValue(initialValue);
        this.aSwitch.setDefaultValue(initialValue);
        return this;
    }

    @Override
    public Boolean getValue() {
        return this.aSwitch.getValue();
    }

    @Override
    public Boolean getEmptyValue() {
        return false;
    }

    @Override
    public ProFormSwitch setWidth(String width) {
        this.aSwitch.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormSwitch setWidth(WidthType width) {
        this.aSwitch.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    /**
     * 设置占位符（开关无占位符，不做处理）。
     */
    @Override
    public ProFormSwitch setPlaceholder(String placeholder) {
        return this;
    }

    @Override
    public ProFormSwitch setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormSwitch setDisabled(Boolean disabled) {
        this.aSwitch.setDisabled(disabled);
        return this;
    }
}
