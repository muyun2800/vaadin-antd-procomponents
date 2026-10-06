
package com.muyun.vaadin.antd.procomponents.form.treeselect;

import java.util.Objects;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;
import com.muyun.vaadin.antd.treeselect.TreeSelect;

/**
 * 树形选择表单字段（单选）。
 * <p>
 * 基于 antd TreeSelect 的单选树形选择器，适用于层级数据选择。
 *
 * @param <T> 选项值类型
 */
public class ProFormTreeSelect<T> extends BaseFormItem<ProFormTreeSelect<T>, T>
    implements CommonFormProps<ProFormTreeSelect<T>> {
    /** 内部树形选择组件 */
    TreeSelect<T> treeSelect;

    /** 选项值类型 */
    Class<T> valueType;

    /**
     * 构造单选树形选择字段。
     *
     * @param valueType 选项值类型
     */
    public ProFormTreeSelect(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        this.treeSelect = new TreeSelect<>(valueType);
        this.treeSelect.setAllowClear(Boolean.valueOf(true));
        this.add(this.treeSelect);
    }

    /**
     * 获取内部树形选择组件。
     *
     * @return 树形选择组件
     */
    public TreeSelect<T> getField() {
        return this.treeSelect;
    }

    @Override
    public ProFormTreeSelect<T> setWidth(String width) {
        this.treeSelect.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormTreeSelect<T> setWidth(WidthType width) {
        this.treeSelect.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormTreeSelect<T> setPlaceholder(String placeholder) {
        this.treeSelect.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormTreeSelect<T> setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormTreeSelect<T> setDisabled(Boolean disabled) {
        this.treeSelect.setDisabled(disabled);
        return this;
    }

    @Override
    public ProFormTreeSelect<T> setLabel(String label) {
        super.setLabel(label);
        return this;
    }

    @Override
    public ProFormTreeSelect<T> setName(String name) {
        super.setName(name);
        return this;
    }

    @Override
    public void setValue(T value) {
        this.treeSelect.setValue(value);
    }

    @Override
    public T getValue() {
        return this.treeSelect.getValue();
    }

    @Override
    public ProFormTreeSelect<T> setInitialValue(T initialValue) {
        this.treeSelect.setDefaultValue(initialValue);
        this.treeSelect.setValue(initialValue);
        return this;
    }
}
