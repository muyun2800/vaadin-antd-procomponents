
package com.muyun.vaadin.antd.procomponents.layout.event;

import com.muyun.vaadin.antd.procomponents.layout.ProLayout;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProLayout 菜单头部点击事件。当用户点击菜单头部（logo 区域）时触发。
 *
 * @see ProLayout
 */
@DomEvent(value = "proLayoutMenuHeaderClick")
@Getter
@ToString
public class ProLayoutMenuHeaderClickEvent extends ComponentEvent<ProLayout> {

    public ProLayoutMenuHeaderClickEvent(ProLayout source, boolean fromClient) {
        super(source, fromClient);
    }

}
