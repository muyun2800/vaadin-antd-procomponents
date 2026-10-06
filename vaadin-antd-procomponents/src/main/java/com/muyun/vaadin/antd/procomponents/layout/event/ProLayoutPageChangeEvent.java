
package com.muyun.vaadin.antd.procomponents.layout.event;

import com.muyun.vaadin.antd.procomponents.layout.ProLayout;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProLayout 页面切换事件。当路由页面切换时触发。
 *
 * @see ProLayout
 */
@DomEvent(value = "proLayoutPageChange")
@Getter
@ToString
public class ProLayoutPageChangeEvent extends ComponentEvent<ProLayout> {
    public ProLayoutPageChangeEvent(ProLayout source, boolean fromClient) {
        super(source, fromClient);
    }

}
