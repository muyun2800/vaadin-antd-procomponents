
package com.muyun.vaadin.antd.procomponents.layout;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.procomponents.layout.event.SettingDrawerCollapseChangeEvent;
import com.muyun.vaadin.antd.procomponents.layout.event.SettingDrawerSettingChangeEvent;
import com.muyun.vaadin.antd.procomponents.layout.props.ProSettings;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * 主题配置抽屉组件，用于可视化配置 ProLayout 的主题样式（布局模式、主题色、导航风格等）。
 *
 * @see ProLayout
 * @see ProSettings
 */
@JsModule(value = "./antd/procomponents/layout/setting-drawer.tsx")
@Tag(value = "antd-setting-drawer")
public class SettingDrawer extends BaseAntdComponent<SettingDrawer> {

    /**
     * 获取抽屉展开状态。
     *
     * @return 抽屉是否展开，{@code true} 表示展开，{@code false} 表示收起
     */
    public Boolean getCollapse() {
        return this.getState("collapse", Boolean.class);
    }

    /**
     * 设置抽屉展开状态。
     *
     * @param collapse 是否展开抽屉，{@code true} 表示展开，{@code false} 表示收起
     * @return 当前组件实例，支持链式调用
     */
    public SettingDrawer setCollapse(Boolean collapse) {
        this.setState("collapse", collapse);
        return this;
    }

    /**
     * 获取 ProSettings 主题配置的 JSON 字符串表示。
     *
     * @return 主题配置的 JSON 字符串
     */
    public String getSettings() {
        return this.getState("settings", String.class);
    }

    /**
     * 设置 ProSettings 主题配置。
     *
     * @param settings 主题配置对象，包含布局模式、主题色、导航风格等配置项
     * @return 当前组件实例，支持链式调用
     */
    public SettingDrawer setSettings(ProSettings settings) {
        this.setState("settings", settings);
        return this;
    }

    /**
     * 获取是否隐藏提示警告。
     *
     * @return 是否隐藏提示警告，{@code true} 表示隐藏
     */
    public Boolean getHideHintAlert() {
        return this.getState("hideHintAlert", Boolean.class);
    }

    /**
     * 设置是否隐藏提示警告。
     *
     * @param hideHintAlert 是否隐藏提示警告，{@code true} 表示隐藏
     * @return 当前组件实例，支持链式调用
     */
    public SettingDrawer setHideHintAlert(Boolean hideHintAlert) {
        this.setState("hideHintAlert", hideHintAlert);
        return this;
    }

    /**
     * 获取是否隐藏复制按钮。
     *
     * @return 是否隐藏复制按钮，{@code true} 表示隐藏
     */
    public Boolean getHideCopyButton() {
        return this.getState("hideCopyButton", Boolean.class);
    }

    /**
     * 设置是否隐藏复制按钮。
     *
     * @param hideCopyButton 是否隐藏复制按钮，{@code true} 表示隐藏
     * @return 当前组件实例，支持链式调用
     */
    public SettingDrawer setHideCopyButton(Boolean hideCopyButton) {
        this.setState("hideCopyButton", hideCopyButton);
        return this;
    }

    /**
     * 获取是否禁用 URL 参数同步。
     *
     * @return 是否禁用 URL 参数同步，{@code true} 表示禁用
     */
    public Boolean getDisableUrlParams() {
        return this.getState("disableUrlParams", Boolean.class);
    }

    /**
     * 设置是否禁用 URL 参数同步。
     *
     * @param disableUrlParams 是否禁用 URL 参数同步，{@code true} 表示禁用
     * @return 当前组件实例，支持链式调用
     */
    public SettingDrawer setDisableUrlParams(Boolean disableUrlParams) {
        this.setState("disableUrlParams", disableUrlParams);
        return this;
    }

    /**
     * 获取是否启用暗色主题。
     *
     * @return 是否启用暗色主题，{@code true} 表示启用
     */
    public Boolean getEnableDarkTheme() {
        return this.getState("enableDarkTheme", Boolean.class);
    }

    /**
     * 设置是否启用暗色主题。
     *
     * @param enableDarkTheme 是否启用暗色主题，{@code true} 表示启用
     * @return 当前组件实例，支持链式调用
     */
    public SettingDrawer setEnableDarkTheme(Boolean enableDarkTheme) {
        this.setState("enableDarkTheme", enableDarkTheme);
        return this;
    }

    /**
     * 获取可选颜色列表的 JSON 字符串表示。
     *
     * @return 可选颜色列表的 JSON 字符串
     */
    public String getColorList() {
        return this.getState("colorList", String.class);
    }

    /**
     * 设置可选颜色列表。
     *
     * @param colorList 可选颜色列表的 JSON 字符串
     * @return 当前组件实例，支持链式调用
     */
    public SettingDrawer setColorList(String colorList) {
        this.setState("colorList", colorList);
        return this;
    }

    /**
     * 添加抽屉展开/收起事件监听器。
     *
     * @param listener 抽屉展开/收起事件监听器
     * @return 当前组件实例，支持链式调用
     */
    public SettingDrawer addCollapseChangeListener(ComponentEventListener<SettingDrawerCollapseChangeEvent> listener) {
        super.addListener(SettingDrawerCollapseChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加主题配置变更事件监听器。
     *
     * @param listener 主题配置变更事件监听器
     * @return 当前组件实例，支持链式调用
     */
    public SettingDrawer addSettingChangeListener(ComponentEventListener<SettingDrawerSettingChangeEvent> listener) {
        super.addListener(SettingDrawerSettingChangeEvent.class, listener);
        return this;
    }
}
