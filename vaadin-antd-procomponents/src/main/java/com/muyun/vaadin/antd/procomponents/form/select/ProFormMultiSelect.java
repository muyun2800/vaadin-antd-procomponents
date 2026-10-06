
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
import com.muyun.vaadin.antd.select.MultiSelect;
import com.muyun.vaadin.antd.select.enums.SelectMode;
import com.muyun.vaadin.antd.select.props.SelectOption;

/**
 * 下拉选择表单字段（多选）。
 * <p>
 * 基于 antd Select（tags 模式）的多选下拉框，支持通过 options 或 valueEnum 配置选项。
 *
 * @param <T> 选项值类型
 */
public class ProFormMultiSelect<T> extends BaseFormItem<ProFormMultiSelect<T>, List<T>>
    implements CommonFormProps<ProFormMultiSelect<T>> {
    /** 内部多选下拉组件 */
    MultiSelect<T> multiSelect;
    /** 选项值类型 */
    Class<T> valueType;

    /**
     * 构造多选下拉字段。
     *
     * @param valueType 选项值类型
     */
    public ProFormMultiSelect(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        this.multiSelect = new MultiSelect<>(valueType);
        this.multiSelect.setAllowClear(Boolean.valueOf(true));
        this.multiSelect.setMode(SelectMode.TAGS);
        this.add(this.multiSelect);
        this.setWidth("100%");
    }

    /**
     * 获取内部多选下拉组件。
     *
     * @return 多选下拉组件
     */
    public MultiSelect<T> getField() {
        return this.multiSelect;
    }

    @Override
    public ProFormMultiSelect<T> setWidth(String width) {
        this.multiSelect.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormMultiSelect<T> setWidth(WidthType width) {
        this.multiSelect.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormMultiSelect<T> setPlaceholder(String placeholder) {
        this.multiSelect.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormMultiSelect<T> setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormMultiSelect<T> setDisabled(Boolean disabled) {
        this.multiSelect.setDisabled(disabled);
        return this;
    }

    @Override
    public void setValue(List<T> value) {
        this.multiSelect.setValue(value);
    }

    @Override
    public List<T> getValue() {
        return this.multiSelect.getValue();
    }

    @Override
    public ProFormMultiSelect<T> setInitialValue(List<T> initialValue) {
        this.multiSelect.setDefaultValue(initialValue);
        this.multiSelect.setValue(initialValue);
        return this;
    }

    /**
     * 设置可选项列表。
     *
     * @param options 选项集合
     * @return 当前组件实例，支持链式调用
     */
    public ProFormMultiSelect<T> setOptions(Collection<SelectOption<T>> options) {
        this.multiSelect.setOptions(options);
        return this;
    }

    /**
     * 通过 valueEnum 映射设置选项。
     *
     * @param valueEnumMap 值到枚举配置的映射
     * @return 当前组件实例，支持链式调用
     */
    public ProFormMultiSelect<T> setValueEnum(Map<T, ValueEnumType> valueEnumMap) {
        List<SelectOption<T>> options = valueEnumMap.entrySet().stream().map(entry -> {
            SelectOption<T> option = new SelectOption<>();
            option.setValue(entry.getKey());
            option.setLabel(entry.getValue().getText());
            return option;
        }).toList();
        this.multiSelect.setOptions(options);
        return this;
    }
}
