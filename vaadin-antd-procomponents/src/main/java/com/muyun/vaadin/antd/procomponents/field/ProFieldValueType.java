
package com.muyun.vaadin.antd.procomponents.field;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.muyun.vaadin.antd.button.enums.ButtonColor;
import com.muyun.vaadin.antd.common.enums.IEnum;

/**
 * ProField 值类型枚举。
 * <p>
 * 对应 Ant Design Pro Components ProField 的 {@code valueType}， 决定字段在只读和编辑模式下的渲染方式（如文本、日期、选择器、进度条等）。
 * <p>
 * 通过 {@link JsonValue} 将枚举序列化为对应的字符串值， 通过 {@link JsonCreator} 从字符串值反序列化为枚举。
 *
 * @see <a href="https://procomponents.ant.design/components/field">ProField 官方文档</a>
 */
public enum ProFieldValueType implements IEnum<String> {
    /** 纯文本 */
    TEXT("text"),
    /** 多行文本 */
    TEXTAREA("textarea"),
    /** 密码 */
    PASSWORD("password"),
    /** 金额 */
    MONEY("money"),
    /** 日期 */
    DATE("date"),
    /** 周 */
    DATE_WEEK("dateWeek"),
    /** 月 */
    DATE_MONTH("dateMonth"),
    /** 季度 */
    DATE_QUARTER("dateQuarter"),
    /** 年 */
    DATE_YEAR("dateYear"),
    /** 日期范围 */
    DATE_RANGE("dateRange"),
    /** 日期时间 */
    DATE_TIME("dateTime"),
    /** 日期时间范围 */
    DATE_TIME_RANGE("dateTimeRange"),
    /** 周范围 */
    DATE_WEEK_RANGE("dateWeekRange"),
    /** 月范围 */
    DATE_MONTH_RANGE("dateMonthRange"),
    /** 季度范围 */
    DATE_QUARTER_RANGE("dateQuarterRange"),
    /** 年范围 */
    DATE_YEAR_RANGE("dateYearRange"),
    /** 时间 */
    TIME("time"),
    /** 时间范围 */
    TIME_RANGE("timeRange"),
    /** 边框索引 */
    INDEX_BORDER("indexBorder"),
    /** 索引 */
    INDEX("index"),
    /** 进度条 */
    PROGRESS("progress"),
    /** 百分比 */
    PERCENT("percent"),
    /** 数字 */
    DIGIT("digit"),
    /** 秒 */
    SECOND("second"),
    /** 相对当前时间 */
    FROM_NOW("fromNow"),
    /** 头像 */
    AVATAR("avatar"),
    /** 代码 */
    CODE("code"),
    /** 图片 */
    IMAGE("image"),
    /** JSON 代码 */
    JSON_CODE("jsonCode"),
    /** 选项 */
    OPTION("option"),
    /** 下拉选择 */
    SELECT("select"),
    /** 树形选择 */
    TREE_SELECT("treeSelect"),
    /** 复选框 */
    CHECKBOX("checkbox"),
    /** 评分 */
    RATE("rate"),
    /** 滑动输入条 */
    SLIDER("slider"),
    /** 单选框 */
    RADIO("radio"),
    /** 按钮样式单选框 */
    RADIO_BUTTON("radioButton"),
    /** 数字范围 */
    DIGIT_RANGE("digitRange"),
    /** 开关 */
    SWITCH("switch"),
    /** 级联选择 */
    CASCADER("cascader"),
    /** 分段控制器 */
    SEGMENTED("segmented"),
    /** 分组 */
    GROUP("group"),
    /** 表单列表 */
    FORM_LIST("formList"),
    /** 表单集合 */
    FORM_SET("formSet"),
    /** 分割线 */
    DIVIDER("divider"),
    /** 依赖 */
    DEPENDENCY("dependency"),
    /** 颜色 */
    COLOR("color");

    /**
     * 值类型对应的字符串值，用于与前端交互。
     */
    private final String value;

    /**
     * 构造值类型枚举。
     *
     * @param value 值类型字符串
     */
    ProFieldValueType(String value) {
        this.value = value;
    }

    /**
     * 获取值类型对应的字符串值，序列化时使用。
     *
     * @return 值类型字符串
     */
    @JsonValue
    public String getValue() {
        return this.value;
    }

    /**
     * 根据字符串值反序列化为枚举实例。
     *
     * @param value 值类型字符串
     * @return 对应的枚举实例
     */
    @JsonCreator
    public static ButtonColor fromValue(String value) {
        return IEnum.fromValue(value, ButtonColor.class);
    }
}
