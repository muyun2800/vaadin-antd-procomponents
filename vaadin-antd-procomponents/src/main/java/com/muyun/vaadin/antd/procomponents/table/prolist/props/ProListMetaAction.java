
package com.muyun.vaadin.antd.procomponents.table.prolist.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProList 操作区域元数据配置。
 * <p>
 * 继承自 {@link ProListMeta}，额外提供操作区域特有的配置属性， 如操作按钮的卡片属性等。
 * </p>
 *
 * @see ProListMeta
 * @see ProListMetas
 * @see <a href="https://procomponents.ant.design/components/list">ProList 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ProListMetaAction {
    /** 唯一标识字段名 */
    String key;
    /** 数据索引字段名 */
    String dataIndex;
    /** 值类型 */
    String valueType;
    /** 自定义渲染脚本（React 渲染函数 JSON） */
    String renderScript;
    /** 搜索配置 */
    String search;
    /** 标题 */
    String title;
    /** 值枚举映射 */
    String valueEnum;
    /** 是否可编辑 */
    Boolean editable;
    /** 字段属性配置 */
    String fieldProps;
    /** 表单项属性配置 */
    String formItemProps;
    /** 表单项渲染脚本 */
    String renderFormItem;
    /** 卡片操作属性（如 actions 的显示方式） */
    String cardActionProps;

}
