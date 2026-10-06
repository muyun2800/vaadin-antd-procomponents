
package com.muyun.vaadin.antd.procomponents.layout.navtabs.event;

import com.muyun.vaadin.antd.procomponents.layout.navtabs.NavTabs;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import lombok.Getter;
import lombok.ToString;

/**
 * 右键菜单刷新事件，当用户通过右键菜单选择刷新标签时触发。
 *
 * @see NavTabs
 */
@DomEvent(value = "tabsContextMenuCloseRefresh")
@Getter
@ToString
public class NavTabsContextMenuRefreshEvent extends ComponentEvent<NavTabs> {
    /** 目标标签 key */
    private String targetKey;

    /**
     * 构造右键菜单刷新事件
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     * @param targetKey 目标标签 key
     */
    public NavTabsContextMenuRefreshEvent(NavTabs source, boolean fromClient,
        @EventData(value = "event.detail.targetKey") String targetKey) {
        super(source, fromClient);
        this.targetKey = targetKey;
    }

}
