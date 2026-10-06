
package com.muyun.vaadin.antd.procomponents.statisticcard;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

/**
 * Statistic 统计数值组件。
 * <p>
 * 用于突出显示某个统计数据，支持前缀、后缀、标题、趋势、状态点、图标等配置。 对应 Ant Design Pro Components 的 Statistic 组件。
 * <p>
 * 更多配置请参考：<a href="https://procomponents.ant.design/components/statistic">Statistic 官方文档</a>
 *
 * @see StatisticCard
 */
@JsModule(value = "./antd/procomponents/statisticcard/statistic.tsx")
@Tag(value = "antd-pro-statistic")
public class Statistic
    extends BaseAntdComponent<Statistic> {
    public Statistic() {}

    /**
     * 使用指定的标题和值创建 Statistic 实例。
     *
     * @param title 数值的标题
     * @param value 数值内容
     */
    public Statistic(String title, String value) {
        this.setTitle(title);
        this.setValue(value);
    }

    /**
     * 获取数值的前缀。
     *
     * @return 数值前缀字符串
     */
    public String getPrefix() {
        return this.getState("prefix", String.class);
    }

    /**
     * 设置数值的前缀。
     *
     * @param prefix 前缀字符串
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setPrefix(String prefix) {
        this.setState("prefix", prefix);
        return this;
    }

    /**
     * 获取数值的后缀。
     *
     * @return 数值后缀字符串
     */
    public String getSuffix() {
        return this.getState("suffix", String.class);
    }

    /**
     * 设置数值的后缀。
     *
     * @param suffix 后缀字符串
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setSuffix(String suffix) {
        this.setState("suffix", suffix);
        return this;
    }

    /**
     * 获取数值的标题。
     *
     * @return 标题字符串
     */
    public String getTitle() {
        return this.getState("title", String.class);
    }

    /**
     * 设置数值的标题。
     *
     * @param title 标题字符串
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setTitle(String title) {
        this.setState("title", title);
        return this;
    }

    /**
     * 获取标题提示信息。
     *
     * @return 标题提示字符串
     */
    public String getTip() {
        return this.getState("tip", String.class);
    }

    /**
     * 设置标题提示信息。
     *
     * @param tip 标题提示字符串
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setTip(String tip) {
        this.setState("tip", tip);
        return this;
    }

    /**
     * 获取数值内容。
     *
     * @return 数值（Double 类型）
     */
    public Double getValue() {
        return this.getState("value", Double.class);
    }

    /**
     * 设置数值内容。
     *
     * @param value 数值字符串
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setValue(String value) {
        this.setState("value", value);
        return this;
    }

    /**
     * 获取状态点类型。
     * <p>
     * 同 Badge 组件的状态，可选值：{@code success}、{@code processing}、{@code default}、{@code error}、{@code warning}。
     *
     * @return 状态字符串
     */
    public String getStatus() {
        return this.getState("status", String.class);
    }

    /**
     * 设置状态点。
     * <p>
     * 同 Badge 组件的状态，可选值：{@code success}、{@code processing}、{@code default}、{@code error}、{@code warning}。
     *
     * @param status 状态字符串
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setStatus(String status) {
        this.setState("status", status);
        return this;
    }

    /**
     * 获取数值的样式。
     *
     * @return 数值样式字符串（CSS 格式）
     */
    public String getValueStyle() {
        return this.getState("valueStyle", String.class);
    }

    /**
     * 设置数值的样式。
     *
     * @param valueStyle 样式字符串（CSS 格式）
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setValueStyle(String valueStyle) {
        this.setState("valueStyle", valueStyle);
        return this;
    }

    /**
     * 获取描述性标签。
     *
     * @return 描述性标签字符串
     */
    public String getDescription() {
        return this.getState("description", String.class);
    }

    /**
     * 设置描述性标签。
     *
     * @param description 描述性标签字符串
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setDescription(String description) {
        this.setState("description", description);
        return this;
    }

    /**
     * 获取布局方式。
     * <p>
     * 可选值：{@code horizontal}、{@code vertical}、{@code inline}，默认 {@code inline}。
     *
     * @return 布局字符串
     */
    public String getLayout() {
        return this.getState("layout", String.class);
    }

    /**
     * 设置布局方式。
     * <p>
     * 可选值：{@code horizontal}、{@code vertical}、{@code inline}，默认 {@code inline}。
     *
     * @param layout 布局字符串
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setLayout(String layout) {
        this.setState("layout", layout);
        return this;
    }

    /**
     * 获取趋势方向。
     * <p>
     * 可选值：{@code up}（上升）、{@code down}（下降）。
     *
     * @return 趋势字符串
     */
    public String getTrend() {
        return this.getState("trend", String.class);
    }

    /**
     * 设置趋势方向。
     * <p>
     * 可选值：{@code up}（上升）、{@code down}（下降）。
     *
     * @param trend 趋势字符串
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setTrend(String trend) {
        this.setState("trend", trend);
        return this;
    }

    /**
     * 设置是否显示图标（内部方法）。
     *
     * @param hasIcon 是否显示图标
     * @return 当前组件实例，支持链式调用
     */
    private Statistic setHasIcon(boolean hasIcon) {
        this.setState("hasIcon", hasIcon);
        return this;
    }

    /**
     * 获取图标（不支持直接获取，抛出异常）。
     *
     * @return 无返回值
     * @throws UnsupportedOperationException 始终抛出此异常
     */
    public String getIcon() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置文本图标。
     *
     * @param iconText 图标文本内容
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setIconText(String iconText) {
        this.setHasIcon(true);
        Element iconWrapper = this.getContentElement("iconWrapper");
        iconWrapper.setText(iconText);
        return this;
    }

    /**
     * 设置图标组件。
     * <p>
     * 传入 {@code null} 将移除已有图标。
     *
     * @param icon 图标组件，或 {@code null} 以移除图标
     * @return 当前组件实例，支持链式调用
     */
    public Statistic setIcon(Component icon) {
        Element iconWrapper = this.getContentElement("iconWrapper");
        if (icon == null) {
            this.setHasIcon(false);
            iconWrapper.removeAllChildren();
        } else {
            this.setHasIcon(true);
            iconWrapper.removeAllChildren();
            iconWrapper.appendChild(icon.getElement());
        }
        return this;
    }
}
