
package com.muyun.vaadin.antd.procomponents.layout.event;

import com.muyun.vaadin.antd.procomponents.layout.ProLayout;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import lombok.Getter;
import lombok.ToString;

/**
 * ProLayout 标题渲染回调事件。前端请求后端渲染头部标题时触发，携带 logo、标题文本和折叠状态。
 *
 * @see ProLayout
 */
@DomEvent(value = "proLayoutTitleRenderCallback")
@Getter
@ToString
public class ProLayoutTitleRenderCallback extends ComponentEvent<ProLayout> {
    /** 标题文本 */
    private String title;
    /** logo URL */
    private String logo;
    /** 是否折叠 */
    private boolean collapsed;

    public ProLayoutTitleRenderCallback(ProLayout source, boolean fromClient,
        @EventData(value = "event.detail.title") String title, @EventData(value = "event.detail.logo") String logo,
        @EventData(value = "event.detail.collapsed") boolean collapsed) {
        super(source, fromClient);
        this.title = title;
        this.logo = logo;
        this.collapsed = collapsed;
    }

}
