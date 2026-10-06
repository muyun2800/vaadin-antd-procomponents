
package com.muyun.vaadin.antd.procomponents.pagecontainer;

import java.util.Collection;
import java.util.List;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.procomponents.pagecontainer.event.PageContainerTabChangeEvent;
import com.muyun.vaadin.antd.procomponents.pagecontainer.props.PageHeader;
import com.muyun.vaadin.antd.procomponents.pagecontainer.props.TabPaneProps;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

/**
 * PageContainer - 页容器组件。
 * <p>
 * PageContainer 封装了标准的页面容器布局，提供页头（PageHeader）、内容区、标签页、 额外内容区、页脚等功能。适用于需要统一页面结构的后台管理页面。
 * </p>
 *
 * @see PageHeader
 * @see TabPaneProps
 * @see <a href="https://procomponents.ant.design/components/page-container">PageContainer 官方文档</a>
 */
@JsModule(value = "./antd/procomponents/pagecontainer/page-container.tsx")
@Tag(value = "antd-page-container")
public class PageContainer extends BaseAntdComponent<PageContainer> implements HasChildren<PageContainer> {

    /**
     * 获取标签页列表（JSON 字符串）。
     *
     * @return 标签页列表
     */
    public String getTabList() {
        return this.getState("tabList", String.class);
    }

    /**
     * 设置标签页列表。
     *
     * @param tabList 标签页配置集合
     * @return 当前实例
     */
    public PageContainer setTabList(Collection<TabPaneProps> tabList) {
        this.setState("tabList", tabList);
        return this;
    }

    /**
     * 设置标签页列表（可变参数形式）。
     *
     * @param tabList 标签页配置
     * @return 当前实例
     */
    public PageContainer setTabList(TabPaneProps... tabList) {
        this.setTabList(List.of(tabList));
        return this;
    }

    /**
     * 获取当前高亮的标签页 key。
     *
     * @return 当前激活的标签页 key
     */
    public String getTabActiveKey() {
        return this.getState("tabActiveKey", String.class);
    }

    /**
     * 设置当前高亮的标签页 key。
     *
     * @param tabActiveKey 当前激活的标签页 key
     * @return 当前实例
     */
    public PageContainer setTabActiveKey(String tabActiveKey) {
        this.setState("tabActiveKey", tabActiveKey);
        return this;
    }

    /**
     * 获取标签栏额外内容（JSON 字符串）。
     *
     * @return 标签栏额外内容
     */
    public String getTabBarExtraContent() {
        return this.getState("tabBarExtraContent", String.class);
    }

    /**
     * 设置标签栏额外内容。 位于 tab bar 上的额外元素。
     *
     * @param tabBarExtraContent 标签栏额外内容（React 渲染函数 JSON）
     * @return 当前实例
     */
    public PageContainer setTabBarExtraContent(String tabBarExtraContent) {
        this.setState("tabBarExtraContent", tabBarExtraContent);
        return this;
    }

    /**
     * 获取页头配置（JSON 字符串）。
     *
     * @return 页头配置
     */
    public String getHeader() {
        return this.getState("header", String.class);
    }

    /**
     * 设置页头配置。 包含 PageHeader 的所有属性。
     *
     * @param header 页头配置
     * @return 当前实例
     */
    public PageContainer setHeader(PageHeader header) {
        this.setState("header", header);
        return this;
    }

    /**
     * 获取是否配置头部区域背景为透明。
     *
     * @return 是否为透明背景
     */
    public Boolean getGhost() {
        return this.getState("ghost", Boolean.class);
    }

    /**
     * 设置是否配置头部区域的背景颜色为透明。
     *
     * @param ghost 是否透明背景
     * @return 当前实例
     */
    public PageContainer setGhost(Boolean ghost) {
        this.setState("ghost", ghost);
        return this;
    }

    /**
     * 获取是否固定页头内容到顶部。
     *
     * @return 是否固定页头
     */
    public Boolean getFixedHeader() {
        return this.getState("fixedHeader", Boolean.class);
    }

    /**
     * 设置是否固定页头内容到顶部。 注意：如果页面内容较少，最好不要使用，会有严重的遮挡问题。
     *
     * @param fixedHeader 是否固定页头
     * @return 当前实例
     */
    public PageContainer setFixedHeader(Boolean fixedHeader) {
        this.setState("fixedHeader", fixedHeader);
        return this;
    }

    /**
     * 获取固钉配置（JSON 字符串）。
     *
     * @return 固钉配置
     */
    public String getAffixProps() {
        return this.getState("affixProps", String.class);
    }

    /**
     * 设置固钉配置。 与 Ant Design Affix 组件完全相同。
     *
     * @param affixProps 固钉配置（JSON 字符串）
     * @return 当前实例
     */
    public PageContainer setAffixProps(String affixProps) {
        this.setState("affixProps", affixProps);
        return this;
    }

    /**
     * 获取水印配置（JSON 字符串）。
     *
     * @return 水印配置
     */
    public String getWaterMarkProps() {
        return this.getState("waterMarkProps", String.class);
    }

    /**
     * 设置水印配置。 Layout 会透传给 PageContainer，但以 PageContainer 的配置优先。
     *
     * @param waterMarkProps 水印配置（JSON 字符串）
     * @return 当前实例
     */
    public PageContainer setWaterMarkProps(String waterMarkProps) {
        this.setState("waterMarkProps", waterMarkProps);
        return this;
    }

    /**
     * 获取标签页组件属性（JSON 字符串）。
     *
     * @return 标签页属性
     */
    public String getTabProps() {
        return this.getState("tabProps", String.class);
    }

    /**
     * 设置标签页组件属性。 只有卡片样式的页签支持新增和关闭选项。使用 closable={false} 禁止关闭。
     *
     * @param tabProps 标签页属性（TabsProps JSON 字符串）
     * @return 当前实例
     */
    public PageContainer setTabProps(String tabProps) {
        this.setState("tabProps", tabProps);
        return this;
    }

    /**
     * 设置是否有内容区（内部使用）。
     *
     * @param hasContent 是否有内容
     * @return 当前实例
     */
    private PageContainer setHasContent(boolean hasContent) {
        this.setState("hasContent", hasContent);
        return this;
    }

    /**
     * 获取内容区组件。 此方法不支持直接调用，请使用 {@link #setContent(Component)}。
     *
     * @return 内容区组件
     * @throws UnsupportedOperationException 始终抛出此异常
     */
    public String getContent() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置内容区组件。
     *
     * @param content 内容区组件，传 null 则移除内容
     * @return 当前实例
     */
    public PageContainer setContent(Component content) {
        Element contentWrapper = this.getContentElement("contentWrapper");
        if (content == null) {
            this.setHasContent(false);
            contentWrapper.removeAllChildren();
        } else {
            this.setHasContent(true);
            contentWrapper.removeAllChildren();
            contentWrapper.appendChild(content.getElement());
        }
        return this;
    }

    /**
     * 设置是否有额外内容区（内部使用）。
     *
     * @param hasExtraContent 是否有额外内容
     * @return 当前实例
     */
    private PageContainer setHasExtraContent(boolean hasExtraContent) {
        this.setState("hasExtraContent", hasExtraContent);
        return this;
    }

    /**
     * 获取额外内容区组件。 此方法不支持直接调用，请使用 {@link #setExtraContent(Component)} 或 {@link #setExtraContentText(String)}。
     *
     * @return 额外内容区组件
     * @throws UnsupportedOperationException 始终抛出此异常
     */
    public String getExtraContent() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置额外内容区文本。 额外内容区位于内容区的右侧。
     *
     * @param extraContentText 额外内容文本
     * @return 当前实例
     */
    public PageContainer setExtraContentText(String extraContentText) {
        this.setHasExtraContent(true);
        Element extraContentWrapper = this.getContentElement("extraContentWrapper");
        extraContentWrapper.setText(extraContentText);
        return this;
    }

    /**
     * 设置额外内容区组件。 额外内容区位于内容区的右侧。
     *
     * @param extraContent 额外内容组件，传 null 则移除
     * @return 当前实例
     */
    public PageContainer setExtraContent(Component extraContent) {
        Element extraContentWrapper = this.getContentElement("extraContentWrapper");
        if (extraContent == null) {
            this.setHasExtraContent(false);
            extraContentWrapper.removeAllChildren();
        } else {
            this.setHasExtraContent(true);
            extraContentWrapper.removeAllChildren();
            extraContentWrapper.appendChild(extraContent.getElement());
        }
        return this;
    }

    /**
     * 设置是否有页脚（内部使用）。
     *
     * @param hasFooter 是否有页脚
     * @return 当前实例
     */
    private PageContainer setHasFooter(boolean hasFooter) {
        this.setState("hasFooter", hasFooter);
        return this;
    }

    /**
     * 获取页脚组件。 此方法不支持直接调用，请使用 {@link #setFooter(Component)} 或 {@link #setFooterText(String)}。
     *
     * @return 页脚组件
     * @throws UnsupportedOperationException 始终抛出此异常
     */
    public String getFooter() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置页脚文本。 悬浮在底部的操作栏。
     *
     * @param footerText 页脚文本
     * @return 当前实例
     */
    public PageContainer setFooterText(String footerText) {
        this.setHasFooter(true);
        Element footerWrapper = this.getContentElement("footerWrapper");
        footerWrapper.setText(footerText);
        return this;
    }

    /**
     * 设置页脚组件。 悬浮在底部的操作栏。
     *
     * @param footer 页脚组件，传 null 则移除
     * @return 当前实例
     */
    public PageContainer setFooter(Component footer) {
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

    /**
     * 添加标签页切换事件监听器。 切换面板时触发。
     *
     * @param listener 标签页切换事件监听器
     * @return 当前实例
     */
    public PageContainer addTabChangeListener(ComponentEventListener<PageContainerTabChangeEvent> listener) {
        super.addListener(PageContainerTabChangeEvent.class, listener);
        return this;
    }
}
