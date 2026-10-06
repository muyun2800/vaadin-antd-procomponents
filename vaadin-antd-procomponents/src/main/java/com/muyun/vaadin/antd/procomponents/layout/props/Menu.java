
package com.muyun.vaadin.antd.procomponents.layout.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 菜单配置属性 POJO，用于配置 ProLayout 的菜单行为。
 *
 * @see ProLayout
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class Menu {

    /** 是否启用国际化 */
    Boolean locale;

    /** 折叠时是否显示分组标题 */
    Boolean collapsedShowGroupTitle;

    /** 折叠时是否隐藏菜单 */
    Boolean hideMenuWhenCollapsed;

    /** 折叠时是否显示标题 */
    Boolean collapsedShowTitle;

    /** 是否默认展开所有菜单 */
    Boolean defaultOpenAll;

    /** 是否忽略扁平菜单 */
    Boolean ignoreFlatMenu;

    /** 菜单类型 */
    Boolean type;

    /** 是否自动关闭 */
    Boolean autoClose;

    /** 加载状态 */
    Boolean loading;

    /** 加载状态变更回调 */
    String onLoadingChange;

    /** 菜单数据请求函数 */
    String request;

}
