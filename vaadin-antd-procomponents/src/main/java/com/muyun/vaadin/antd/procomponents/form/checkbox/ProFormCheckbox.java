
package com.muyun.vaadin.antd.procomponents.form.checkbox;

import com.muyun.vaadin.antd.checkbox.Checkbox;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;

/**
 * 复选框表单字段。
 * <p>
 * 基于 antd Checkbox 的单个复选框，值类型为 {@link Boolean}。
 */
public class ProFormCheckbox extends BaseFormItem<ProFormCheckbox, Boolean>
    implements CommonFormProps<ProFormCheckbox> {
    /**
     * 内部复选框组件
     */
    Checkbox checkbox = new Checkbox();

    /**
     * 默认构造函数。
     */
    public ProFormCheckbox() {
        this.add(this.checkbox);
    }

    /**
     * 获取内部复选框组件。
     */
    public Checkbox getField() {
        return this.checkbox;
    }

    @Override
    public ProFormCheckbox setInitialValue(Boolean initialValue) {
        this.checkbox.setChecked(initialValue);
        this.checkbox.setDefaultChecked(initialValue);
        return this;
    }

    @Override
    public Boolean getValue() {
        return this.checkbox.getChecked();
    }

    @Override
    public Boolean getEmptyValue() {
        return false;
    }

    @Override
    public ProFormCheckbox setWidth(String width) {
        this.checkbox.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormCheckbox setWidth(WidthType width) {
        this.checkbox.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    /**
     * 设置占位符（复选框无占位符，不做处理）。
     */
    @Override
    public ProFormCheckbox setPlaceholder(String placeholder) {
        return this;
    }

    @Override
    public ProFormCheckbox setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormCheckbox setDisabled(Boolean disabled) {
        this.checkbox.setDisabled(disabled);
        return this;
    }
}
