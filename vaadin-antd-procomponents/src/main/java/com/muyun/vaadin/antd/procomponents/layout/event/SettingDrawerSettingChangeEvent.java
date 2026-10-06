
package com.muyun.vaadin.antd.procomponents.layout.event;

import com.muyun.vaadin.antd.procomponents.layout.props.ProSettings;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import cn.hutool.json.JSONUtil;
import elemental.json.impl.JreJsonObject;
import elemental.json.impl.JsonUtil;
import lombok.Getter;
import lombok.ToString;

/**
 * SettingDrawer 主题配置变更事件。当用户通过 SettingDrawer 修改主题设置时触发，携带最新的 ProSettings 配置。
 *
 * @see SettingDrawer
 * @see ProSettings
 */
@DomEvent(value = "settingDrawerSettingChange")
@Getter
@ToString
public class SettingDrawerSettingChangeEvent extends ComponentEvent<Component> {
    /** 最新的主题配置 */
    transient ProSettings settings;

    public SettingDrawerSettingChangeEvent(Component source, boolean fromClient,
        @EventData(value = "event.detail") JreJsonObject valuesObject) {
        super(source, fromClient);
        String json = JsonUtil.stringify(valuesObject);
        this.settings = JSONUtil.toBean(json, ProSettings.class);
    }

}
