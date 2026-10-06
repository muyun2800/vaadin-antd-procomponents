
package com.muyun.vaadin.antd.procomponents.form.cascader;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.muyun.vaadin.antd.cascader.MultiCascader;
import com.muyun.vaadin.antd.cascader.props.CascaderOption;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;

/**
 * 级联选择表单字段（多选）。
 * <p>
 * 基于 antd Cascader 的多选级联选择器，值为多条选中路径的二维数组。
 *
 * @param <T> 选项值类型
 */
public class ProFormMultiCascader<T> extends BaseFormItem<ProFormMultiCascader<T>, List<List<T>>>
    implements CommonFormProps<ProFormMultiCascader<T>> {
    /** 内部多选级联选择组件 */
    MultiCascader<T> cascader;

    /** 选项值类型 */
    Class<T> valueType;

    /**
     * 构造多选级联选择字段。
     *
     * @param valueType 选项值类型
     */
    public ProFormMultiCascader(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        this.cascader = new MultiCascader<>(valueType);
        this.add(this.cascader);
    }

    /**
     * 获取内部多选级联选择组件。
     *
     * @return 多选级联选择组件
     */
    public MultiCascader<T> getField() {
        return this.cascader;
    }

    @Override
    public ProFormMultiCascader<T> setWidth(String width) {
        this.cascader.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormMultiCascader<T> setWidth(WidthType width) {
        this.cascader.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormMultiCascader<T> setPlaceholder(String placeholder) {
        this.cascader.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormMultiCascader<T> setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormMultiCascader<T> setDisabled(Boolean disabled) {
        this.cascader.setDisabled(disabled);
        return this;
    }

    @Override
    public void setValue(List<List<T>> value) {
        this.cascader.setValue(value);
    }

    @Override
    public List<List<T>> getValue() {
        return this.cascader.getValue();
    }

    /**
     * 通过 valueEnum 映射设置选项。
     *
     * @param valueEnumMap 值到枚举配置的映射
     * @return 当前组件实例，支持链式调用
     */
    public ProFormMultiCascader<T> setValueEnum(Map<T, ValueEnumType> valueEnumMap) {
        List<CascaderOption<T>> options = valueEnumMap.entrySet().stream().map(entry -> {
            CascaderOption<T> option = new CascaderOption<>();
            option.setValue(entry.getKey());
            option.setLabel(entry.getValue().getText());
            return option;
        }).toList();
        this.cascader.setOptions(options);
        return this;
    }
}
