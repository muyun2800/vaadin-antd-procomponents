
package com.muyun.vaadin.antd.procomponents.layout.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 主题令牌配置 POJO，用于自定义 ProLayout 的主题色彩。包含 {@link HeaderToken} 和 {@link SiderToken} 两个内部类。
 *
 * @see ProLayout
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class Token {

    /** CSS hash ID */
    String hashId;

    /** 主题色 */
    String colorPrimary;

    /** 布局背景色 */
    String bgLayout;

    /** 应用列表图标文字色 */
    String colorTextAppListIcon;

    /** 应用列表图标悬浮文字色 */
    String colorTextAppListIconHover;

    /** 应用列表图标悬浮背景色 */
    String colorBgAppListIconHover;

    /** 头部令牌配置 */
    HeaderToken header;

    /** 侧边栏令牌配置 */
    SiderToken sider;

    /**
     * 头部主题令牌，用于自定义 ProLayout 头部区域的主题色彩。
     */
    @Data
    @Accessors(chain = true)
    @JsonInclude(value = JsonInclude.Include.NON_NULL)
    public static class HeaderToken {

        /** 头部背景色 */
        String colorBgHeader;

        /** 头部标题色 */
        String colorHeaderTitle;

        /** 菜单文字色 */
        String colorTextMenu;

        /** 菜单次要文字色 */
        String colorTextMenuSecondary;

        /** 菜单选中文字色 */
        String colorTextMenuSelected;

        /** 菜单激活文字色 */
        String colorTextMenuActive;

        /** 菜单项悬浮背景色 */
        String colorBgMenuItemHover;

        /** 菜单项选中背景色 */
        String colorBgMenuItemSelected;

        /** 右侧操作项文字色 */
        String colorTextRightActionsItem;

        /** 右侧操作项悬浮背景色 */
        String colorBgRightActionsItemHover;

        /** 头部高度 */
        String heightLayoutHeader;

    }

    /**
     * 侧边栏主题令牌，用于自定义 ProLayout 侧边栏区域的主题色彩。
     */
    @Data
    @Accessors(chain = true)
    @JsonInclude(value = JsonInclude.Include.NON_NULL)
    public static class SiderToken {

        /** 菜单背景色 */
        String colorMenuBackground;

        /** 菜单标题文字色 */
        String colorTextMenuTitle;

        /** 菜单分割线色 */
        String colorMenuItemDivider;

        /** 菜单文字色 */
        String colorTextMenu;

        /** 菜单次要文字色 */
        String colorTextMenuSecondary;

        /** 菜单选中文字色 */
        String colorTextMenuSelected;

        /** 菜单激活文字色 */
        String colorTextMenuActive;

        /** 菜单项悬浮文字色 */
        String colorTextMenuItemHover;

        /** 菜单项激活背景色 */
        String colorBgMenuItemActive;

        /** 菜单项悬浮背景色 */
        String colorBgMenuItemHover;

        /** 菜单项选中背景色 */
        String colorBgMenuItemSelected;

        /** 折叠菜单项浮起背景色 */
        String colorBgMenuItemCollapsedElevated;

        /** 折叠按钮背景色 */
        String colorBgCollapsedButton;

        /** 折叠按钮文字色 */
        String colorTextCollapsedButton;

        /** 折叠按钮悬浮文字色 */
        String colorTextCollapsedButtonHover;

    }
}
