
package com.muyun.vaadin.antd.procomponents.layout.props;

import static com.muyun.vaadin.antd.procomponents.common.Constants.PATH_DELIMITER;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.router.RouteConfiguration;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 路由菜单项配置，用于构建 ProLayout 的菜单路由树。支持嵌套子菜单。
 *
 * @see ProLayout
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class RouteItem {

    /** 菜单名称 */
    String name;

    /** 路由路径 */
    String path;

    /** 菜单图标 */
    String icon;

    /** 是否在菜单中隐藏子项 */
    Boolean hideChildrenInMenu;

    /** 是否在菜单中隐藏 */
    Boolean hideInMenu;

    /** 是否禁用 */
    Boolean disabled;

    /** 禁用时的提示文本 */
    Boolean disabledTooltip;

    /** 提示文本 */
    String tooltip;

    /** 子路由项列表 */
    List<RouteItem> children;

    public RouteItem setPath(String path) {
        this.path = path;
        return this;
    }

    /**
     * 通过 Vaadin 视图类自动解析路由路径。
     *
     * @param viewComponent Vaadin 视图类
     * @return 当前实例
     */
    public RouteItem setPath(Class<? extends Component> viewComponent) {
        String route = RouteConfiguration.forSessionScope().getUrl(viewComponent);
        this.path = PATH_DELIMITER + route;
        return this;
    }

    /**
     * 通过图标枚举设置图标。
     *
     * @param icon 图标枚举
     * @return 当前实例
     */
    public RouteItem setIcon(IconName icon) {
        this.icon = icon.getValue();
        return this;
    }

    public RouteItem setIcon(String icon) {
        this.icon = icon;
        return this;
    }

    /**
     * 添加子路由项。
     *
     * @param routeItems 子路由项集合
     * @return 当前实例
     */
    public RouteItem add(Collection<RouteItem> routeItems) {
        if (this.children == null) {
            this.children = new ArrayList<>();
        }
        this.children.addAll(routeItems);
        return this;
    }

    /**
     * 添加子路由项。
     *
     * @param routeItem 子路由项
     * @return 当前实例
     */
    public RouteItem add(RouteItem... routeItem) {
        return this.add(List.of(routeItem));
    }

}
