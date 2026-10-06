
package com.muyun.vaadin.antd.procomponents.pagecontainer.props;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * BreadcrumbProps - 面包屑配置属性 POJO。
 * <p>
 * 用于配置 PageContainer 中的面包屑导航，包含面包屑项列表和自定义渲染函数。
 * </p>
 *
 * @see PageContainer
 * @see PageHeader
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class BreadcrumbProps {

    /**
     * 默认的面包屑项渲染函数（仅显示标题）。
     */
    public static final String DEFAULT_ITEM_RENDER1 = """
        (currentRoute, params, routes, paths) => {
          return <span>{currentRoute.title}</span>;
        }
        """;

    /**
     * 默认的面包屑项渲染函数（最后一项显示标题，其他项显示链接）。
     */
    public static final String DEFAULT_ITEM_RENDER2 = """
        (currentRoute, params, routes, paths) => {
          const isLast = routes.indexOf(currentRoute) === routes.length - 1;
          if (isLast) {
            return <span>{currentRoute.title}</span>;
          }
          return <a href={`${paths.join('/')}`}>{currentRoute.title}</a>
        }
        """;

    /** 面包屑项列表 */
    List<BreadcrumbItem> items;

    /** 自定义面包屑项渲染函数 */
    String itemRender = DEFAULT_ITEM_RENDER1;

    /**
     * 添加面包屑项（集合形式）。
     *
     * @param breadcrumbItems 面包屑项集合
     * @return 当前实例
     */
    public BreadcrumbProps add(Collection<BreadcrumbItem> breadcrumbItems) {
        if (this.items == null) {
            this.items = new ArrayList<>();
        }
        this.items.addAll(breadcrumbItems);
        return this;
    }

    /**
     * 添加面包屑项（可变参数形式）。
     *
     * @param breadcrumbItems 面包屑项
     * @return 当前实例
     */
    public BreadcrumbProps add(BreadcrumbItem... breadcrumbItems) {
        return this.add(List.of(breadcrumbItems));
    }

    /**
     * BreadcrumbItem - 面包屑项 POJO。
     * <p>
     * 表示面包屑导航中的单个项，包含路径、链接、标题等信息。
     * </p>
     */
    @Data
    @Accessors(chain = true)
    @JsonInclude(value = JsonInclude.Include.NON_NULL)
    public static class BreadcrumbItem {
        /** 路由路径 */
        String path;
        /** 链接地址 */
        String href;
        /** 标题文本 */
        String title;
        /** 唯一标识 */
        String key;

    }
}
