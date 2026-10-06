
package com.muyun.vaadin.antd.procomponents.form.cascader;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.muyun.vaadin.antd.cascader.Cascader;
import com.muyun.vaadin.antd.cascader.props.CascaderOption;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;

/**
 * 级联选择表单字段（单选）。
 * <p>
 * 基于 antd Cascader 的级联选择器，适用于省市区等层级联动选择，值为选中路径数组。
 *
 * @param <T> 选项值类型
 */
public class ProFormCascader<T> extends BaseFormItem<ProFormCascader<T>, List<T>>
    implements CommonFormProps<ProFormCascader<T>> {
    /**
     * 内部级联选择组件
     */
    Cascader<T> cascader;

    /**
     * 选项值类型
     */
    Class<T> valueType;

    /**
     * 构造单选级联选择字段。
     *
     * @param valueType 选项值类型
     */
    public ProFormCascader(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        this.cascader = new Cascader<>(valueType);
        this.add(this.cascader);
    }

    /**
     * 获取内部级联选择组件。
     *
     * @return 级联选择组件
     */
    public Cascader<T> getField() {
        return this.cascader;
    }

    @Override
    public ProFormCascader<T> setWidth(String width) {
        this.cascader.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormCascader<T> setWidth(WidthType width) {
        this.cascader.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormCascader<T> setPlaceholder(String placeholder) {
        this.cascader.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public ProFormCascader<T> setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormCascader<T> setDisabled(Boolean disabled) {
        this.cascader.setDisabled(disabled);
        return this;
    }

    @Override
    public void setValue(List<T> value) {
        this.cascader.setValue(value);
    }

    @Override
    public List<T> getValue() {
        return this.cascader.getValue();
    }

    /**
     * 通过 valueEnum 映射设置选项。
     *
     * @param valueEnumMap 值到枚举配置的映射
     * @return 当前组件实例，支持链式调用
     */
    public ProFormCascader<T> setValueEnum(Map<T, ValueEnumType> valueEnumMap) {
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
