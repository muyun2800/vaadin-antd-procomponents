
package com.muyun.vaadin.antd.procomponents.form.text;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.input.InputPassword;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;

/**
 * 密码输入表单字段。
 * <p>
 * 基于 antd InputPassword 的密码输入框，支持显示/隐藏密码切换。
 */
public class ProFormPassword extends BaseFormItem<ProFormPassword, String>
    implements CommonFormProps<ProFormPassword> {
    /** 内部密码输入框组件 */
    InputPassword input1 = new InputPassword();

    /**
     * 默认构造函数。
     */
    public ProFormPassword() {
        this.add(this.input1);
    }

    @Override
    public ProFormPassword setLabel(String label) {
        super.setLabel(label);
        return this;
    }

    @Override
    public ProFormPassword setName(String name) {
        super.setName(name);
        return this;
    }

    @Override
    public ProFormPassword setWidth(String width) {
        this.input1.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormPassword setWidth(WidthType width) {
        this.input1.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormPassword setPlaceholder(String placeholder) {
        this.input1.setPlaceholder(placeholder);
        return this;
    }

    /**
     * 设置只读（该组件不支持只读，返回 null）。
     */
    @Override
    public ProFormPassword setReadonly(Boolean readonly) {
        return null;
    }

    @Override
    public ProFormPassword setDisabled(Boolean disabled) {
        this.input1.setDisabled(disabled);
        return this;
    }

    @Override
    public ProFormPassword setInitialValue(String initialValue) {
        this.input1.setDefaultValue(initialValue);
        this.input1.setValue(initialValue);
        return this;
    }

    @Override
    public void setValue(String value) {
        this.input1.setValue(value);
    }

    /**
     * 获取内部密码输入框组件。
     *
     * @return 密码输入框组件
     */
    public InputPassword getField() {
        return this.input1;
    }
}
