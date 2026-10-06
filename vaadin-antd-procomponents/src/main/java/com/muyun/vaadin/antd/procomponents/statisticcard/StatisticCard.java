
package com.muyun.vaadin.antd.procomponents.statisticcard;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.procomponents.statisticcard.props.StatisticProps;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

/**
 * StatisticCard 统计数值卡片组件。
 * <p>
 * 在 Statistic 的基础上提供卡片容器，支持标题、操作区、加载中状态、边框、图表区域、 额外指标（footer）等配置，适用于数据概览场景。 对应 Ant Design Pro Components 的
 * StatisticCard 组件。
 * <p>
 * 更多配置请参考：<a href="https://procomponents.ant.design/components/statistic-card">StatisticCard 官方文档</a>
 *
 * @see Statistic
 * @see StatisticProps
 */
@JsModule(value = "./antd/procomponents/statisticcard/statistic-card.tsx")
@Tag(value = "antd-pro-statistic-card")
public class StatisticCard
    extends BaseAntdComponent<StatisticCard> {

    /**
     * 获取卡片标题。
     *
     * @return 标题字符串
     */
    public String getTitle() {
        return this.getState("title", String.class);
    }

    /**
     * 设置卡片标题。
     *
     * @param title 标题字符串
     * @return 当前组件实例，支持链式调用
     */
    public StatisticCard setTitle(String title) {
        this.setState("title", title);
        return this;
    }

    /**
     * 获取提示信息。
     *
     * @return 提示信息字符串
     */
    public String getTooltip() {
        return this.getState("tooltip", String.class);
    }

    /**
     * 设置提示信息。
     *
     * @param tooltip 提示信息字符串
     * @return 当前组件实例，支持链式调用
     */
    public StatisticCard setTooltip(String tooltip) {
        this.setState("tooltip", tooltip);
        return this;
    }

    /**
     * 获取卡片右上角的操作区域内容。
     *
     * @return 操作区域字符串
     */
    public String getExtra() {
        return this.getState("extra", String.class);
    }

    /**
     * 设置卡片右上角的操作区域。
     *
     * @param extra 操作区域字符串
     * @return 当前组件实例，支持链式调用
     */
    public StatisticCard setExtra(String extra) {
        this.setState("extra", extra);
        return this;
    }

    /**
     * 获取卡片是否处于加载中状态。
     *
     * @return 加载中状态，{@code true} 表示加载中
     */
    public Boolean getLoading() {
        return this.getState("loading", Boolean.class);
    }

    /**
     * 设置卡片是否处于加载中状态。
     * <p>
     * 当卡片内容还在加载中时，可以用 loading 展示一个占位。
     *
     * @param loading 加载中状态，{@code true} 表示加载中，默认 {@code false}
     * @return 当前组件实例，支持链式调用
     */
    public StatisticCard setLoading(Boolean loading) {
        this.setState("loading", loading);
        return this;
    }

    /**
     * 获取卡片是否有边框。
     *
     * @return 边框状态，{@code true} 表示有边框
     */
    public Boolean getBordered() {
        return this.getState("bordered", Boolean.class);
    }

    /**
     * 设置卡片是否有边框。
     *
     * @param bordered 边框状态，默认 {@code true}
     * @return 当前组件实例，支持链式调用
     */
    public StatisticCard setBordered(Boolean bordered) {
        this.setState("bordered", bordered);
        return this;
    }

    /**
     * 获取数值统计配置。
     *
     * @return 数值统计配置属性
     */
    public StatisticProps getStatistic() {
        return this.getState("statistic", StatisticProps.class);
    }

    /**
     * 设置数值统计配置。
     * <p>
     * 布局默认为 {@code vertical}。若配置中包含描述组件， 会将该组件挂载到描述内容区域。
     *
     * @param statistic 数值统计配置属性
     * @return 当前组件实例，支持链式调用
     */
    public StatisticCard setStatistic(StatisticProps statistic) {
        this.setState("statistic", statistic);
        if (statistic.getDescriptionComponent() != null) {
            Element descriptionWrapper = this.getContentElement("descriptionWrapper");
            descriptionWrapper.removeAllChildren();
            descriptionWrapper.appendChild(statistic.getDescriptionComponent().getElement());
        }
        return this;
    }

    /**
     * 获取图表位置。
     * <p>
     * 相对于 statistic 的位置，可选值：{@code left}、{@code right}、{@code bottom}。
     *
     * @return 图表位置字符串
     */
    public String getChartPlacement() {
        return this.getState("chartPlacement", String.class);
    }

    /**
     * 设置图表位置。
     * <p>
     * 相对于 statistic 的位置，可选值：{@code left}、{@code right}、{@code bottom}。
     *
     * @param chartPlacement 图表位置字符串
     * @return 当前组件实例，支持链式调用
     */
    public StatisticCard setChartPlacement(String chartPlacement) {
        this.setState("chartPlacement", chartPlacement);
        return this;
    }

    /**
     * 设置是否显示图表（内部方法）。
     *
     * @param hasChart 是否显示图表
     * @return 当前组件实例，支持链式调用
     */
    private StatisticCard setHasChart(boolean hasChart) {
        this.setState("hasChart", hasChart);
        return this;
    }

    /**
     * 获取图表内容（不支持直接获取，抛出异常）。
     *
     * @return 无返回值
     * @throws UnsupportedOperationException 始终抛出此异常
     */
    public String getChart() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置文本图表。
     *
     * @param chartText 图表文本内容
     * @return 当前组件实例，支持链式调用
     */
    public StatisticCard setChartText(String chartText) {
        this.setHasChart(true);
        Element chartWrapper = this.getContentElement("chartWrapper");
        chartWrapper.setText(chartText);
        return this;
    }

    /**
     * 设置图表组件。
     * <p>
     * 传入 {@code null} 将移除已有图表。
     *
     * @param chart 图表组件，或 {@code null} 以移除图表
     * @return 当前组件实例，支持链式调用
     */
    public StatisticCard setChart(Component chart) {
        Element chartWrapper = this.getContentElement("chartWrapper");
        if (chart == null) {
            this.setHasChart(false);
            chartWrapper.removeAllChildren();
        } else {
            this.setHasChart(true);
            chartWrapper.removeAllChildren();
            chartWrapper.appendChild(chart.getElement());
        }
        return this;
    }

    /**
     * 设置是否显示底部额外指标（内部方法）。
     *
     * @param hasFooter 是否显示底部内容
     * @return 当前组件实例，支持链式调用
     */
    private StatisticCard setHasFooter(boolean hasFooter) {
        this.setState("hasFooter", hasFooter);
        return this;
    }

    /**
     * 获取底部额外指标内容（不支持直接获取，抛出异常）。
     *
     * @return 无返回值
     * @throws UnsupportedOperationException 始终抛出此异常
     */
    public String getFooter() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置文本形式的底部额外指标。
     *
     * @param footerText 底部文本内容
     * @return 当前组件实例，支持链式调用
     */
    public StatisticCard setFooterText(String footerText) {
        this.setHasFooter(true);
        Element footerWrapper = this.getContentElement("footerWrapper");
        footerWrapper.setText(footerText);
        return this;
    }

    /**
     * 设置底部额外指标组件。
     * <p>
     * 传入 {@code null} 将移除已有底部内容。
     *
     * @param footer 底部组件，或 {@code null} 以移除底部内容
     * @return 当前组件实例，支持链式调用
     */
    public StatisticCard setFooter(Component footer) {
        Element footerWrapper = this.getContentElement("footerWrapper");
        if (footer == null) {
            this.setHasFooter(false);
            footerWrapper.removeAllChildren();
        } else {
            this.setHasFooter(true);
            footerWrapper.removeAllChildren();
            footerWrapper.appendChild(footer.getElement());
        }
        return this;
    }
}
