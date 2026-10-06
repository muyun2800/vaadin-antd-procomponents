
package com.muyun.vaadin.antd.procomponents.layout.props;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProLayout 主题设置 POJO，用于配置布局的整体主题风格。
 *
 * @see ProLayout
 * @see SettingDrawer
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ProSettings implements Serializable {

    private static final long serialVersionUID = 3999011122836666L;

    /** 布局模式 */
    String layout;

    /** 主题色 */
    String colorPrimary;

    /** 固定侧边栏 */
    Boolean fixSiderbar;

    /** 内容宽度 */
    String contentWidth;

    /** 固定头部 */
    Boolean fixedHeader;

    /** 拆分菜单 */
    Boolean splitMenus;

    /** 导航主题 */
    String navTheme;

    /** 显示头部 */
    Boolean headerRender;

    /** 显示页脚 */
    Boolean footerRender;

    /** 显示菜单 */
    Boolean menuRender;

    /** 显示菜单头部 */
    Boolean menuHeaderRender;

    /** 色弱模式 */
    Boolean colorWeak;

}
