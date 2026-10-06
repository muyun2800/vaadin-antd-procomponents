
package com.muyun.vaadin.antd.procomponents.layout.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.cascader.enums.ExpandTrigger;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * 菜单布局模式枚举，定义 ProLayout 的布局类型。
 * 
 * @see ProLayout
 */
public enum MenuLayout implements IEnum<String> {
    /**
     * 侧边栏布局 - 菜单在左侧
     */
    SIDE("side"),

    /**
     * 顶部布局 - 菜单在顶部
     */
    TOP("top"),

    /**
     * 混合布局 - 菜单分布在侧边栏和顶部
     */
    MIX("mix");

    private final String value;

    MenuLayout(String value) {
        this.value = value;
    }

    /**
     * 获取枚举值
     * 
     * @return 枚举的字符串值
     */
    @JsonValue
    public String getValue() {
        return this.value;
    }

    /**
     * 从字符串值创建枚举实例
     * 
     * @param value 字符串值
     * @return 对应的枚举实例
     */
    @JsonCreator
    public static ExpandTrigger fromValue(String value) {
        return IEnum.fromValue(value, ExpandTrigger.class);
    }
}
