
package com.muyun.vaadin.antd.procomponents.form.treeselect;

import java.util.List;
import java.util.Objects;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;
import com.muyun.vaadin.antd.treeselect.MultiTreeSelect;

/**
 * 树形选择表单字段（多选）。
 * <p>
 * 基于 antd TreeSelect 的多选树形选择器，适用于层级数据多选。
 *
 * @param <T> 选项值类型
 */
public class ProFormMultiTreeSelect<T> extends BaseFormItem<ProFormMultiTreeSelect<T>, List<T>>
    implements CommonFormProps<ProFormMultiTreeSelect<T>> {
    /** 内部多选树形选择组件 */
    MultiTreeSelect<T> multiTreeSelect;

    /** 选项值类型 */
    Class<T> valueType;

    /**
     * 构造多选树形选择字段。
     *
     * @param valueType 选项值类型
     */
    public ProFormMultiTreeSelect(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        this.multiTreeSelect = new MultiTreeSelect<>(valueType);
        this.multiTreeSelect.setAllowClear(Boolean.valueOf(true));
        this.add(this.multiTreeSelect);
    }

    /**
     * 获取内部多选树形选择组件。
     *
     * @return 多选树形选择组件
     */
    public MultiTreeSelect<T> getField() {
        return this.multiTreeSelect;
    }

    @Override
    public ProFormMultiTreeSelect<T> setWidth(String width) {
        this.multiTreeSelect.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormMultiTreeSelect<T> setWidth(WidthType width) {
        this.multiTreeSelect.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormMultiTreeSelect<T> setPlaceholder(String placeholder) {
        this.multiTreeSelect.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormMultiTreeSelect<T> setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormMultiTreeSelect<T> setDisabled(Boolean disabled) {
        this.multiTreeSelect.setDisabled(disabled);
        return this;
    }

    @Override
    public ProFormMultiTreeSelect<T> setLabel(String label) {
        super.setLabel(label);
        return this;
    }

    @Override
    public ProFormMultiTreeSelect<T> setName(String name) {
        super.setName(name);
        return this;
    }

    @Override
    public void setValue(List<T> value) {
        this.multiTreeSelect.setValue(value);
    }

    @Override
    public List<T> getValue() {
        return this.multiTreeSelect.getValue();
    }

    @Override
    public ProFormMultiTreeSelect<T> setInitialValue(List<T> initialValue) {
        this.multiTreeSelect.setDefaultValue(initialValue);
        this.multiTreeSelect.setValue(initialValue);
        return this;
    }
}
