
package com.muyun.vaadin.antd.procomponents.form.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 表单字段宽度预设枚举。
 * <p>
 * 提供从 XS 到 XL 五档预设宽度，通过 {@link JsonValue} 序列化为对应的像素值字符串， 用于快速设置表单字段的宽度。
 */
public enum WidthType implements IEnum<String> {
    /** 超小宽度，104px */
    XS("104px", "xs"),
    /** 小宽度，216px */
    SM("216px", "s"),
    /** 中等宽度，328px */
    MD("328px", "md"),
    /** 大宽度，440px */
    LG("440px", "lg"),
    /** 超大宽度，552px */
    XL("552px", "xl");

    private static final long serialVersionUID = 1L;
    /**
     * 预设标识，如 xs、md、xl。
     */
    private final String label;
    /**
     * 对应的像素宽度值。
     */
    private final String value;

    /**
     * 构造宽度枚举。
     *
     * @param value 像素宽度值
     * @param label 预设标识
     */
    WidthType(String value, String label) {
        this.value = value;
        this.label = label;
    }

    /**
     * 获取像素宽度值，序列化时使用。
     *
     * @return 像素宽度值
     */
    @JsonValue
    public String getValue() {
        return this.value;
    }

    /**
     * 根据像素宽度值反序列化为枚举实例。
     *
     * @param value 像素宽度值
     * @return 对应的枚举实例
     */
    @JsonCreator
    public static WidthType fromValue(String value) {
        return IEnum.fromValue(value, WidthType.class);
    }
}
