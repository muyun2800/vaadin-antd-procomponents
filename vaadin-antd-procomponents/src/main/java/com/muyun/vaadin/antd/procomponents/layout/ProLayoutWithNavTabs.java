
package com.muyun.vaadin.antd.procomponents.layout;

import java.io.Serializable;
import java.util.*;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.procomponents.layout.navtabs.NavTabItem;
import com.muyun.vaadin.antd.procomponents.layout.navtabs.NavTabs;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.HasElement;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.dom.Style;
import com.vaadin.flow.router.RouteConfiguration;
import com.vaadin.flow.router.RouterLayout;

/**
 * 带导航标签页的布局组件，支持多页签管理与页面缓存。
 * <p>
 * 继承自 {@link ProLayout}，实现 {@link RouterLayout} 接口， 在顶部提供导航标签栏（{@link NavTabs}），用户可以在多个页面之间通过标签页切换，
 * 已访问的页面组件会被缓存，切换时不会重新创建，从而提升性能与用户体验。
 * </p>
 *
 * @see ProLayout
 * @see NavTabs
 */
public class ProLayoutWithNavTabs extends ProLayout implements RouterLayout {
    /** 页面组件缓存，以路由 ID 为 key 缓存已渲染的页面组件，避免重复创建 */
    transient Map<String, Component> contentComponentCache = new HashMap<>();
    /** 导航标签栏，展示当前已打开的页面标签并支持切换、关闭等操作 */
    NavTabs navTabs;
    /** 标签内容容器，用于承载所有已缓存的页面组件 */
    Div tabContentContainer;
    /** 刷新标志，为 true 时表示下次移除布局内容时需要销毁并重建组件（而非仅隐藏） */
    boolean refreshFlag = false;

    /**
     * 构造函数，初始化导航标签页和内容容器，设置事件处理器及默认内容样式。
     * <p>
     * 创建 {@link NavTabs} 实例并追加到内容包装元素中， 创建 {@link Div} 作为标签内容容器并设置 100% 宽高与自动滚动， 同时设置默认的内容区域样式（内边距、溢出滚动、高度自适应）， 最后调用
     * {@link #initEventHandler()} 初始化标签页相关事件。
     * </p>
     */
    public ProLayoutWithNavTabs() {
        Element contentWrapper = this.getContentElement("contentWrapper");
        this.navTabs = new NavTabs();
        contentWrapper.appendChild(this.navTabs.getElement());
        this.tabContentContainer = new Div();
        this.tabContentContainer.getStyle().setHeight("100%").setWidth("100%").setOverflow(Style.Overflow.AUTO);
        contentWrapper.appendChild(this.tabContentContainer.getElement());
        ReactStyle contentStyle = new ReactStyle();
        contentStyle.set("padding", "5px");
        contentStyle.set("overflow", "auto");
        contentStyle.set("height", "calc(100vh - 56px)");
        this.setContentStyle(contentStyle);
        this.initEventHandler();
    }

    /**
     * 初始化标签页相关事件处理。
     * <p>
     * 注册以下事件监听：
     * <ul>
     * <li>菜单点击 → 打开对应标签页</li>
     * <li>标签切换 → 路由导航到对应页面</li>
     * <li>右键菜单 → 刷新当前标签页</li>
     * <li>右键菜单 → 关闭当前标签页</li>
     * <li>右键菜单 → 关闭其他标签页</li>
     * <li>右键菜单 → 关闭全部标签页</li>
     * </ul>
     * </p>
     */
    void initEventHandler() {
        this.addMenuItemClickListener(event -> {
        });

        this.addMenuItemClickListener(event -> {
            String route = event.getPath();
            String tabName = event.getName();
            this.openNavTab(route, tabName, true);
        });
        this.navTabs.addChangeListener(event -> UI.getCurrent().navigate(event.getActiveKey()));
        this.navTabs.addRemoveListener(event -> this.handleRemoveTab(event.getTargetKey()));
        this.navTabs.addContextMenuRefreshListener(event -> {
            String targetKey = event.getTargetKey();
            this.navTabs.setActiveKey(targetKey);
            UI.getCurrent().navigate(targetKey);
            this.refreshFlag = true;
            UI.getCurrent().refreshCurrentRoute(false);
        });
        this.navTabs.addContextMenuCloseListener(event -> this.handleRemoveTab(event.getTargetKey()));
        this.navTabs.addContextMenuCloseOthersListener(event -> {
            List<String> closableTabKeyList = this.navTabs.getClosableTabKeyListAndExcludeKey(event.getTargetKey());
            for (String key : closableTabKeyList) {
                this.handleRemoveTab(key);
            }
        });
        this.navTabs.addContextMenuCloseAllListener((ComponentEventListener & Serializable)event -> {
            for (String key : this.navTabs.getClosableTabKeyList()) {
                this.handleRemoveTab(key);
            }
        });
    }

    /**
     * 处理移除标签页，关闭指定标签并激活相邻标签。
     * <p>
     * 从导航标签栏中移除指定路由对应的标签，获取移除后应激活的相邻标签 key， 若存在则导航到该标签对应的路由，最后从 DOM 和缓存中移除该页面组件。
     * </p>
     *
     * @param targetKey 要移除的标签页对应的路由 key
     */
    public void handleRemoveTab(String targetKey) {
        String newActivateKey = this.navTabs.removeTab(targetKey);
        if (newActivateKey != null) {
            UI.getCurrent().navigate(newActivateKey);
        }
        this.removeViewFromDomAndCache(targetKey);
    }

    /**
     * 从 DOM 和缓存中移除页面组件。
     * <p>
     * 根据路由 key 从 {@link #contentComponentCache} 中获取对应的页面组件， 若存在则将其从 DOM 树中移除，并从缓存中删除该条目。
     * </p>
     *
     * @param targetKey 要移除的页面组件对应的路由 key
     */
    private void removeViewFromDomAndCache(String targetKey) {
        Component componentInCache = this.contentComponentCache.get(targetKey);
        if (componentInCache != null) {
            componentInCache.getElement().removeFromParent();
            this.contentComponentCache.remove(targetKey);
        }
    }

    /**
     * 打开或激活指定路由的标签页。
     * <p>
     * 若路由为 http 链接则直接跳过不处理； 若该路由对应的标签页不存在，则创建新标签并添加到导航标签栏； 最后将该标签设置为激活状态并导航到对应路由。
     * </p>
     *
     * @param route 路由路径
     * @param tabName 标签页显示名称
     * @param closeable 标签页是否可关闭
     */
    public void openNavTab(String route, String tabName, boolean closeable) {
        if (route.startsWith("http")) {
            return;
        }
        if (!this.navTabs.exists(route)) {
            NavTabItem tabItem = new NavTabItem(route, tabName);
            tabItem.setClosable(closeable);
            this.navTabs.addTab(tabItem);
        }
        this.navTabs.setActiveKey(route);
        UI.getCurrent().navigate(route);
    }

    /**
     * {@inheritDoc}
     * <p>
     * 显示路由布局内容（带缓存）。 将内容组件的 ID 设置为对应路由路径，通过 {@link #addComponentWithCache(Component)} 添加到内容容器， 并将导航标签栏的激活 key 设置为当前路由。
     * </p>
     *
     * @param content 要显示的路由布局内容
     */
    @Override
    public void showRouterLayoutContent(HasElement content) {
        if (content instanceof Component contentComponent) {
            String route = RouteConfiguration.forSessionScope().getUrl(contentComponent.getClass());
            String id = "/" + route;
            contentComponent.setId(id);
            this.addComponentWithCache(contentComponent);
            this.navTabs.setActiveKey(id);
        }
    }

    /**
     * {@inheritDoc}
     * <p>
     * 移除路由布局内容（隐藏或刷新）。 若 {@link #refreshFlag} 为 true，则从 DOM 和缓存中彻底销毁该组件（用于刷新场景）； 否则仅将组件的 display 样式设置为 NONE
     * 进行隐藏（保留缓存以便后续快速切换）。
     * </p>
     *
     * @param oldContent 要移除的路由布局内容
     */
    @Override
    public void removeRouterLayoutContent(HasElement oldContent) {
        if (oldContent instanceof Component component) {
            Optional<String> idOptional = component.getId();
            if (idOptional.isEmpty()) {
                return;
            }
            String id = idOptional.get();
            Component componentInCache = this.contentComponentCache.get(id);
            if (componentInCache != null) {
                if (this.refreshFlag) {
                    componentInCache.getElement().removeFromTree();
                    this.contentComponentCache.remove(id);
                    this.refreshFlag = false;
                } else {
                    componentInCache.getStyle().setDisplay(Style.Display.NONE);
                }
            }
        }
    }

    /**
     * 添加组件到内容容器（带缓存）。
     * <p>
     * 若该组件已存在于缓存中，则将其 display 样式设置为 BLOCK 以显示； 否则将组件放入缓存并添加到 {@link #tabContentContainer} 中。
     * </p>
     *
     * @param child 要添加的页面组件，不能为 null
     * @throws NullPointerException 如果 child 为 null
     */
    private void addComponentWithCache(Component child) {
        Objects.requireNonNull(child, "Children must not be null");
        Optional<String> idOptional = child.getId();
        if (idOptional.isEmpty()) {
            return;
        }
        String id = idOptional.get();
        Component componentInCache = this.contentComponentCache.get(id);
        if (componentInCache != null) {
            componentInCache.getStyle().setDisplay(Style.Display.BLOCK);
        } else {
            this.contentComponentCache.put(id, child);
            this.tabContentContainer.add(child);
        }
    }
}
