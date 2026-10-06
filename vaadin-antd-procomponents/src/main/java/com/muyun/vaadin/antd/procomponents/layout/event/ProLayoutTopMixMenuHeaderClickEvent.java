
package com.muyun.vaadin.antd.procomponents.layout.event;

import com.muyun.vaadin.antd.procomponents.layout.ProLayout;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProLayout Top/Mix 模式下菜单头部点击事件。在 top 或 mix 布局模式下，点击顶部菜单头部时触发。
 *
 * @see ProLayout
 */
@DomEvent(value = "proLayoutTopMixMenuHeaderClick")
@Getter
@ToString
public class ProLayoutTopMixMenuHeaderClickEvent
    extends ComponentEvent<ProLayout> {
    public ProLayoutTopMixMenuHeaderClickEvent(ProLayout source, boolean fromClient) {
        super(source, fromClient);
    }

}
