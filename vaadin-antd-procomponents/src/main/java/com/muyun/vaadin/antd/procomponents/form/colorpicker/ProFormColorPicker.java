
package com.muyun.vaadin.antd.procomponents.form.colorpicker;

import com.muyun.vaadin.antd.colorpicker.ColorPicker;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;

/**
 * 颜色选择表单字段。
 * <p>
 * 基于 antd ColorPicker 的颜色选择器，值类型为颜色字符串（如 {@code #1677ff}）。
 */
public class ProFormColorPicker extends BaseFormItem<ProFormColorPicker, String>
    implements CommonFormProps<ProFormColorPicker> {
    /**
     * 内部颜色选择器组件
     */
    ColorPicker colorPicker = new ColorPicker();

    /**
     * 默认构造函数。
     */
    public ProFormColorPicker() {
        this.add(this.colorPicker);
    }

    /**
     * 获取内部颜色选择器组件。
     */
    public ColorPicker getField() {
        return this.colorPicker;
    }

    @Override
    public ProFormColorPicker setInitialValue(String initialValue) {
        this.colorPicker.setValue(initialValue);
        this.colorPicker.setDefaultValue(initialValue);
        return this;
    }

    @Override
    public String getValue() {
        return this.colorPicker.getValue();
    }

    @Override
    public ProFormColorPicker setWidth(String width) {
        this.colorPicker.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormColorPicker setWidth(WidthType width) {
        this.colorPicker.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    /**
     * 设置占位符（颜色选择器无占位符，不做处理）。
     */
    @Override
    public ProFormColorPicker setPlaceholder(String placeholder) {
        return this;
    }

    @Override
    public ProFormColorPicker setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormColorPicker setDisabled(Boolean disabled) {
        this.colorPicker.setDisabled(disabled);
        return this;
    }
}
