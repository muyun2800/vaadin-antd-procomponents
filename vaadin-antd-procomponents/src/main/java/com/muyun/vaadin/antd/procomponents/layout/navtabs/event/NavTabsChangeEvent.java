
package com.muyun.vaadin.antd.procomponents.layout.navtabs.event;

import com.muyun.vaadin.antd.procomponents.layout.navtabs.NavTabs;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import lombok.Getter;
import lombok.ToString;

/**
 * 标签切换事件，当用户切换标签时触发。
 *
 * @see NavTabs
 */
@DomEvent(value = "tabsChange")
@Getter
@ToString
public class NavTabsChangeEvent extends ComponentEvent<NavTabs> {
    /** 当前激活标签 key */
    private String activeKey;

    /**
     * 构造标签切换事件
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     * @param activeKey 当前激活标签 key
     */
    public NavTabsChangeEvent(NavTabs source, boolean fromClient, @EventData(value = "event.detail") String activeKey) {
        super(source, fromClient);
        this.activeKey = activeKey;
    }

}
