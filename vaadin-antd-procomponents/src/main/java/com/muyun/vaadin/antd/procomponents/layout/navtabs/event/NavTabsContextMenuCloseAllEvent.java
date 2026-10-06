
package com.muyun.vaadin.antd.procomponents.layout.navtabs.event;

import com.muyun.vaadin.antd.procomponents.layout.navtabs.NavTabs;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * 右键菜单关闭全部事件，当用户通过右键菜单选择关闭全部标签时触发。
 *
 * @see NavTabs
 */
@Getter
@ToString
@DomEvent(value = "tabsContextMenuCloseAll")
public class NavTabsContextMenuCloseAllEvent extends ComponentEvent<NavTabs> {
    /**
     * 构造右键菜单关闭全部事件
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     */
    public NavTabsContextMenuCloseAllEvent(NavTabs source, boolean fromClient) {
        super(source, fromClient);
    }

}
