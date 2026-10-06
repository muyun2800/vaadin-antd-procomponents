
package com.muyun.vaadin.antd.procomponents.form.segmented;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;
import com.muyun.vaadin.antd.segmented.Segmented;
import com.muyun.vaadin.antd.segmented.props.SegmentedOption;

/**
 * 分段控制器表单字段。
 * <p>
 * 基于 antd Segmented 的分段选择器，适用于少量选项的互斥选择。
 *
 * @param <T> 选项值类型
 */
public class ProFormSegmented<T> extends BaseFormItem<ProFormSegmented<T>, T>
    implements CommonFormProps<ProFormSegmented<T>> {
    /** 内部分段控制器组件 */
    Segmented<T> segmented;
    /** 选项值类型 */
    Class<T> valueType;

    /**
     * 构造分段控制器字段。
     *
     * @param valueType 选项值类型
     */
    public ProFormSegmented(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        this.segmented = new Segmented<>(valueType);
        this.add(this.segmented);
    }

    /**
     * 获取内部分段控制器组件。
     *
     * @return 分段控制器组件
     */
    public Segmented<T> getField() {
        return this.segmented;
    }

    @Override
    public ProFormSegmented<T> setWidth(String width) {
        this.segmented.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormSegmented<T> setWidth(WidthType width) {
        this.segmented.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    /**
     * 设置占位符（分段控制器无占位符，不做处理）。
     */
    @Override
    public ProFormSegmented<T> setPlaceholder(String placeholder) {
        return this;
    }

    @Override
    public ProFormSegmented<T> setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormSegmented<T> setDisabled(Boolean disabled) {
        this.segmented.setDisabled(disabled);
        return this;
    }

    @Override
    public void setValue(T value) {
        this.segmented.setValue(value);
    }

    @Override
    public T getValue() {
        return this.segmented.getValue();
    }

    @Override
    public ProFormSegmented<T> setInitialValue(T initialValue) {
        this.segmented.setDefaultValue(initialValue);
        this.segmented.setValue(initialValue);
        return this;
    }

    /**
     * 通过 valueEnum 映射设置选项。
     *
     * @param valueEnumMap 值到枚举配置的映射
     * @return 当前组件实例，支持链式调用
     */
    public ProFormSegmented<T> setValueEnum(Map<T, ValueEnumType> valueEnumMap) {
        List<SegmentedOption<T>> options = valueEnumMap.entrySet().stream().map(entry -> {
            SegmentedOption<T> option = new SegmentedOption<>();
            option.setValue(entry.getKey());
            option.setLabel(entry.getValue().getText());
            return option;
        }).toList();
        this.segmented.setOptions(options);
        return this;
    }
}
