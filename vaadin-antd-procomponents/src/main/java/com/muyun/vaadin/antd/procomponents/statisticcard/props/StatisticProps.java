
package com.muyun.vaadin.antd.procomponents.statisticcard.props;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.vaadin.flow.component.Component;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * StatisticCard 的数值统计配置属性。
 * <p>
 * 用于 {@link com.muyun.vaadin.antd.procomponents.statisticcard.StatisticCard#setStatistic(StatisticProps)}
 * 的参数，描述统计数值的各项配置，与 Statistic 组件的属性一致。
 * <p>
 * 通过 Lombok 的 {@code @Data} 与 {@code @Accessors(chain = true)} 提供链式 setter， 序列化时忽略值为 null 的字段。
 * <p>
 * 更多配置请参考：<a href="https://procomponents.ant.design/components/statistic-card">StatisticCard 官方文档</a>
 *
 * @see com.muyun.vaadin.antd.procomponents.statisticcard.Statistic
 * @see com.muyun.vaadin.antd.procomponents.statisticcard.StatisticCard
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class StatisticProps {

    /**
     * 数值的前缀。
     */
    private String prefix;

    /**
     * 数值的后缀。
     */
    private String suffix;

    /**
     * 数值的标题。
     */
    private String title;

    /**
     * 标题提示信息。
     */
    private String tip;

    /**
     * 数值内容。
     */
    private String value;

    /**
     * 图标。
     */
    private String icon;

    /**
     * 状态点，同 Badge 组件。
     * <p>
     * 可选值：{@code success}、{@code processing}、{@code default}、{@code error}、{@code warning}。
     */
    private String status;

    /**
     * 数值的样式（CSS 格式）。
     */
    private String valueStyle;

    /**
     * 是否包含描述组件标记。
     */
    private Boolean hasDescription;

    /**
     * 描述组件，由 {@link #setDescription(Component)} 设置，不参与 JSON 序列化。
     */
    @JsonIgnore
    public Component descriptionComponent;

    /**
     * 布局方式。
     * <p>
     * 可选值：{@code horizontal}、{@code vertical}、{@code inline}。
     */
    private String layout;

    /**
     * 趋势方向。
     * <p>
     * 可选值：{@code up}（上升）、{@code down}（下降）。
     */
    private String trend;

    /**
     * 设置描述组件。
     * <p>
     * 会同时标记 {@code hasDescription} 为 {@code true}， 由 StatisticCard 将该组件挂载到描述内容区域。
     *
     * @param component 描述组件
     * @return 当前实例，支持链式调用
     */
    public StatisticProps setDescription(Component component) {
        this.hasDescription = true;
        this.descriptionComponent = component;
        return this;
    }

}
