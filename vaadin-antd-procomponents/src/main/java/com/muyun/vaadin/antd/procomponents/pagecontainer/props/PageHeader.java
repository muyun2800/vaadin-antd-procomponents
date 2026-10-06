
package com.muyun.vaadin.antd.procomponents.pagecontainer.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * PageHeader - 页头配置属性 POJO。
 * <p>
 * 用于配置 PageContainer 中的页头区域，包含标题、副标题、面包屑、头像、操作区等。 对应 Ant Design Pro 的 PageHeader 组件的所有属性。
 * </p>
 *
 * @see PageContainer
 * @see BreadcrumbProps
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class PageHeader {
    /** 返回图标（React 渲染函数 JSON） */
    String backIcon;
    /** 样式前缀 */
    String prefixCls;
    /** 标题 */
    String title;
    /** 副标题 */
    String subTitle;
    /** 内联样式 */
    String style;
    /** 子内容区样式 */
    String childrenContentStyle;
    /** 面包屑配置 */
    BreadcrumbProps breadcrumb;
    /** 自定义面包屑渲染（React 渲染函数 JSON） */
    String breadcrumbRender;
    /** 标签配置（React 渲染函数 JSON） */
    String tags;
    /** 页脚内容（React 渲染函数 JSON） */
    String footer;
    /** 操作区内容（React 渲染函数 JSON） */
    String extra;
    /** 头像配置（React 渲染函数 JSON） */
    String avatar;
    /** 返回按钮点击回调（React 渲染函数 JSON） */
    String onBack;
    /** 样式类名 */
    String className;
    /** 布局模式 */
    String layout;
    /** 子内容（React 渲染函数 JSON） */
    String children;
    /** 是否透明背景 */
    Boolean ghost;
    /** 内容宽度模式 */
    String contentWidth;

}
