
package com.muyun.vaadin.antd.procomponents.form.money;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Locale;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.inputnumber.InputNumber;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;

/**
 * 金额输入表单字段。
 * <p>
 * 基于 antd InputNumber 的金额输入框，自动根据 {@link Locale} 添加货币符号前缀， 支持自定义符号、千分位格式化。
 */
public class ProFormMoney extends BaseFormItem<ProFormMoney, BigDecimal>
    implements CommonFormProps<ProFormMoney> {
    /** 货币区域设置 */
    private Locale locale;
    /** 内部数字输入框组件 */
    InputNumber<BigDecimal> inputNumber = new InputNumber<>(BigDecimal.class);
    /** 是否显示货币符号，默认 true */
    private boolean showMoneySymbol = true;
    /** 自定义货币符号，为 null 时使用 locale 默认符号 */
    private String customSymbol = null;

    /**
     * 默认构造函数。
     * <p>
     * 使用父组件的 locale 初始化货币符号， 并设置千分位格式化（formatter）与去逗号解析（parser）脚本。
     */
    public ProFormMoney() {
        this.setLocale(super.getLocale());
        this.inputNumber.setFormatterScript("(value) => {\n    return new Intl.NumberFormat().format(value);\n}\n");
        this.inputNumber.setParserScript(
            "(value) => {\n    const newValue = value.replace(\n        new RegExp(`(,*)`, 'g'),\n        '',\n    )\n    return newValue;\n}\n");
        this.add(this.inputNumber);
    }

    /**
     * 获取内部数字输入框组件。
     *
     * @return 数字输入框组件
     */
    public InputNumber<BigDecimal> getField() {
        return this.inputNumber;
    }

    @Override
    public ProFormMoney setPlaceholder(String placeholder) {
        this.inputNumber.setPlaceholder(placeholder);
        return this;
    }

    /**
     * 设置最小值。
     *
     * @param min 最小值
     * @return 当前组件实例，支持链式调用
     */
    public ProFormMoney setMin(BigDecimal min) {
        this.inputNumber.setMin(min);
        return this;
    }

    /**
     * 设置最大值。
     *
     * @param max 最大值
     * @return 当前组件实例，支持链式调用
     */
    public ProFormMoney setMax(BigDecimal max) {
        this.inputNumber.setMax(max);
        return this;
    }

    @Override
    public ProFormMoney setWidth(String width) {
        this.inputNumber.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormMoney setWidth(WidthType width) {
        this.inputNumber.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    @Override
    public ProFormMoney setInitialValue(BigDecimal initialValue) {
        this.inputNumber.setDefaultValue(initialValue);
        this.inputNumber.setValue(initialValue);
        return this;
    }

    @Override
    public BigDecimal getValue() {
        return this.inputNumber.getValue();
    }

    @Override
    public ProFormMoney setReadonly(Boolean readonly) {
        this.inputNumber.setReadOnly(readonly);
        return this;
    }

    @Override
    public ProFormMoney setDisabled(Boolean disabled) {
        this.inputNumber.setDisabled(disabled);
        return this;
    }

    /**
     * 设置货币区域，自动更新货币符号。
     *
     * @param locale 货币区域
     * @return 当前组件实例，支持链式调用
     */
    public ProFormMoney setLocale(Locale locale) {
        this.locale = locale;
        this.updateMoneySymbol();
        return this;
    }

    /**
     * 设置自定义货币符号。
     *
     * @param customSymbol 自定义符号
     * @return 当前组件实例，支持链式调用
     */
    public ProFormMoney setCustomSymbol(String customSymbol) {
        this.customSymbol = customSymbol;
        this.updateMoneySymbol();
        return this;
    }

    /**
     * 设置是否显示货币符号。
     *
     * @param moneySymbol 是否显示
     * @return 当前组件实例，支持链式调用
     */
    public ProFormMoney setMoneySymbol(boolean moneySymbol) {
        this.showMoneySymbol = moneySymbol;
        this.updateMoneySymbol();
        return this;
    }

    /**
     * 根据当前配置更新输入框前缀的货币符号。
     */
    private void updateMoneySymbol() {
        if (!this.showMoneySymbol) {
            this.inputNumber.setPrefix("");
        } else if (this.customSymbol != null) {
            this.inputNumber.setPrefix(this.customSymbol);
        } else {
            Currency currency = Currency.getInstance(this.locale);
            String currencySymbol = currency.getSymbol(this.locale);
            this.inputNumber.setPrefix(currencySymbol);
        }
    }
}
