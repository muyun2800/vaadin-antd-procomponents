
package com.muyun.vaadin.antd.procomponents.form.text;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.input.Input;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;

/**
 * 文本输入表单字段。
 * <p>
 * 基于 antd Input 的单行文本输入框，支持宽度、占位符、只读、禁用等通用配置。
 */
public class ProFormText extends BaseFormItem<ProFormText, String>
    implements CommonFormProps<ProFormText> {
    /** 内部输入框组件 */
    Input input1 = new Input();

    /**
     * 默认构造函数，启用输入框可清除。
     */
    public ProFormText() {
        this.input1.setAllowClear(Boolean.valueOf(true));
        this.add(this.input1);
    }

    /**
     * 获取内部输入框组件。
     *
     * @return 输入框组件
     */
    public Input getField() {
        return this.input1;
    }

    @Override
    public ProFormText setWidth(String width) {
        this.input1.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormText setWidth(WidthType width) {
        this.input1.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormText setPlaceholder(String placeholder) {
        this.input1.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormText setReadonly(Boolean readonly) {
        this.input1.setReadOnly(readonly);
        return this;
    }

    @Override
    public ProFormText setDisabled(Boolean disabled) {
        this.input1.setDisabled(disabled);
        return this;
    }

    @Override
    public ProFormText setInitialValue(String initialValue) {
        this.input1.setDefaultValue(initialValue);
        this.input1.setValue(initialValue);
        return this;
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.input1.setReadOnly(Boolean.valueOf(readOnly));
    }
}
