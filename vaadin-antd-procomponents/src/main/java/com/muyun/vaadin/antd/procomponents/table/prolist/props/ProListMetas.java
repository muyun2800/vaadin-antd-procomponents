
package com.muyun.vaadin.antd.procomponents.table.prolist.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProList 列表元数据配置。
 * <p>
 * 定义 ProList 中各区域（标题、副标题、描述、头像、内容、操作等）的字段映射和渲染配置。
 * </p>
 *
 * @see ProListMeta
 * @see ProListMetaAction
 * @see <a href="https://procomponents.ant.design/components/list">ProList 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ProListMetas {
    /** 唯一标识字段名 */
    String key;
    /** 类型区域配置 */
    ProListMeta type;
    /** 标题区域配置 */
    ProListMeta title;
    /** 副标题区域配置 */
    ProListMeta subTitle;
    /** 描述区域配置 */
    ProListMeta description;
    /** 头像区域配置 */
    ProListMeta avatar;
    /** 内容区域配置 */
    ProListMeta content;
    /** 操作区域配置 */
    ProListMetaAction actions;

}
