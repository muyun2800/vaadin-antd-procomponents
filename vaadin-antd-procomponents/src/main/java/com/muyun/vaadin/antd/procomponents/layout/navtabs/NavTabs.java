
package com.muyun.vaadin.antd.procomponents.layout.navtabs;

import java.util.ArrayList;
import java.util.List;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.procomponents.layout.navtabs.event.*;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.react.ReactAdapterComponent;
import com.vaadin.flow.dom.Element;

import cn.hutool.core.collection.CollUtil;

/**
 * 导航标签栏组件。封装了 Ant Design Tabs 的可编辑标签功能，支持标签的添加、删除、切换以及右键菜单操作（刷新、关闭、关闭其他、关闭全部）。
 *
 * @see ProLayoutWithNavTabs
 * @see NavTabItem
 */
@JsModule(value = "./antd/procomponents/layout/nav-tabs.tsx")
@CssImport(value = "./antd/procomponents/layout/nav-tabs.css")
@Tag(value = "antd-nav-tabs")
public class NavTabs extends ReactAdapterComponent {
    /** 当前激活标签键名常量 */
    public static final String STATE_ACTIVE_KEY = "activeKey";
    /** 标签项列表 */
    final List<NavTabItem> items = new ArrayList<>();

    /**
     * 初始化为可编辑卡片模式，隐藏新增按钮
     */
    public NavTabs() {
        this.setType("editable-card");
        this.setHideAdd(true);
        ReactStyle tabBarStyle = new ReactStyle();
        this.setTabBarStyle(tabBarStyle);
        this.addStateChangeListener(STATE_ACTIVE_KEY, Object.class, p -> {
        });
    }

    /**
     * 获取当前激活标签的 key
     *
     * @return 当前激活标签的 key
     */
    public String getActiveKey() {
        return this.getState(STATE_ACTIVE_KEY, String.class);
    }

    /**
     * 设置当前激活标签的 key
     *
     * @param activeKey 激活标签的 key
     * @return 当前组件实例
     */
    public NavTabs setActiveKey(String activeKey) {
        this.setState(STATE_ACTIVE_KEY, activeKey);
        return this;
    }

    /**
     * 获取是否启用动画
     *
     * @return 是否启用动画
     */
    public Boolean getAnimated() {
        return this.getState("animated", Boolean.class);
    }

    /**
     * 设置是否启用动画
     *
     * @param animated 是否启用动画
     * @return 当前组件实例
     */
    public NavTabs setAnimated(Boolean animated) {
        this.setState("animated", animated);
        return this;
    }

    /**
     * 获取是否居中显示标签
     *
     * @return 是否居中显示标签
     */
    public Boolean getCentered() {
        return this.getState("centered", Boolean.class);
    }

    /**
     * 设置是否居中显示标签
     *
     * @param centered 是否居中显示标签
     * @return 当前组件实例
     */
    public NavTabs setCentered(Boolean centered) {
        this.setState("centered", centered);
        return this;
    }

    /**
     * 获取默认激活标签的 key
     *
     * @return 默认激活标签的 key
     */
    public String getDefaultActiveKey() {
        return this.getState("defaultActiveKey", String.class);
    }

    /**
     * 设置默认激活标签的 key
     *
     * @param defaultActiveKey 默认激活标签的 key
     * @return 当前组件实例
     */
    public NavTabs setDefaultActiveKey(String defaultActiveKey) {
        this.setState("defaultActiveKey", defaultActiveKey);
        return this;
    }

    /**
     * 获取是否隐藏新增按钮
     *
     * @return 是否隐藏新增按钮
     */
    public Boolean getHideAdd() {
        return this.getState("hideAdd", Boolean.class);
    }

    /**
     * 设置是否隐藏新增按钮
     *
     * @param hideAdd 是否隐藏新增按钮
     * @return 当前组件实例
     */
    public NavTabs setHideAdd(Boolean hideAdd) {
        this.setState("hideAdd", hideAdd);
        return this;
    }

    /**
     * 获取指示器配置
     *
     * @return 指示器配置
     */
    public Double getIndicator() {
        return this.getState("indicator", Double.class);
    }

    /**
     * 设置指示器配置
     *
     * @param indicator 指示器配置
     * @return 当前组件实例
     */
    public NavTabs setIndicator(Number indicator) {
        this.setState("indicator", indicator);
        return this;
    }

    /**
     * 获取标签项列表
     *
     * @return 标签项列表
     */
    public List<NavTabItem> getItems() {
        return this.items;
    }

    /**
     * 获取所有可关闭标签的 key 列表
     *
     * @return 可关闭标签的 key 列表
     */
    public List<String> getClosableTabKeyList() {
        ArrayList<String> closableTabKeyList = new ArrayList<>();
        for (NavTabItem item : this.items) {
            if (item.getClosable() == null || !item.getClosable().booleanValue())
                continue;
            closableTabKeyList.add(item.getKey());
        }
        return closableTabKeyList;
    }

    /**
     * 获取可关闭标签的 key 列表（排除指定 key）
     *
     * @param excludeTabKey 需要排除的标签 key
     * @return 可关闭标签的 key 列表（已排除指定 key）
     */
    public List<String> getClosableTabKeyListAndExcludeKey(String excludeTabKey) {
        ArrayList<String> closableTabKeyList = new ArrayList<>();
        for (NavTabItem item : this.items) {
            if (item.getClosable() == null || !item.getClosable().booleanValue() || item.getKey().equals(excludeTabKey))
                continue;
            closableTabKeyList.add(item.getKey());
        }
        return closableTabKeyList;
    }

    /**
     * 获取更多配置
     *
     * @return 更多配置
     */
    public String getMore() {
        return this.getState("more", String.class);
    }

    /**
     * 设置更多配置
     *
     * @param more 更多配置
     * @return 当前组件实例
     */
    public NavTabs setMore(String more) {
        this.setState("more", more);
        return this;
    }

    /**
     * 获取弹出层样式类名
     *
     * @return 弹出层样式类名
     */
    public String getPopupClassName() {
        return this.getState("popupClassName", String.class);
    }

    /**
     * 设置弹出层样式类名
     *
     * @param popupClassName 弹出层样式类名
     * @return 当前组件实例
     */
    public NavTabs setPopupClassName(String popupClassName) {
        this.setState("popupClassName", popupClassName);
        return this;
    }

    /**
     * 获取自定义标签栏配置
     *
     * @return 自定义标签栏配置
     */
    public String getRenderTabBar() {
        return this.getState("renderTabBar", String.class);
    }

    /**
     * 设置自定义标签栏配置
     *
     * @param renderTabBar 自定义标签栏配置
     * @return 当前组件实例
     */
    public NavTabs setRenderTabBar(String renderTabBar) {
        this.setState("renderTabBar", renderTabBar);
        return this;
    }

    /**
     * 获取标签栏尺寸
     *
     * @return 标签栏尺寸
     */
    public String getSize() {
        return this.getState("size", String.class);
    }

    /**
     * 设置标签栏尺寸
     *
     * @param size 标签栏尺寸
     * @return 当前组件实例
     */
    public NavTabs setSize(String size) {
        this.setState("size", size);
        return this;
    }

    /**
     * 获取标签间距
     *
     * @return 标签间距
     */
    public Double getTabBarGutter() {
        return this.getState("tabBarGutter", Double.class);
    }

    /**
     * 设置标签间距
     *
     * @param tabBarGutter 标签间距
     * @return 当前组件实例
     */
    public NavTabs setTabBarGutter(Number tabBarGutter) {
        this.setState("tabBarGutter", tabBarGutter);
        return this;
    }

    /**
     * 获取标签栏样式
     *
     * @return 标签栏样式
     */
    public ReactStyle getTabBarStyle() {
        return this.getState("tabBarStyle", ReactStyle.class);
    }

    /**
     * 设置标签栏样式
     *
     * @param tabBarStyle 标签栏样式
     * @return 当前组件实例
     */
    public NavTabs setTabBarStyle(ReactStyle tabBarStyle) {
        this.setState("tabBarStyle", tabBarStyle);
        return this;
    }

    /**
     * 获取标签位置
     *
     * @return 标签位置
     */
    public String getTabPosition() {
        return this.getState("tabPosition", String.class);
    }

    /**
     * 设置标签位置
     *
     * @param tabPosition 标签位置
     * @return 当前组件实例
     */
    public NavTabs setTabPosition(String tabPosition) {
        this.setState("tabPosition", tabPosition);
        return this;
    }

    /**
     * 获取标签类型
     *
     * @return 标签类型
     */
    public String getType() {
        return this.getState("type", String.class);
    }

    /**
     * 设置标签类型
     *
     * @param type 标签类型
     * @return 当前组件实例
     */
    public NavTabs setType(String type) {
        this.setState("type", type);
        return this;
    }

    /**
     * 设置是否有新增图标
     *
     * @param hasAddIcon 是否有新增图标
     * @return 当前组件实例
     */
    private NavTabs setHasAddIcon(boolean hasAddIcon) {
        this.setState("hasAddIcon", hasAddIcon);
        return this;
    }

    /**
     * 获取新增按钮图标（不支持直接获取）
     *
     * @return 无返回值，始终抛出 {@link UnsupportedOperationException}
     * @throws UnsupportedOperationException 不支持该操作
     */
    public String getAddIcon() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置新增按钮图标（文本形式）
     *
     * @param addIconText 新增按钮的文本内容
     * @return 当前组件实例
     */
    public NavTabs setAddIconText(String addIconText) {
        this.setHasAddIcon(true);
        Element addIconWrapper = this.getContentElement("addIconWrapper");
        addIconWrapper.setText(addIconText);
        return this;
    }

    /**
     * 设置新增按钮图标（组件形式）
     *
     * @param addIcon 新增按钮图标组件，传 {@code null} 则移除图标
     * @return 当前组件实例
     */
    public NavTabs setAddIcon(Component addIcon) {
        Element addIconWrapper = this.getContentElement("addIconWrapper");
        if (addIcon == null) {
            this.setHasAddIcon(false);
            addIconWrapper.removeAllChildren();
        } else {
            this.setHasAddIcon(true);
            addIconWrapper.removeAllChildren();
            addIconWrapper.appendChild(addIcon.getElement());
        }
        return this;
    }

    /**
     * 设置是否有移除图标
     *
     * @param hasRemoveIcon 是否有移除图标
     * @return 当前组件实例
     */
    private NavTabs setHasRemoveIcon(boolean hasRemoveIcon) {
        this.setState("hasRemoveIcon", hasRemoveIcon);
        return this;
    }

    /**
     * 获取移除按钮图标（不支持直接获取）
     *
     * @return 无返回值，始终抛出 {@link UnsupportedOperationException}
     * @throws UnsupportedOperationException 不支持该操作
     */
    public String getRemoveIcon() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置移除按钮图标（文本形式）
     *
     * @param removeIconText 移除按钮的文本内容
     * @return 当前组件实例
     */
    public NavTabs setRemoveIconText(String removeIconText) {
        this.setHasRemoveIcon(true);
        Element removeIconWrapper = this.getContentElement("removeIconWrapper");
        removeIconWrapper.setText(removeIconText);
        return this;
    }

    /**
     * 设置移除按钮图标（组件形式）
     *
     * @param removeIcon 移除按钮图标组件，传 {@code null} 则移除图标
     * @return 当前组件实例
     */
    public NavTabs setRemoveIcon(Component removeIcon) {
        Element removeIconWrapper = this.getContentElement("removeIconWrapper");
        if (removeIcon == null) {
            this.setHasRemoveIcon(false);
            removeIconWrapper.removeAllChildren();
        } else {
            this.setHasRemoveIcon(true);
            removeIconWrapper.removeAllChildren();
            removeIconWrapper.appendChild(removeIcon.getElement());
        }
        return this;
    }

    /**
     * 设置是否有标签栏额外内容
     *
     * @param hasTabBarExtraContent 是否有标签栏额外内容
     * @return 当前组件实例
     */
    private NavTabs setHasTabBarExtraContent(boolean hasTabBarExtraContent) {
        this.setState("hasTabBarExtraContent", hasTabBarExtraContent);
        return this;
    }

    /**
     * 获取标签栏额外内容（不支持直接获取）
     *
     * @return 无返回值，始终抛出 {@link UnsupportedOperationException}
     * @throws UnsupportedOperationException 不支持该操作
     */
    public String getTabBarExtraContent() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置标签栏额外内容（文本形式）
     *
     * @param tabBarExtraContentText 标签栏额外内容的文本
     * @return 当前组件实例
     */
    public NavTabs setTabBarExtraContentText(String tabBarExtraContentText) {
        this.setHasTabBarExtraContent(true);
        Element tabBarExtraContentWrapper = this.getContentElement("tabBarExtraContentWrapper");
        tabBarExtraContentWrapper.setText(tabBarExtraContentText);
        return this;
    }

    /**
     * 设置标签栏额外内容（组件形式）
     *
     * @param tabBarExtraContent 标签栏额外内容组件，传 {@code null} 则移除内容
     * @return 当前组件实例
     */
    public NavTabs setTabBarExtraContent(Component tabBarExtraContent) {
        Element tabBarExtraContentWrapper = this.getContentElement("tabBarExtraContentWrapper");
        if (tabBarExtraContent == null) {
            this.setHasTabBarExtraContent(false);
            tabBarExtraContentWrapper.removeAllChildren();
        } else {
            this.setHasTabBarExtraContent(true);
            tabBarExtraContentWrapper.removeAllChildren();
            tabBarExtraContentWrapper.appendChild(tabBarExtraContent.getElement());
        }
        return this;
    }

    /**
     * 判断指定 key 的标签是否存在
     *
     * @param key 标签的 key
     * @return 如果存在返回 {@code true}，否则返回 {@code false}
     */
    public boolean exists(String key) {
        return this.items.stream().anyMatch(item -> item.getKey().equals(key));
    }

    /**
     * 添加标签项
     *
     * @param item 要添加的标签项
     */
    public void addTab(NavTabItem item) {
        this.items.add(item);
        this.setState("items", this.items);
    }

    /**
     * 移除标签项，返回新的激活标签 key
     *
     * @param targetKey 要移除的标签 key
     * @return 移除后新的激活标签 key，如果没有可激活的标签则返回 {@code null}
     */
    public String removeTab(String targetKey) {
        int lastIndex = -1;
        for (int i = 0; i < this.items.size(); ++i) {
            NavTabItem item = this.items.get(i);
            if (!item.getKey().equals(targetKey))
                continue;
            lastIndex = i - 1;
            break;
        }
        this.items.removeIf(item1 -> item1.getKey().equals(targetKey));
        this.setState("items", this.items);
        if (CollUtil.isNotEmpty(this.items) && lastIndex >= 0) {
            String newActiveKey = this.items.get(lastIndex).getKey();
            this.setActiveKey(newActiveKey);
            return newActiveKey;
        }
        return null;
    }

    /**
     * 添加标签切换事件监听器
     *
     * @param listener 标签切换事件监听器
     * @return 当前组件实例
     */
    public NavTabs addChangeListener(ComponentEventListener<NavTabsChangeEvent> listener) {
        super.addListener(NavTabsChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加标签移除事件监听器
     *
     * @param listener 标签移除事件监听器
     * @return 当前组件实例
     */
    public NavTabs addRemoveListener(ComponentEventListener<NavTabsRemoveEvent> listener) {
        super.addListener(NavTabsRemoveEvent.class, listener);
        return this;
    }

    /**
     * 添加右键菜单刷新事件监听器
     *
     * @param listener 右键菜单刷新事件监听器
     * @return 当前组件实例
     */
    public NavTabs addContextMenuRefreshListener(ComponentEventListener<NavTabsContextMenuRefreshEvent> listener) {
        super.addListener(NavTabsContextMenuRefreshEvent.class, listener);
        return this;
    }

    /**
     * 添加右键菜单关闭事件监听器
     *
     * @param listener 右键菜单关闭事件监听器
     * @return 当前组件实例
     */
    public NavTabs addContextMenuCloseListener(ComponentEventListener<NavTabsContextMenuCloseEvent> listener) {
        super.addListener(NavTabsContextMenuCloseEvent.class, listener);
        return this;
    }

    /**
     * 添加右键菜单关闭其他事件监听器
     *
     * @param listener 右键菜单关闭其他事件监听器
     * @return 当前组件实例
     */
    public NavTabs
        addContextMenuCloseOthersListener(ComponentEventListener<NavTabsContextMenuCloseOthersEvent> listener) {
        super.addListener(NavTabsContextMenuCloseOthersEvent.class, listener);
        return this;
    }

    /**
     * 添加右键菜单关闭全部事件监听器
     *
     * @param listener 右键菜单关闭全部事件监听器
     * @return 当前组件实例
     */
    public NavTabs addContextMenuCloseAllListener(ComponentEventListener<NavTabsContextMenuCloseAllEvent> listener) {
        super.addListener(NavTabsContextMenuCloseAllEvent.class, listener);
        return this;
    }
}
