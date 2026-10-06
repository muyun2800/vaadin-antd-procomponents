
package com.muyun.vaadin.antd.procomponents.form.select;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;
import com.muyun.vaadin.antd.select.Select;
import com.muyun.vaadin.antd.select.props.SelectOption;

/**
 * 下拉选择表单字段（单选）。
 * <p>
 * 基于 antd Select 的单选下拉框，支持通过 options 或 valueEnum 配置选项。
 *
 * @param <T> 选项值类型
 */
public class ProFormSelect<T> extends BaseFormItem<ProFormSelect<T>, T> implements CommonFormProps<ProFormSelect<T>> {
    /** 内部下拉选择组件 */
    Select<T> select;
    /** 选项值类型 */
    Class<T> valueType;

    /**
     * 构造单选下拉字段。
     *
     * @param valueType 选项值类型
     */
    public ProFormSelect(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        this.select = new Select<>(valueType);
        this.select.setAllowClear(Boolean.valueOf(true));
        this.add(this.select);
        this.setWidth("100%");
    }

    /**
     * 获取内部下拉选择组件。
     *
     * @return 下拉选择组件
     */
    public Select<T> getField() {
        return this.select;
    }

    @Override
    public ProFormSelect<T> setWidth(String width) {
        this.select.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormSelect<T> setWidth(WidthType width) {
        this.select.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormSelect<T> setPlaceholder(String placeholder) {
        this.select.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormSelect<T> setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormSelect<T> setDisabled(Boolean disabled) {
        this.select.setDisabled(disabled);
        return this;
    }

    @Override
    public void setValue(T value) {
        this.select.setValue(value);
    }

    @Override
    public T getValue() {
        return this.select.getValue();
    }

    @Override
    public ProFormSelect<T> setInitialValue(T initialValue) {
        this.select.setDefaultValue(initialValue);
        this.select.setValue(initialValue);
        return this;
    }

    /**
     * 设置可选项列表。
     *
     * @param options 选项集合
     * @return 当前组件实例，支持链式调用
     */
    public ProFormSelect<T> setOptions(Collection<SelectOption<T>> options) {
        this.select.setOptions(options);
        return this;
    }

    /**
     * 通过 valueEnum 映射设置选项。
     *
     * @param valueEnumMap 值到枚举配置的映射
     * @return 当前组件实例，支持链式调用
     */
    public ProFormSelect<T> setValueEnum(Map<T, ValueEnumType> valueEnumMap) {
        List<SelectOption<T>> options = valueEnumMap.entrySet().stream().map(entry -> {
            SelectOption<T> option = new SelectOption<>();
            option.setValue(entry.getKey());
            option.setLabel(entry.getValue().getText());
            return option;
        }).toList();
        this.select.setOptions(options);
        return this;
    }
}
