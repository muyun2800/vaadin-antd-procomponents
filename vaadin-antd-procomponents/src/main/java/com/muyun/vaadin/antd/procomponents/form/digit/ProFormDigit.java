
package com.muyun.vaadin.antd.procomponents.form.digit;

import java.util.Objects;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;

/**
 * 数字输入表单字段。
 * <p>
 * 基于 antd InputNumber 的数字输入框，支持指定数值类型（Integer、Long、BigDecimal 等）。
 *
 * @param <T> 数值类型
 */
public class ProFormDigit<T extends Number> extends BaseFormItem<ProFormDigit<T>, T>
    implements CommonFormProps<ProFormDigit<T>> {
    /** 内部数字输入框组件 */
    InputNumber<T> inputNumber;

    /** 数值类型 */
    Class<T> valueType;

    /**
     * 构造数字输入字段。
     *
     * @param valueType 数值类型
     */
    public ProFormDigit(Class<T> valueType) {
        this.valueType = Objects.requireNonNull(valueType);
        this.inputNumber = new InputNumber<>(valueType);
        this.add(this.inputNumber);
    }

    /**
     * 获取内部数字输入框组件。
     *
     * @return 数字输入框组件
     */
    public InputNumber<T> getField() {
        return this.inputNumber;
    }

    @Override
    public ProFormDigit<T> setPlaceholder(String placeholder) {
        this.inputNumber.setPlaceholder(placeholder);
        return this;
    }

    @Override
    public T getValue() {
        return this.inputNumber.getValue();
    }

    @Override
    public ProFormDigit<T> setWidth(String width) {
        this.inputNumber.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormDigit<T> setWidth(WidthType width) {
        this.inputNumber.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormDigit<T> setInitialValue(T initialValue) {
        this.inputNumber.setDefaultValue(initialValue);
        this.inputNumber.setValue(initialValue);
        return this;
    }

    @Override
    public ProFormDigit<T> setReadonly(Boolean readonly) {
        this.inputNumber.setReadOnly(readonly);
        return this;
    }

    @Override
    public ProFormDigit<T> setDisabled(Boolean disabled) {
        this.inputNumber.setDisabled(disabled);
        return this;
    }

    /**
     * 设置数值精度（小数位数）。
     *
     * @param disabled 小数位数
     * @return 当前组件实例，支持链式调用
     */
    public ProFormDigit<T> setPrecision(int disabled) {
        this.inputNumber.setPrecision(Integer.valueOf(disabled));
        return this;
    }
}
