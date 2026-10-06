
package com.muyun.vaadin.antd.procomponents.form.slider;

import java.util.Map;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.form.common.CommonFormProps;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;
import com.muyun.vaadin.antd.slider.Slider;

/**
 * 滑动输入条表单字段。
 * <p>
 * 基于 antd Slider 的滑动输入条，支持单值/范围选择、自定义步长、刻度标记等， 值类型为 {@link Number}。
 */
public class ProFormSlider extends BaseFormItem<ProFormSlider, Number>
    implements CommonFormProps<ProFormSlider> {
    /** 内部滑动输入条组件 */
    Slider slider = new Slider();

    /**
     * 默认构造函数。
     */
    public ProFormSlider() {
        this.add(this.slider);
    }

    /**
     * 获取内部滑动输入条组件。
     */
    public Slider getField() {
        return this.slider;
    }

    /**
     * 设置最小值。
     */
    public ProFormSlider setMin(Number min) {
        this.slider.setMin(min);
        return this;
    }

    /**
     * 设置最大值。
     */
    public ProFormSlider setMax(Number max) {
        this.slider.setMax(max);
        return this;
    }

    /**
     * 设置步长。
     */
    public ProFormSlider setStep(Number step) {
        this.slider.setStep(step);
        return this;
    }

    /**
     * 设置是否为范围选择（双滑块）。
     */
    public ProFormSlider setRange(Boolean range) {
        this.slider.setRange(range);
        return this;
    }

    /**
     * 设置是否为垂直方向。
     */
    public ProFormSlider setVertical(Boolean vertical) {
        this.slider.setVertical(vertical);
        return this;
    }

    /**
     * 设置刻度标记。
     *
     * @param marks 值到标记文本的映射
     * @return 当前组件实例，支持链式调用
     */
    public ProFormSlider setMarks(Map<Number, String> marks) {
        this.slider.setMarks(marks);
        return this;
    }

    @Override
    public ProFormSlider setInitialValue(Number initialValue) {
        this.slider.setValue(initialValue);
        this.slider.setDefaultValue(initialValue);
        return this;
    }

    @Override
    public Double getValue() {
        return this.slider.getValue();
    }

    @Override
    public Double getEmptyValue() {
        return null;
    }

    @Override
    public ProFormSlider setWidth(String width) {
        this.slider.setReactStyle(new ReactStyle().setWidth(width));
        return this;
    }

    @Override
    public ProFormSlider setWidth(WidthType width) {
        this.slider.setReactStyle(new ReactStyle().setWidth(width.getValue()));
        return this;
    }

    /**
     * 设置占位符（滑动条无占位符，不做处理）。
     */
    @Override
    public ProFormSlider setPlaceholder(String placeholder) {
        return this;
    }

    @Override
    public ProFormSlider setReadonly(Boolean readonly) {
        return this;
    }

    @Override
    public ProFormSlider setDisabled(Boolean disabled) {
        this.slider.setDisabled(disabled);
        return this;
    }
}
