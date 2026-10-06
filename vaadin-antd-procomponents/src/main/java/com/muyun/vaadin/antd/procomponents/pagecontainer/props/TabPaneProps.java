
package com.muyun.vaadin.antd.procomponents.pagecontainer.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * TabPaneProps - 标签页面板属性 POJO。
 * <p>
 * 用于配置 PageContainer 中的标签页项，包含标签页的 key、标题、内容、图标等属性。
 * </p>
 *
 * @see PageContainer
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class TabPaneProps {
    /** 标签页唯一标识 */
    String key;
    /** 标签页标题 */
    String tab;
    /** 标签页内容（React 渲染函数 JSON） */
    String children;
    /** 自定义关闭图标（React 渲染函数 JSON） */
    String closeIcon;
    /** 标签页图标 */
    String icon;
    /** 样式类名 */
    String className;
    /** 样式前缀 */
    String prefixCls;
    /** 标签页 key（用于标识） */
    String tabKey;
    /** 唯一标识 */
    String id;
    /** 是否禁用 */
    Boolean disabled;
    /** 是否强制渲染 */
    Boolean forceRender;
    /** 是否可关闭 */
    Boolean closable;
    /** 是否启用动画 */
    Boolean animated;
    /** 是否激活 */
    Boolean active;
    /** 隐藏时是否销毁标签页 */
    Boolean destroyInactiveTabPane;
    /** 内联样式 */
    String style;

}
