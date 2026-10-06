
package com.muyun.vaadin.antd.procomponents.layout.navtabs.event;

import com.muyun.vaadin.antd.procomponents.layout.navtabs.NavTabs;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import lombok.Getter;
import lombok.ToString;

/**
 * 标签移除事件，当用户移除标签时触发。
 *
 * @see NavTabs
 */
@DomEvent(value = "tabsRemove")
@Getter
@ToString
public class NavTabsRemoveEvent extends ComponentEvent<NavTabs> {
    /** 被移除标签 key */
    private String targetKey;

    /**
     * 构造标签移除事件
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     * @param targetKey 被移除标签 key
     */
    public NavTabsRemoveEvent(NavTabs source, boolean fromClient,
        @EventData(value = "event.detail.targetKey") String targetKey) {
        super(source, fromClient);
        this.targetKey = targetKey;
    }

}
