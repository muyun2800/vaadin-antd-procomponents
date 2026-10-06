
package com.muyun.vaadin.antd.procomponents.common.schema;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 值枚举类型。
 * <p>
 * 对应 Ant Design Pro Components 中 {@code valueEnum} 的单个枚举项， 用于描述某个字段值对应的显示文本、状态、颜色和是否禁用。
 * <p>
 * 常用于 ProTable、ProForm 等组件的字段值映射，将原始数据值渲染为带颜色的标签或选项。 序列化时忽略值为 null 的字段。
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ValueEnumType {
    /**
     * 显示文本。
     */
    String text;
    /**
     * 状态标识，如 {@code Success}、{@code Error}、{@code Processing}、{@code Warning}、{@code Default}。
     */
    String status;
    /**
     * 自定义颜色，优先级高于 status。
     */
    String color;
    /**
     * 是否禁用该选项。
     */
    Boolean disabled;

    /**
     * 默认构造函数。
     */
    public ValueEnumType() {}

    /**
     * 构造仅包含显示文本的枚举项。
     *
     * @param text 显示文本
     */
    public ValueEnumType(String text) {
        this.text = text;
    }

    /**
     * 构造包含显示文本和状态的枚举项。
     *
     * @param text 显示文本
     * @param status 状态标识
     */
    public ValueEnumType(String text, String status) {
        this.text = text;
        this.status = status;
    }

    /**
     * 构造包含显示文本、状态和禁用标记的枚举项。
     *
     * @param text 显示文本
     * @param status 状态标识
     * @param disabled 是否禁用
     */
    public ValueEnumType(String text, String status, Boolean disabled) {
        this.text = text;
        this.status = status;
        this.disabled = disabled;
    }

    /**
     * 构造包含显示文本、状态和颜色的枚举项。
     *
     * @param text 显示文本
     * @param status 状态标识
     * @param color 自定义颜色
     */
    public ValueEnumType(String text, String status, String color) {
        this.text = text;
        this.status = status;
        this.color = color;
    }

    /**
     * 构造包含全部属性的枚举项。
     *
     * @param text 显示文本
     * @param status 状态标识
     * @param color 自定义颜色
     * @param disabled 是否禁用
     */
    public ValueEnumType(String text, String status, String color, Boolean disabled) {
        this.text = text;
        this.status = status;
        this.color = color;
        this.disabled = disabled;
    }

}
