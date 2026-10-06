
package com.muyun.vaadin.antd.procomponents.form.common;

import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.procomponents.form.common.enums.WidthType;

/**
 * 通用表单字段属性接口。
 * <p>
 * 定义了 ProForm 系列表单字段组件通用的属性设置方法， 包括宽度、占位符、只读、禁用等，便于统一管理表单字段的公共配置。
 *
 * @param <T> 实现该接口的表单项类型，支持链式调用返回自身
 */
public interface CommonFormProps<T extends BaseFormItem<T, ?>> {

    /**
     * 默认占位符文本。
     */
    String DEFAULT_PLACEHOLDER = "请输入";

    /**
     * 空值显示文本。
     */
    String DEFAULT_EMPTY_TEXT = "-";

    /**
     * 设置字段宽度（自定义像素或百分比）。
     *
     * @param var1 宽度值
     * @return 当前表单项实例
     */
    T setWidth(String var1);

    /**
     * 设置字段宽度（预设尺寸）。
     *
     * @param var1 宽度枚举
     * @return 当前表单项实例
     */
    T setWidth(WidthType var1);

    /**
     * 设置占位符文本。
     *
     * @param var1 占位符文本
     * @return 当前表单项实例
     */
    T setPlaceholder(String var1);

    /**
     * 设置是否只读。
     *
     * @param var1 是否只读
     * @return 当前表单项实例
     */
    T setReadonly(Boolean var1);

    /**
     * 设置是否禁用。
     *
     * @param var1 是否禁用
     * @return 当前表单项实例
     */
    T setDisabled(Boolean var1);

    /**
     * 设置空值显示文本，默认不做处理。
     *
     * @param disabled 空值文本
     * @return 当前表单项实例
     */
    default T setEmptyText(String disabled) {
        return (T)this;
    }
}
