
package com.muyun.vaadin.antd.procomponents.form.checkbox;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.muyun.vaadin.antd.checkbox.CheckboxGroup;
import com.muyun.vaadin.antd.checkbox.props.CheckboxOption;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Layout;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;

/**
 * 复选框组表单字段。
 * <p>
 * 基于 antd Checkbox.Group 的复选框组，值类型为 {@code List<T>}，支持横向/纵向布局。
 *
 * @param <T> 选项值类型
 */
public class ProFormCheckboxGroup<T> extends BaseFormItem<ProFormCheckboxGroup<T>, List<T>>
    implements CommonFormProps<ProFormCheckboxGroup<T>> {

    /**
     * 内部复选框组组件
     */
    CheckboxGroup<T> checkGroup;
    /**
     * 选项值类型
     */
    Class<T> valueType;

    /**
     * 构造复选框组字段。
     *
     * @param valueType 选项值类型
     */
    public ProFormCheckboxGroup(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        this.checkGroup = new CheckboxGroup<>(valueType);
        this.add(this.checkGroup);
    }

    /**
     * 获取内部复选框组组件。
     */
    public CheckboxGroup<T> getField() {
        return this.checkGroup;
    }

    @Override
    public ProFormCheckboxGroup<T> setWidth(String width) {
        this.checkGroup.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormCheckboxGroup<T> setWidth(WidthType width) {
        this.checkGroup.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormCheckboxGroup<T> setPlaceholder(String placeholder) {
        return this;
    }

    @Override
    public ProFormCheckboxGroup<T> setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormCheckboxGroup<T> setDisabled(Boolean disabled) {
        this.checkGroup.setDisabled(disabled);
        return this;
    }

    /**
     * 设置布局方向（横向/纵向）。
     *
     * @param value 布局方向
     * @return 当前组件实例，支持链式调用
     */
    public ProFormCheckboxGroup<T> setLayout(Layout value) {
        this.checkGroup.setLayout(value);
        return this;
    }

    @Override
    public void setValue(List<T> value) {
        this.checkGroup.setValue(value);
    }

    @Override
    public List<T> getValue() {
        return this.checkGroup.getValue();
    }

    @Override
    public ProFormCheckboxGroup<T> setInitialValue(List<T> initialValue) {
        this.checkGroup.setDefaultValue(initialValue);
        this.checkGroup.setValue(initialValue);
        return this;
    }

    /**
     * 设置可选项列表。
     */
    public ProFormCheckboxGroup<T> setOptions(Collection<CheckboxOption<T>> options) {
        this.checkGroup.setOptions(options);
        return this;
    }

    /**
     * 通过 valueEnum 映射设置选项。
     */
    public ProFormCheckboxGroup<T> setValueEnum(Map<T, ValueEnumType> valueEnumMap) {
        List<CheckboxOption<T>> options = valueEnumMap.entrySet().stream().map(entry -> {
            CheckboxOption<T> option = new CheckboxOption<>();
            option.setValue(entry.getKey());
            option.setLabel(entry.getValue().getText());
            return option;
        }).toList();
        this.checkGroup.setOptions(options);
        return this;
    }
}
