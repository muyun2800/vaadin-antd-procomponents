
package com.muyun.vaadin.antd.procomponents.table.prolist.props;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.common.ReactStyle;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProList 列表项卡片属性配置。
 * <p>
 * 用于配置 ProList 中每个列表项的卡片样式和行为， 基于 Ant Design 的 CheckCard 组件属性。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/list">ProList 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class CheckCardProps {
    /** CSS 样式前缀 */
    String prefixCls;
    /** 是否选中 */
    Boolean checked;
    /** 是否禁用 */
    Boolean disable;
    /** 内联样式 */
    ReactStyle style;
    /** CSS 类名 */
    String className;
    /** 头像内容 */
    String avatar;
    /** 标题 */
    String title;
    /** 副标题 */
    String subTitle;
    /** 描述内容 */
    String description;
    /** 值 */
    Object value;
    /** 是否加载中 */
    Boolean loading;
    /** 封面内容 */
    String cover;
    /** 尺寸 */
    String size;
    /** 是否显示边框 */
    Boolean bordered;
    /** 额外内容 */
    String extra;
    /** 子内容 */
    String children;
    /** 内容区域样式 */
    ReactStyle bodyStyle;
    /** 操作区内容 */
    String actions;
    /** 是否透明背景 */
    Boolean ghost;

}
