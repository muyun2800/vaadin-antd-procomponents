
package com.muyun.vaadin.antd.procomponents.form.text;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.input.InputTextArea;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;

/**
 * 多行文本输入表单字段。
 * <p>
 * 基于 antd Input.TextArea 的多行文本输入框。
 */
public class ProFormTextArea extends BaseFormItem<ProFormTextArea, String>
    implements CommonFormProps<ProFormTextArea> {
    /** 内部多行文本输入框组件 */
    InputTextArea input1 = new InputTextArea();

    /**
     * 默认构造函数，启用可清除。
     */
    public ProFormTextArea() {
        this.input1.setAllowClear(Boolean.valueOf(true));
        this.add(this.input1);
    }

    /**
     * 获取内部多行文本输入框组件。
     *
     * @return 多行文本输入框组件
     */
    public InputTextArea getField() {
        return this.input1;
    }

    @Override
    public ProFormTextArea setWidth(String width) {
        this.input1.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormTextArea setWidth(WidthType width) {
        this.input1.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormTextArea setPlaceholder(String placeholder) {
        this.input1.setPlaceholder(placeholder);
        return this;
    }

    /**
     * 设置只读（该组件不支持只读，返回 null）。
     */
    @Override
    public ProFormTextArea setReadonly(Boolean readonly) {
        return null;
    }

    @Override
    public ProFormTextArea setDisabled(Boolean disabled) {
        this.input1.setDisabled(disabled);
        return this;
    }

    @Override
    public String getValue() {
        return this.input1.getValue();
    }

    @Override
    public ProFormTextArea setInitialValue(String initialValue) {
        this.input1.setDefaultValue(initialValue);
        this.input1.setValue(initialValue);
        return this;
    }
}
