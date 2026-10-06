
package com.muyun.vaadin.antd.procomponents.card;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.procomponents.card.event.ProCardCollapseEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * ProCard 高级卡片组件。
 * <p>
 * 基于 Ant Design Pro Components 的 ProCard，在 antd Card 的基础上进行了扩展， 支持栅格布局、嵌套子卡片、折叠、标签页等高级能力，常用于信息展示与页面区块划分。
 *
 * @see <a href="https://procomponents.ant.design/components/card">ProCard 官方文档</a>
 */
@JsModule(value = "./antd/procomponents/card/pro-card.tsx")
@Tag(value = "antd-pro-card")
public class ProCard extends BaseAntdComponent<ProCard> implements HasChildren<ProCard> {

    /**
     * 获取卡片标题。
     *
     * @return 卡片标题
     */
    public String getTitle() {
        return this.getState("title", String.class);
    }

    /**
     * 设置卡片标题。
     *
     * @param title 标题
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setTitle(String title) {
        this.setState("title", title);
        return this;
    }

    /**
     * 获取卡片副标题。
     *
     * @return 卡片副标题
     */
    public String getSubTitle() {
        return this.getState("subTitle", String.class);
    }

    /**
     * 设置卡片副标题。
     *
     * @param subTitle 副标题
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setSubTitle(String subTitle) {
        this.setState("subTitle", subTitle);
        return this;
    }

    /**
     * 获取标题右侧图标的 hover 提示信息。
     *
     * @return hover 提示信息
     */
    public String getTooltip() {
        return this.getState("tooltip", String.class);
    }

    /**
     * 设置标题右侧图标的 hover 提示信息。
     *
     * @param tooltip 提示信息文本
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setTooltip(String tooltip) {
        this.setState("tooltip", tooltip);
        return this;
    }

    /**
     * 获取标题区域的自定义样式。
     *
     * @return 标题区域样式
     */
    public ReactStyle getHeadStyle() {
        return this.getState("headStyle", ReactStyle.class);
    }

    /**
     * 设置标题区域的自定义样式。
     *
     * @param headStyle 标题的 style 样式
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setHeadStyle(ReactStyle headStyle) {
        this.setState("headStyle", headStyle);
        return this;
    }

    /**
     * 获取内容区域的自定义样式。
     *
     * @return 内容区域样式
     */
    public ReactStyle getBodyStyle() {
        return this.getState("bodyStyle", ReactStyle.class);
    }

    /**
     * 设置内容区域的自定义样式。
     *
     * @param bodyStyle 内容区的 style 样式
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setBodyStyle(ReactStyle bodyStyle) {
        this.setState("bodyStyle", bodyStyle);
        return this;
    }

    /**
     * 获取右上角自定义区域内容。
     *
     * @return 右上角自定义区域
     */
    public String getExtra() {
        return this.getState("extra", String.class);
    }

    /**
     * 设置右上角自定义区域内容。
     *
     * @param extra 右上角自定义区域
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setExtra(String extra) {
        this.setState("extra", extra);
        return this;
    }

    /**
     * 获取内容布局方式。
     *
     * @return 布局方式，可选值：{@code default}、{@code center}（垂直居中）
     */
    public String getLayout() {
        return this.getState("layout", String.class);
    }

    /**
     * 设置内容布局方式，支持垂直居中。
     *
     * @param layout 布局方式，可选值：{@code default}、{@code center}
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setLayout(String layout) {
        this.setState("layout", layout);
        return this;
    }

    /**
     * 获取是否处于加载状态。
     *
     * @return 是否加载中
     */
    public Boolean getLoading() {
        return this.getState("loading", Boolean.class);
    }

    /**
     * 设置加载中状态，展示 loading 占位。
     *
     * @param loading 是否加载中
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setLoading(Boolean loading) {
        this.setState("loading", loading);
        return this;
    }

    /**
     * 获取栅格布局宽度。
     * <p>
     * 基于 24 栅格系统，仅在嵌套的子卡片上设置有效。
     *
     * @return 栅格宽度，默认 24
     */
    public Double getColSpan() {
        return this.getState("colSpan", Double.class);
    }

    /**
     * 设置栅格布局宽度。
     * <p>
     * 基于 24 栅格系统，支持指定宽度 px 或百分比， 支持响应式的对象写法（如 { xs: 8, sm: 16, md: 24 }）， 仅在嵌套的子卡片上设置有效。
     *
     * @param colSpan 栅格宽度
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setColSpan(Number colSpan) {
        this.setState("colSpan", colSpan);
        return this;
    }

    /**
     * 获取子卡片之间的间距。
     *
     * @return 间距值，默认 0
     */
    public Double getGutter() {
        return this.getState("gutter", Double.class);
    }

    /**
     * 设置子卡片之间的间距。
     * <p>
     * 支持数字或使用数组形式同时设置 [水平间距，垂直间距]， 也支持响应式的对象写法（如 { xs: 8, sm: 16, md: 24 }）。
     *
     * @param gutter 间距
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setGutter(Number gutter) {
        this.setState("gutter", gutter);
        return this;
    }

    /**
     * 获取拆分卡片的方向。
     *
     * @return 拆分方向，可选值：{@code vertical}、{@code horizontal}
     */
    public String getSplit() {
        return this.getState("split", String.class);
    }

    /**
     * 设置拆分卡片的方向。
     *
     * @param split 拆分方向，可选值：{@code vertical}、{@code horizontal}
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setSplit(String split) {
        this.setState("split", split);
        return this;
    }

    /**
     * 获取卡片类型。
     *
     * @return 卡片类型，可选值：{@code inner}、{@code default}
     */
    public String getType() {
        return this.getState("type", String.class);
    }

    /**
     * 设置卡片类型。
     *
     * @param type 卡片类型，可选值：{@code inner}、{@code default}
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setType(String type) {
        this.setState("type", type);
        return this;
    }

    /**
     * 获取卡片尺寸。
     *
     * @return 卡片尺寸，可选值：{@code default}、{@code small}
     */
    public String getSize() {
        return this.getState("size", String.class);
    }

    /**
     * 设置卡片尺寸。
     *
     * @param size 卡片尺寸，可选值：{@code default}、{@code small}
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setSize(String size) {
        this.setState("size", size);
        return this;
    }

    /**
     * 获取卡片底部操作组。
     *
     * @return 操作组
     */
    public String getActions() {
        return this.getState("actions", String.class);
    }

    /**
     * 设置卡片操作组，位置在卡片底部。
     *
     * @param actions 卡片操作组
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setActions(String actions) {
        this.setState("actions", actions);
        return this;
    }

    /**
     * 获取嵌套子卡片的 Flex 方向。
     *
     * @return Flex 方向，可选值：{@code row}、{@code column}
     */
    public String getDirection() {
        return this.getState("direction", String.class);
    }

    /**
     * 设置嵌套子卡片的 Flex 方向，仅在嵌套子卡片时有效。
     * <p>
     * 默认方向为 row（横向）。
     *
     * @param direction Flex 方向，可选值：{@code row}、{@code column}
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setDirection(String direction) {
        this.setState("direction", direction);
        return this;
    }

    /**
     * 获取嵌套子卡片是否支持换行。
     *
     * @return 是否支持换行
     */
    public Boolean getWrap() {
        return this.getState("wrap", Boolean.class);
    }

    /**
     * 设置嵌套子卡片是否支持换行，仅在嵌套子卡片时有效。
     *
     * @param wrap 是否支持换行
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setWrap(Boolean wrap) {
        this.setState("wrap", wrap);
        return this;
    }

    /**
     * 获取卡片是否有边框。
     *
     * @return 是否有边框
     */
    public Boolean getBordered() {
        return this.getState("bordered", Boolean.class);
    }

    /**
     * 设置卡片是否有边框。
     *
     * @param bordered 是否有边框
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setBordered(Boolean bordered) {
        this.setState("bordered", bordered);
        return this;
    }

    /**
     * 获取是否为幽灵模式。
     *
     * @return 是否启用幽灵模式
     */
    public Boolean getGhost() {
        return this.getState("ghost", Boolean.class);
    }

    /**
     * 设置幽灵模式。
     * <p>
     * 幽灵模式会取消卡片内容区域的 padding 和卡片的背景颜色。
     *
     * @param ghost 是否启用幽灵模式
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setGhost(Boolean ghost) {
        this.setState("ghost", ghost);
        return this;
    }

    /**
     * 获取页头是否有分割线。
     *
     * @return 页头是否有分割线
     */
    public Boolean getHeaderBordered() {
        return this.getState("headerBordered", Boolean.class);
    }

    /**
     * 设置页头是否有分割线。
     *
     * @param headerBordered 页头是否有分割线
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setHeaderBordered(Boolean headerBordered) {
        this.setState("headerBordered", headerBordered);
        return this;
    }

    /**
     * 获取卡片是否折叠（受控属性）。
     *
     * @return 是否折叠
     */
    public Boolean getCollapsed() {
        return this.getState("collapsed", Boolean.class);
    }

    /**
     * 设置卡片是否折叠，为受控属性。
     *
     * @param collapsed 是否折叠
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setCollapsed(Boolean collapsed) {
        this.setState("collapsed", collapsed);
        return this;
    }

    /**
     * 获取是否可折叠。
     *
     * @return 是否可折叠
     */
    public Boolean getCollapsible() {
        return this.getState("collapsible", Boolean.class);
    }

    /**
     * 配置是否可折叠，受控时无效。
     *
     * @param collapsible 是否可折叠
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setCollapsible(Boolean collapsible) {
        this.setState("collapsible", collapsible);
        return this;
    }

    /**
     * 获取是否替换默认折叠图标。
     *
     * @return 是否替换默认折叠图标
     */
    public Boolean getCollapsibleIconRender() {
        return this.getState("collapsibleIconRender", Boolean.class);
    }

    /**
     * 设置是否替换默认折叠图标。
     *
     * @param collapsibleIconRender 是否替换默认折叠图标
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setCollapsibleIconRender(Boolean collapsibleIconRender) {
        this.setState("collapsibleIconRender", collapsibleIconRender);
        return this;
    }

    /**
     * 获取默认是否折叠。
     *
     * @return 默认是否折叠
     */
    public Boolean getDefaultCollapsed() {
        return this.getState("defaultCollapsed", Boolean.class);
    }

    /**
     * 设置默认是否折叠，受控时无效。
     *
     * @param defaultCollapsed 默认是否折叠
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setDefaultCollapsed(Boolean defaultCollapsed) {
        this.setState("defaultCollapsed", defaultCollapsed);
        return this;
    }

    /**
     * 获取标签页配置。
     *
     * @return 标签页配置
     */
    public String getTabs() {
        return this.getState("tabs", String.class);
    }

    /**
     * 设置标签页配置。
     *
     * @param tabs 标签页配置
     * @return 当前组件实例，支持链式调用
     */
    public ProCard setTabs(String tabs) {
        this.setState("tabs", tabs);
        return this;
    }

    /**
     * 添加卡片折叠/展开事件监听器。
     * <p>
     * 对应 ProCard 的 onCollapse 回调，受控时无效。
     *
     * @param listener 折叠事件监听器
     * @return 当前组件实例，支持链式调用
     */
    public ProCard addCollapseListener(ComponentEventListener<ProCardCollapseEvent> listener) {
        super.addListener(ProCardCollapseEvent.class, listener);
        return this;
    }
}
