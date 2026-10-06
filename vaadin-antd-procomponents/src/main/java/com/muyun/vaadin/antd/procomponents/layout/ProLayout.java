
package com.muyun.vaadin.antd.procomponents.layout;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

import com.muyun.vaadin.antd.avatar.Avatar;
import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.common.util.VaadinJsonUtils;
import com.muyun.vaadin.antd.procomponents.layout.enums.MenuLayout;
import com.muyun.vaadin.antd.procomponents.layout.event.*;
import com.muyun.vaadin.antd.procomponents.layout.props.*;
import com.vaadin.flow.component.ClientCallable;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.dom.Style;
import com.vaadin.flow.function.SerializableConsumer;

import elemental.json.JsonObject;

/**
 * ProLayout - 高级布局组件。
 * <p>
 * 封装了 Ant Design Pro 的 ProLayout 组件，提供了完整的后台管理布局能力， 包括侧边栏菜单、顶部导航栏、内容区域、页脚等区域的灵活配置。 支持侧边栏折叠、菜单路由、头像渲染、操作栏自定义等功能。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/layout">ProLayout 官方文档</a>
 * @see ProLayoutWithNavTabs
 * @see SettingDrawer
 */
@JsModule(value = "./antd/procomponents/layout/pro-layout.tsx")
@Tag(value = "antd-pro-layout")
public class ProLayout extends BaseAntdComponent<ProLayout> implements HasChildren<ProLayout> {

    /** 侧边栏折叠状态的状态键名 */
    public static final String STATE_COLLAPSED = "collapsed";

    /** 标题渲染回调（由前端触发，后端提供组件） */
    transient HeadTitleRender headTitleRender;

    /** 头像属性配置 */
    transient AvatarProps avatarProps;

    /**
     * 构造 ProLayout 实例。 初始化折叠状态监听，并设置默认的标题渲染器（显示 logo + 标题文本，折叠时隐藏标题）。
     */
    public ProLayout() {
        this.addStateChangeListener(STATE_COLLAPSED, Object.class, (SerializableConsumer & Serializable)p -> {
        });
        this.setHeadTitleRender((logo, title, collapsed) -> {
            Div container = new Div();
            container.getStyle().setDisplay(Style.Display.FLEX).setAlignItems(Style.AlignItems.CENTER);
            Image image = new Image();
            image.getStyle().setWidth("25px").setHeight("25px");
            image.setSrc(logo);
            H1 h1 = new H1();
            h1.setText(title);
            if (collapsed) {
                h1.getStyle().setDisplay(Style.Display.NONE);
            } else {
                h1.getStyle().setDisplay(Style.Display.INLINE_BLOCK);
            }
            container.add(image, h1);
            return container;
        });
    }

    /**
     * 设置顶部操作栏组件（List 形式）。 操作栏位于头部右侧，通常放置消息通知、用户头像等操作入口。
     *
     * @param components 操作栏组件列表
     * @return 当前实例
     */
    public ProLayout setActionBar(List<Component> components) {
        Element actionBarWrapper = this.getContentElement("actionBarWrapper");
        actionBarWrapper.executeJs(
            "const parentClassList = this.parentElement.classList;\nparentClassList.remove('ant-pro-global-header-header-actions-item', 'ant-pro-global-header-header-actions-hover');\n");
        actionBarWrapper.getStyle().set("display", "flex").set("gap", "5px");
        actionBarWrapper.removeAllChildren();
        for (Component component : components) {
            component.addClassNames("ant-pro-global-header-header-actions-item",
                "ant-pro-global-header-header-actions-hover");
            actionBarWrapper.appendChild(component.getElement());
        }
        return this;
    }

    /**
     * 设置顶部操作栏组件（可变参数形式）。
     *
     * @param components 操作栏组件
     * @return 当前实例
     */
    public ProLayout setActionBar(Component... components) {
        return this.setActionBar(List.of(components));
    }

    /**
     * 是否开启纯净模式（隐藏所有默认 UI 元素）。
     *
     * @return 是否为纯净模式
     */
    public Boolean getPure() {
        return this.getState("pure", Boolean.class);
    }

    /**
     * 设置是否开启纯净模式。
     *
     * @param pure 是否纯净模式
     * @return 当前实例
     */
    public ProLayout setPure(Boolean pure) {
        this.setState("pure", pure);
        return this;
    }

    /**
     * 获取加载状态。
     *
     * @return 是否为加载状态
     */
    public Boolean getLoading() {
        return this.getState("loading", Boolean.class);
    }

    /**
     * 设置加载状态。
     *
     * @param loading 是否显示加载状态
     * @return 当前实例
     */
    public ProLayout setLoading(Boolean loading) {
        this.setState("loading", loading);
        return this;
    }

    /**
     * 设置主题令牌配置（用于自定义主题色）。
     *
     * @param token 主题令牌配置
     * @return 当前实例
     */
    public ProLayout setToken(Token token) {
        this.setState("token", token);
        return this;
    }

    /**
     * 获取当前路由 location。
     *
     * @return 当前路由 location
     */
    public String getLocation() {
        return this.getState("location", String.class);
    }

    /**
     * 设置当前路由 location。
     *
     * @param location 路由 location
     * @return 当前实例
     */
    public ProLayout setLocation(String location) {
        this.setState("location", location);
        return this;
    }

    /**
     * 获取应用列表配置（JSON 字符串）。
     *
     * @return 应用列表配置 JSON 字符串
     */
    public String getAppList() {
        return this.getState("appList", String.class);
    }

    /**
     * 设置应用列表配置（JSON 字符串）。
     *
     * @param appList 应用列表配置 JSON 字符串
     * @return 当前实例
     */
    public ProLayout setAppList(String appList) {
        this.setState("appList", appList);
        return this;
    }

    /**
     * 获取应用列表自定义渲染函数。
     *
     * @return 应用列表渲染函数字符串
     */
    public String getAppListRender() {
        return this.getState("appListRender", String.class);
    }

    /**
     * 设置应用列表自定义渲染函数。
     *
     * @param appListRender 应用列表自定义渲染函数
     * @return 当前实例
     */
    public ProLayout setAppListRender(String appListRender) {
        this.setState("appListRender", appListRender);
        return this;
    }

    /**
     * 获取菜单底部自定义渲染函数。
     *
     * @return 菜单底部渲染函数字符串
     */
    public String getMenuFooterRender() {
        return this.getState("menuFooterRender", String.class);
    }

    /**
     * 设置菜单底部自定义渲染函数。
     *
     * @param menuFooterRender 菜单底部自定义渲染函数
     * @return 当前实例
     */
    public ProLayout setMenuFooterRender(String menuFooterRender) {
        this.setState("menuFooterRender", menuFooterRender);
        return this;
    }

    /**
     * 获取菜单额外内容自定义渲染函数。
     *
     * @return 菜单额外内容渲染函数字符串
     */
    public String getMenuExtraRender() {
        return this.getState("menuExtraRender", String.class);
    }

    /**
     * 设置菜单额外内容自定义渲染函数。
     *
     * @param menuExtraRender 菜单额外内容自定义渲染函数
     * @return 当前实例
     */
    public ProLayout setMenuExtraRender(String menuExtraRender) {
        this.setState("menuExtraRender", menuExtraRender);
        return this;
    }

    /**
     * 获取内容区域样式。
     *
     * @return 内容区域样式
     */
    public ReactStyle getContentStyle() {
        return this.getState("contentStyle", ReactStyle.class);
    }

    /**
     * 设置内容区域样式。
     *
     * @param contentStyle 内容区域样式
     * @return 当前实例
     */
    public ProLayout setContentStyle(ReactStyle contentStyle) {
        this.setState("contentStyle", contentStyle);
        return this;
    }

    /**
     * 获取布局模式（side/top/mix）。
     *
     * @return 布局模式
     */
    public MenuLayout getLayout() {
        return this.getState("layout", MenuLayout.class);
    }

    /**
     * 设置布局模式（side/top/mix）。
     *
     * @param layout 布局模式
     * @return 当前实例
     */
    public ProLayout setLayout(MenuLayout layout) {
        this.setState("layout", layout);
        return this;
    }

    /**
     * 获取内容区域宽度模式（Fluid/Fixed）。
     *
     * @return 内容区域宽度模式
     */
    public String getContentWidth() {
        return this.getState("contentWidth", String.class);
    }

    /**
     * 设置内容区域宽度模式（Fluid/Fixed）。
     *
     * @param contentWidth 内容区域宽度模式
     * @return 当前实例
     */
    public ProLayout setContentWidth(String contentWidth) {
        this.setState("contentWidth", contentWidth);
        return this;
    }

    /**
     * 获取操作引用（用于命令式操作）。
     *
     * @return 操作引用
     */
    public String getActionRef() {
        return this.getState("actionRef", String.class);
    }

    /**
     * 设置操作引用（用于命令式操作）。
     *
     * @param actionRef 操作引用
     * @return 当前实例
     */
    public ProLayout setActionRef(String actionRef) {
        this.setState("actionRef", actionRef);
        return this;
    }

    /**
     * 获取是否固定头部。
     *
     * @return 是否固定头部
     */
    public Boolean getFixedHeader() {
        return this.getState("fixedHeader", Boolean.class);
    }

    /**
     * 设置是否固定头部。
     *
     * @param fixedHeader 是否固定头部
     * @return 当前实例
     */
    public ProLayout setFixedHeader(Boolean fixedHeader) {
        this.setState("fixedHeader", fixedHeader);
        return this;
    }

    /**
     * 获取是否固定侧边栏。
     *
     * @return 是否固定侧边栏
     */
    public Boolean getFixSiderbar() {
        return this.getState("fixSiderbar", Boolean.class);
    }

    /**
     * 设置是否固定侧边栏。
     *
     * @param fixSiderbar 是否固定侧边栏
     * @return 当前实例
     */
    public ProLayout setFixSiderbar(Boolean fixSiderbar) {
        this.setState("fixSiderbar", fixSiderbar);
        return this;
    }

    /**
     * 获取响应式断点。
     *
     * @return 响应式断点配置
     */
    public String getBreakpoint() {
        return this.getState("breakpoint", String.class);
    }

    /**
     * 设置响应式断点。
     *
     * @param breakpoint 响应式断点
     * @return 当前实例
     */
    public ProLayout setBreakpoint(String breakpoint) {
        this.setState("breakpoint", breakpoint);
        return this;
    }

    /**
     * 获取菜单配置。
     *
     * @return 菜单配置
     */
    public String getMenu() {
        return this.getState("menu", String.class);
    }

    /**
     * 设置菜单配置。
     *
     * @param menu 菜单配置
     * @return 当前实例
     */
    public ProLayout setMenu(Menu menu) {
        this.setState("menu", menu);
        return this;
    }

    /**
     * 获取 iconfont 图标 URL。
     *
     * @return iconfont 图标 URL
     */
    public String getIconfontUrl() {
        return this.getState("iconfontUrl", String.class);
    }

    /**
     * 设置 iconfont 图标 URL。
     *
     * @param iconfontUrl iconfont 图标 URL
     * @return 当前实例
     */
    public ProLayout setIconfontUrl(String iconfontUrl) {
        this.setState("iconfontUrl", iconfontUrl);
        return this;
    }

    /**
     * 获取 ProSettings 配置。
     *
     * @return ProSettings 配置
     */
    public String getSettings() {
        return this.getState("settings", String.class);
    }

    /**
     * 设置 ProSettings 配置。
     *
     * @param settings ProSettings 配置
     * @return 当前实例
     */
    public ProLayout setSettings(ProSettings settings) {
        this.setState("settings", settings);
        return this;
    }

    /**
     * 获取侧边栏宽度。
     *
     * @return 侧边栏宽度
     */
    public Double getSiderWidth() {
        return this.getState("siderWidth", Double.class);
    }

    /**
     * 设置侧边栏宽度。
     *
     * @param siderWidth 侧边栏宽度
     * @return 当前实例
     */
    public ProLayout setSiderWidth(Number siderWidth) {
        this.setState("siderWidth", siderWidth);
        return this;
    }

    /**
     * 获取菜单为空时是否隐藏侧边栏。
     *
     * @return 是否隐藏侧边栏
     */
    public Boolean getSuppressSiderWhenMenuEmpty() {
        return this.getState("suppressSiderWhenMenuEmpty", Boolean.class);
    }

    /**
     * 设置菜单为空时是否隐藏侧边栏。
     *
     * @param suppressSiderWhenMenuEmpty 菜单为空时是否隐藏侧边栏
     * @return 当前实例
     */
    public ProLayout setSuppressSiderWhenMenuEmpty(Boolean suppressSiderWhenMenuEmpty) {
        this.setState("suppressSiderWhenMenuEmpty", suppressSiderWhenMenuEmpty);
        return this;
    }

    /**
     * 获取默认是否折叠状态。
     *
     * @return 默认折叠状态
     */
    public Boolean getDefaultCollapsed() {
        return this.getState("defaultCollapsed", Boolean.class);
    }

    /**
     * 设置默认是否折叠。
     *
     * @param defaultCollapsed 默认是否折叠
     * @return 当前实例
     */
    public ProLayout setDefaultCollapsed(Boolean defaultCollapsed) {
        this.setState("defaultCollapsed", defaultCollapsed);
        return this;
    }

    /**
     * 获取当前折叠状态。
     *
     * @return 当前是否折叠
     */
    public Boolean getCollapsed() {
        return this.getState(STATE_COLLAPSED, Boolean.class);
    }

    /**
     * 设置当前折叠状态。
     *
     * @param collapsed 是否折叠
     * @return 当前实例
     */
    public ProLayout setCollapsed(Boolean collapsed) {
        this.setState(STATE_COLLAPSED, collapsed);
        return this;
    }

    /**
     * 获取自定义头部渲染。
     *
     * @return 头部渲染配置
     */
    public String getHeaderRender() {
        return this.getState("headerRender", String.class);
    }

    /**
     * 设置自定义头部渲染。
     *
     * @param headerRender 自定义头部渲染
     * @return 当前实例
     */
    public ProLayout setHeaderRender(String headerRender) {
        this.setState("headerRender", headerRender);
        return this;
    }

    /**
     * 获取自定义头部标题渲染。
     *
     * @return 头部标题渲染配置
     */
    public String getHeaderTitleRender() {
        return this.getState("headerTitleRender", String.class);
    }

    /**
     * 设置自定义头部标题渲染。
     *
     * @param headerTitleRender 自定义头部标题渲染
     * @return 当前实例
     */
    public ProLayout setHeaderTitleRender(String headerTitleRender) {
        this.setState("headerTitleRender", headerTitleRender);
        return this;
    }

    /**
     * 获取自定义头部内容渲染。
     *
     * @return 头部内容渲染配置
     */
    public String getHeaderContentRender() {
        return this.getState("headerContentRender", String.class);
    }

    /**
     * 设置自定义头部内容渲染。
     *
     * @param headerContentRender 自定义头部内容渲染
     * @return 当前实例
     */
    public ProLayout setHeaderContentRender(String headerContentRender) {
        this.setState("headerContentRender", headerContentRender);
        return this;
    }

    /**
     * 获取自定义操作区渲染。
     *
     * @return 操作区渲染配置
     */
    public String getActionsRender() {
        return this.getState("actionsRender", String.class);
    }

    /**
     * 设置自定义操作区渲染。
     *
     * @param actionsRender 自定义操作区渲染
     * @return 当前实例
     */
    public ProLayout setActionsRender(String actionsRender) {
        this.setState("actionsRender", actionsRender);
        return this;
    }

    /**
     * 获取自定义折叠按钮渲染。
     *
     * @return 是否显示折叠按钮
     */
    public Boolean getCollapsedButtonRender() {
        return this.getState("collapsedButtonRender", Boolean.class);
    }

    /**
     * 设置自定义折叠按钮渲染。
     *
     * @param collapsedButtonRender 自定义折叠按钮渲染
     * @return 当前实例
     */
    public ProLayout setCollapsedButtonRender(Boolean collapsedButtonRender) {
        this.setState("collapsedButtonRender", collapsedButtonRender);
        return this;
    }

    /**
     * 获取自定义页脚渲染。
     *
     * @return 页脚渲染配置
     */
    public String getFooterRender() {
        return this.getState("footerRender", String.class);
    }

    /**
     * 设置自定义页脚渲染。
     *
     * @param footerRender 自定义页脚渲染
     * @return 当前实例
     */
    public ProLayout setFooterRender(String footerRender) {
        this.setState("footerRender", footerRender);
        return this;
    }

    /**
     * 获取自定义页面标题渲染。
     *
     * @return 页面标题渲染配置
     */
    public String getPageTitleRender() {
        return this.getState("pageTitleRender", String.class);
    }

    /**
     * 设置自定义页面标题渲染。
     *
     * @param pageTitleRender 自定义页面标题渲染
     * @return 当前实例
     */
    public ProLayout setPageTitleRender(String pageTitleRender) {
        this.setState("pageTitleRender", pageTitleRender);
        return this;
    }

    /**
     * 获取自定义菜单渲染。
     *
     * @return 菜单渲染配置
     */
    public String getMenuRender() {
        return this.getState("menuRender", String.class);
    }

    /**
     * 设置自定义菜单渲染。
     *
     * @param menuRender 自定义菜单渲染
     * @return 当前实例
     */
    public ProLayout setMenuRender(String menuRender) {
        this.setState("menuRender", menuRender);
        return this;
    }

    /**
     * 获取菜单数据处理函数。
     *
     * @return 菜单数据处理函数配置
     */
    public String getPostMenuData() {
        return this.getState("postMenuData", String.class);
    }

    /**
     * 设置菜单数据处理函数。
     *
     * @param postMenuData 菜单数据处理函数
     * @return 当前实例
     */
    public ProLayout setPostMenuData(String postMenuData) {
        this.setState("postMenuData", postMenuData);
        return this;
    }

    /**
     * 获取自定义菜单项渲染。
     *
     * @return 菜单项渲染配置
     */
    public String getMenuItemRender() {
        return this.getState("menuItemRender", String.class);
    }

    /**
     * 设置自定义菜单项渲染。
     *
     * @param menuItemRender 自定义菜单项渲染
     * @return 当前实例
     */
    public ProLayout setMenuItemRender(String menuItemRender) {
        this.setState("menuItemRender", menuItemRender);
        return this;
    }

    /**
     * 获取自定义子菜单项渲染。
     *
     * @return 子菜单项渲染配置
     */
    public String getSubMenuItemRender() {
        return this.getState("subMenuItemRender", String.class);
    }

    /**
     * 设置自定义子菜单项渲染。
     *
     * @param subMenuItemRender 自定义子菜单项渲染
     * @return 当前实例
     */
    public ProLayout setSubMenuItemRender(String subMenuItemRender) {
        this.setState("subMenuItemRender", subMenuItemRender);
        return this;
    }

    /**
     * 获取菜单数据渲染函数。
     *
     * @return 菜单数据渲染函数配置
     */
    public String getMenuDataRender() {
        return this.getState("menuDataRender", String.class);
    }

    /**
     * 设置菜单数据渲染函数。
     *
     * @param menuDataRender 菜单数据渲染函数
     * @return 当前实例
     */
    public ProLayout setMenuDataRender(String menuDataRender) {
        this.setState("menuDataRender", menuDataRender);
        return this;
    }

    /**
     * 获取自定义面包屑渲染。
     *
     * @return 面包屑渲染配置
     */
    public String getBreadcrumbRender() {
        return this.getState("breadcrumbRender", String.class);
    }

    /**
     * 设置自定义面包屑渲染。
     *
     * @param breadcrumbRender 自定义面包屑渲染
     * @return 当前实例
     */
    public ProLayout setBreadcrumbRender(String breadcrumbRender) {
        this.setState("breadcrumbRender", breadcrumbRender);
        return this;
    }

    /**
     * 获取面包屑属性配置。
     *
     * @return 面包屑属性配置
     */
    public String getBreadcrumbProps() {
        return this.getState("breadcrumbProps", String.class);
    }

    /**
     * 设置面包屑属性配置。
     *
     * @param breadcrumbProps 面包屑属性配置
     * @return 当前实例
     */
    public ProLayout setBreadcrumbProps(String breadcrumbProps) {
        this.setState("breadcrumbProps", breadcrumbProps);
        return this;
    }

    /**
     * 获取路由配置。
     *
     * @return 路由配置
     */
    public String getRoute() {
        return this.getState("route", String.class);
    }

    /**
     * 设置路由配置。
     *
     * @param route 路由配置
     * @return 当前实例
     */
    public ProLayout setRoute(RouteItem route) {
        this.setState("route", route);
        return this;
    }

    /**
     * 获取是否禁用移动端适配。
     *
     * @return 是否禁用移动端适配
     */
    public Boolean getDisableMobile() {
        return this.getState("disableMobile", Boolean.class);
    }

    /**
     * 设置是否禁用移动端适配。
     *
     * @param disableMobile 是否禁用移动端适配
     * @return 当前实例
     */
    public ProLayout setDisableMobile(Boolean disableMobile) {
        this.setState("disableMobile", disableMobile);
        return this;
    }

    /**
     * 获取菜单组件属性。
     *
     * @return 菜单组件属性
     */
    public String getMenuProps() {
        return this.getState("menuProps", String.class);
    }

    /**
     * 设置菜单组件属性。
     *
     * @param menuProps 菜单组件属性
     * @return 当前实例
     */
    public ProLayout setMenuProps(String menuProps) {
        this.setState("menuProps", menuProps);
        return this;
    }

    /**
     * 获取水印配置。
     *
     * @return 水印配置
     */
    public String getWaterMarkProps() {
        return this.getState("waterMarkProps", String.class);
    }

    /**
     * 设置水印配置。
     *
     * @param waterMarkProps 水印配置
     * @return 当前实例
     */
    public ProLayout setWaterMarkProps(String waterMarkProps) {
        this.setState("waterMarkProps", waterMarkProps);
        return this;
    }

    /**
     * 设置侧边菜单类型。
     *
     * @param siderMenuType 侧边菜单类型
     * @return 当前实例
     */
    public ProLayout setSiderMenuType(String siderMenuType) {
        this.setState("siderMenuType", siderMenuType);
        return this;
    }

    /**
     * 设置背景图片列表。
     *
     * @param bgLayoutImgList 背景图片列表
     * @return 当前实例
     */
    public ProLayout setBgLayoutImgList(Collection<BgLayoutImg> bgLayoutImgList) {
        this.setState("bgLayoutImgList", bgLayoutImgList);
        return this;
    }

    /**
     * 设置背景图片列表（可变参数形式）。
     *
     * @param bgLayoutImgList 背景图片
     * @return 当前实例
     */
    public ProLayout setBgLayoutImgList(BgLayoutImg... bgLayoutImgList) {
        this.setBgLayoutImgList(List.of(bgLayoutImgList));
        return this;
    }

    /**
     * 设置菜单底部自定义组件。
     *
     * @param menuFooterComponent 菜单底部组件
     * @return 当前实例
     */
    public ProLayout setMenuFooter(Component menuFooterComponent) {
        Objects.requireNonNull(menuFooterComponent, "menuFooterComponent must not be null");
        Element menuFooterWrapper = this.getContentElement("menuFooterWrapper");
        menuFooterWrapper.removeAllChildren();
        menuFooterWrapper.appendChild(menuFooterComponent.getElement());
        return this;
    }

    /**
     * 设置默认展开的菜单 key 列表。
     *
     * @param defaultOpenKeys 默认展开的菜单 key 列表
     * @return 当前实例
     */
    public ProLayout setDefaultOpenKeys(List<String> defaultOpenKeys) {
        this.setState("defaultOpenKeys", defaultOpenKeys);
        return this;
    }

    /**
     * 获取主题色。
     *
     * @return 主题色
     */
    public String getColorPrimary() {
        return this.getState("colorPrimary", String.class);
    }

    /**
     * 设置主题色。
     *
     * @param colorPrimary 主题色
     * @return 当前实例
     */
    public ProLayout setColorPrimary(String colorPrimary) {
        this.setState("colorPrimary", colorPrimary);
        return this;
    }

    private ProLayout setHasMenuHeaderRender(boolean hasMenuHeaderRender) {
        this.setState("hasMenuHeaderRender", hasMenuHeaderRender);
        return this;
    }

    /**
     * 不支持此操作。
     *
     * @return 不支持
     * @throws UnsupportedOperationException 始终抛出此异常
     */
    public String getMenuHeaderRender() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置菜单头部文本。
     *
     * @param menuHeaderRenderText 菜单头部文本
     * @return 当前实例
     */
    public ProLayout setMenuHeaderRenderText(String menuHeaderRenderText) {
        this.setHasMenuHeaderRender(true);
        Element menuHeaderRenderWrapper = this.getContentElement("menuHeaderRenderWrapper");
        menuHeaderRenderWrapper.setText(menuHeaderRenderText);
        return this;
    }

    /**
     * 设置菜单头部自定义组件，null 则移除。
     *
     * @param menuHeaderRender 菜单头部自定义组件，null 则移除
     * @return 当前实例
     */
    public ProLayout setMenuHeaderRender(Component menuHeaderRender) {
        Element menuHeaderRenderWrapper = this.getContentElement("menuHeaderRenderWrapper");
        if (menuHeaderRender == null) {
            this.setHasMenuHeaderRender(false);
            menuHeaderRenderWrapper.removeAllChildren();
        } else {
            this.setHasMenuHeaderRender(true);
            menuHeaderRenderWrapper.removeAllChildren();
            menuHeaderRenderWrapper.appendChild(menuHeaderRender.getElement());
        }
        return this;
    }

    private ProLayout setHasLinks(boolean hasLinks) {
        this.setState("hasLinks", hasLinks);
        return this;
    }

    /**
     * 不支持此操作。
     *
     * @return 不支持
     * @throws UnsupportedOperationException 始终抛出此异常
     */
    public String getLinks() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置底部链接文本。
     *
     * @param linksText 底部链接文本
     * @return 当前实例
     */
    public ProLayout setLinksText(String linksText) {
        this.setHasLinks(true);
        Element linksWrapper = this.getContentElement("linksWrapper");
        linksWrapper.setText(linksText);
        return this;
    }

    /**
     * 设置底部链接自定义组件，null 则移除。
     *
     * @param links 底部链接自定义组件，null 则移除
     * @return 当前实例
     */
    public ProLayout setLinks(Component links) {
        Element linksWrapper = this.getContentElement("linksWrapper");
        if (links == null) {
            this.setHasLinks(false);
            linksWrapper.removeAllChildren();
        } else {
            this.setHasLinks(true);
            linksWrapper.removeAllChildren();
            linksWrapper.appendChild(links.getElement());
        }
        return this;
    }

    /**
     * 添加菜单头部点击事件监听器。
     *
     * @param listener 菜单头部点击事件监听器
     * @return 当前实例
     */
    public ProLayout addMenuHeaderClickListener(ComponentEventListener<ProLayoutMenuHeaderClickEvent> listener) {
        super.addListener(ProLayoutMenuHeaderClickEvent.class, listener);
        return this;
    }

    /**
     * 添加 Top 模式下菜单头部点击事件监听器。
     *
     * @param listener Top 模式下菜单头部点击事件监听器
     * @return 当前实例
     */
    public ProLayout
        addTopMixMenuHeaderClickListener(ComponentEventListener<ProLayoutTopMixMenuHeaderClickEvent> listener) {
        super.addListener(ProLayoutTopMixMenuHeaderClickEvent.class, listener);
        return this;
    }

    /**
     * 添加侧边栏折叠事件监听器。
     *
     * @param listener 侧边栏折叠事件监听器
     * @return 当前实例
     */
    public ProLayout addCollapseListener(ComponentEventListener<ProLayoutCollapseEvent> listener) {
        super.addListener(ProLayoutCollapseEvent.class, listener);
        return this;
    }

    /**
     * 添加页面切换事件监听器。
     *
     * @param listener 页面切换事件监听器
     * @return 当前实例
     */
    public ProLayout addPageChangeListener(ComponentEventListener<ProLayoutPageChangeEvent> listener) {
        super.addListener(ProLayoutPageChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加菜单项点击事件监听器。
     *
     * @param listener 菜单项点击事件监听器
     * @return 当前实例
     */
    public ProLayout addMenuItemClickListener(ComponentEventListener<ProLayoutMenuItemClickEvent> listener) {
        super.addListener(ProLayoutMenuItemClickEvent.class, listener);
        return this;
    }

    /**
     * 设置布局标题。
     *
     * @param title 布局标题
     * @return 当前实例
     */
    public ProLayout setTitle(String title) {
        this.setState("title2", title);
        return this;
    }

    /**
     * 不支持此操作。请使用 {@link #setTitle(String)} 设置标题。
     *
     * @return 不支持
     * @throws UnsupportedOperationException 始终抛出此异常
     */
    public String getTitle() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置布局 logo URL。
     *
     * @param logo 布局 logo URL
     * @return 当前实例
     */
    public ProLayout setLogo(String logo) {
        this.setState("logo", logo);
        return this;
    }

    /**
     * 不支持此操作。请使用 {@link #setLogo(String)} 设置 logo。
     *
     * @return 不支持
     * @throws UnsupportedOperationException 始终抛出此异常
     */
    public String getLogo() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置头部标题自定义组件。
     *
     * @param headerTitleComponent 头部标题自定义组件
     * @return 当前实例
     */
    public ProLayout setHeaderTitle(Component headerTitleComponent) {
        Objects.requireNonNull(headerTitleComponent, "Children must not be null");
        Element headerTitleWrapper = this.getContentElement("headerTitleWrapper");
        headerTitleWrapper.removeAllChildren();
        headerTitleWrapper.appendChild(headerTitleComponent.getElement());
        return this;
    }

    /**
     * 设置头部标题渲染回调。
     *
     * @param headTitleRender 头部标题渲染回调
     * @return 当前实例
     */
    public ProLayout setHeadTitleRender(HeadTitleRender headTitleRender) {
        this.headTitleRender = headTitleRender;
        return this;
    }

    /**
     * 前端回调 - 触发头部标题渲染。
     *
     * @param param 渲染参数（包含 logo、title、collapsed）
     */
    @ClientCallable
    private void onHeaderTitleRender(JsonObject param) {
        if (this.headTitleRender == null) {
            return;
        }
        String logo = VaadinJsonUtils.getString(param, "logo");
        String title = VaadinJsonUtils.getString(param, "title");
        boolean collapsed = VaadinJsonUtils.getBoolean(param, STATE_COLLAPSED, false);
        Component componentRendered = this.headTitleRender.render(logo, title, collapsed);
        Element headerTitleWrapper = this.getContentElement("headerTitleWrapper");
        headerTitleWrapper.removeAllChildren();
        headerTitleWrapper.appendChild(componentRendered.getElement());
    }

    /**
     * 获取头像属性配置。
     *
     * @return 头像属性配置
     */
    public String getAvatarProps() {
        return this.getState("avatarProps", String.class);
    }

    /**
     * 设置头像属性配置。
     *
     * @param avatarProps 头像属性配置
     * @return 当前实例
     */
    public ProLayout setAvatarProps(AvatarProps avatarProps) {
        this.setState("avatarProps", avatarProps);
        this.avatarProps = avatarProps;
        if (avatarProps != null && avatarProps.getRender() == null) {
            avatarProps.setRender(this::getDefaultAvatarComponent);
        }
        return this;
    }

    /**
     * 前端回调 - 触发头像渲染。
     *
     * @param param 渲染参数（包含 title、src、size）
     */
    @ClientCallable
    private void onAvatarRender(JsonObject param) {
        Element avatarWrapper = this.getContentElement("avatarWrapper");
        avatarWrapper.removeAllChildren();
        if (this.avatarProps == null || this.avatarProps.getRender() == null) {
            return;
        }
        String title = VaadinJsonUtils.getString(param, "title");
        String src = VaadinJsonUtils.getString(param, "src");
        String size = VaadinJsonUtils.getString(param, "size");
        Component componentRendered = this.avatarProps.getRender().render(title, src, size);
        avatarWrapper.appendChild(componentRendered.getElement());
    }

    /**
     * 获取默认头像组件（Avatar + 用户名文本）。
     *
     * @param title 用户名
     * @param src 头像图片 URL
     * @param size 头像尺寸
     * @return 默认头像组件
     */
    protected Component getDefaultAvatarComponent(String title, String src, String size) {
        Span container = new Span();
        Avatar avatar = new Avatar();
        avatar.setSize(size);
        avatar.setSrc(src);
        Span spanTitle = new Span(title);
        spanTitle.getStyle().set("margin-inline-start", "8px");
        container.add(avatar, spanTitle);
        return container;
    }

    /**
     * 头部标题渲染函数式接口。
     *
     * @see <a href="https://procomponents.ant.design/components/layout">ProLayout 官方文档</a>
     */
    @FunctionalInterface
    public interface HeadTitleRender {
        /**
         * 渲染头部标题。
         *
         * @param var1 logo URL
         * @param var2 标题文本
         * @param var3 是否折叠
         * @return 渲染后的组件
         */
        Component render(String var1, String var2, boolean var3);
    }
}
