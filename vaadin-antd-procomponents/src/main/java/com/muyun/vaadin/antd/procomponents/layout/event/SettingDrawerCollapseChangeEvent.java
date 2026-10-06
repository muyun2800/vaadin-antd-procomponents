
package com.muyun.vaadin.antd.procomponents.layout.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import lombok.Getter;
import lombok.ToString;

/**
 * SettingDrawer 抽屉展开/收起状态变更事件。
 *
 * @see SettingDrawer
 */
@DomEvent(value = "settingDrawerCollapseChange")
@Getter
@ToString
public class SettingDrawerCollapseChangeEvent extends ComponentEvent<Component> {
    /** 当前折叠状态 */
    Boolean collapse;

    public SettingDrawerCollapseChangeEvent(Component source, boolean fromClient,
        @EventData(value = "event.detail") Boolean collapse) {
        super(source, fromClient);
        this.collapse = collapse;
    }

}
