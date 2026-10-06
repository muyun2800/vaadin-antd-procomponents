
package com.muyun.vaadin.antd.procomponents.form.radio;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.enums.Layout;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;
import com.muyun.vaadin.antd.radio.RadioGroup;
import com.muyun.vaadin.antd.radio.enums.RadioGroupOptionType;
import com.muyun.vaadin.antd.radio.props.RadioOption;

/**
 * 单选框组表单字段。
 * <p>
 * 基于 antd Radio.Group 的单选框组，值类型为 {@code T}，支持普通/按钮样式及横向/纵向布局。
 *
 * @param <T> 选项值类型
 */
public class ProFormRadioGroup<T> extends BaseFormItem<ProFormRadioGroup<T>, T>
    implements CommonFormProps<ProFormRadioGroup<T>> {
    /** 内部单选框组组件 */
    RadioGroup<T> radioGroup;
    /** 选项值类型 */
    private final Class<T> valueType;

    /**
     * 构造单选框组字段。
     *
     * @param valueTypeParam 选项值类型
     */
    public ProFormRadioGroup(Class<T> valueTypeParam) {
        this.valueType = Objects.requireNonNull(valueTypeParam);
        this.radioGroup = new RadioGroup<>(valueType);
        this.add(this.radioGroup);
    }

    /**
     * 获取内部单选框组组件。
     */
    public RadioGroup<T> getField() {
        return this.radioGroup;
    }

    @Override
    public ProFormRadioGroup<T> setWidth(String width) {
        this.radioGroup.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormRadioGroup<T> setWidth(WidthType width) {
        this.radioGroup.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormRadioGroup<T> setPlaceholder(String placeholder) {
        return this;
    }

    @Override
    public ProFormRadioGroup<T> setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormRadioGroup<T> setDisabled(Boolean disabled) {
        this.radioGroup.setDisabled(disabled);
        return this;
    }

    /**
     * 设置布局方向（横向/纵向）。
     */
    public ProFormRadioGroup<T> setLayout(Layout value) {
        this.radioGroup.setLayout(value);
        return this;
    }

    @Override
    public void setValue(T value) {
        this.radioGroup.setValue(value);
    }

    @Override
    public T getValue() {
        return this.radioGroup.getValue();
    }

    @Override
    public ProFormRadioGroup<T> setInitialValue(T initialValue) {
        this.radioGroup.setDefaultValue(initialValue);
        this.radioGroup.setValue(initialValue);
        return this;
    }

    /**
     * 设置可选项列表。
     */
    public ProFormRadioGroup<T> setOptions(Collection<RadioOption<T>> options) {
        this.radioGroup.setOptions(options);
        return this;
    }

    /**
     * 通过 valueEnum 映射设置选项。
     */
    public ProFormRadioGroup<T> setValueEnum(Map<T, ValueEnumType> valueEnumMap) {
        List<RadioOption<T>> options = valueEnumMap.entrySet().stream().map(entry -> {
            RadioOption<T> option = new RadioOption<>();
            option.setValue(entry.getKey());
            option.setLabel((entry.getValue()).getText());
            return option;
        }).toList();
        this.radioGroup.setOptions(options);
        return this;
    }

    /**
     * 设置单选框样式（普通/按钮）。
     *
     * @param radioType 单选框样式
     * @return 当前组件实例，支持链式调用
     */
    public ProFormRadioGroup<T> setRadioType(RadioGroupOptionType radioType) {
        this.radioGroup.setOptionType(radioType);
        return this;
    }
}
