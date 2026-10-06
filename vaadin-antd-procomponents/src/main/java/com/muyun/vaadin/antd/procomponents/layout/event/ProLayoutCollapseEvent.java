
package com.muyun.vaadin.antd.procomponents.layout.event;

import com.muyun.vaadin.antd.procomponents.layout.ProLayout;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProLayout 侧边栏折叠事件。当侧边栏折叠/展开状态切换时触发。
 *
 * @see ProLayout
 */
@DomEvent(value = "proLayoutCollapse")
@Getter
@ToString
public class ProLayoutCollapseEvent extends ComponentEvent<ProLayout> {

    public ProLayoutCollapseEvent(ProLayout source, boolean fromClient) {
        super(source, fromClient);
    }

}
