
package com.muyun.vaadin.antd.procomponents.layout.event;

import com.muyun.vaadin.antd.procomponents.layout.ProLayout;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import lombok.Getter;
import lombok.ToString;

/**
 * ProLayout 菜单项点击事件。当用户点击菜单项时触发，携带被点击菜单项的路径、名称等信息。
 *
 * @see ProLayout
 */
@DomEvent(value = "proLayoutMenuItemClick")
@Getter
@ToString
public class ProLayoutMenuItemClickEvent extends ComponentEvent<ProLayout> {
    /** 菜单路径 */
    String path;
    /** 菜单名称 */
    String name;
    /** 是否为外部链接 */
    Boolean isUrl;

    public ProLayoutMenuItemClickEvent(ProLayout source, boolean fromClient,
        @EventData(value = "event.detail.path") String path,
        @EventData(value = "event.detail.name") String name,
        @EventData(value = "event.detail.isUrl") Boolean isUrl) {
        super(source, fromClient);
        this.path = path;
        this.name = name;
        this.isUrl = isUrl;
    }

}
