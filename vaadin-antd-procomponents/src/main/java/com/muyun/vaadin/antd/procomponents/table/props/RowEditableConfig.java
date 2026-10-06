
package com.muyun.vaadin.antd.procomponents.table.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 行编辑配置类。
 *
 * <p>
 * 用于配置 ProTable 表格的行编辑功能，包括编辑 key、编辑类型和保存回调等。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class RowEditableConfig {
    /** 编辑行的 key 标识脚本 */
    String key;
    /** 编辑类型，'single' 或 'multiple' */
    String type;
    /** 保存时的回调脚本 */
    String onSave;

}
