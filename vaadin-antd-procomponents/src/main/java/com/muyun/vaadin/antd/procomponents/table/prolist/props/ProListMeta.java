
package com.muyun.vaadin.antd.procomponents.table.prolist.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProList 列表项元数据配置。
 * <p>
 * 定义 ProList 中单个区域（如标题、描述、头像等）的字段映射和渲染配置。
 * </p>
 *
 * @see ProListMetas
 * @see <a href="https://procomponents.ant.design/components/list">ProList 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ProListMeta {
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

}
