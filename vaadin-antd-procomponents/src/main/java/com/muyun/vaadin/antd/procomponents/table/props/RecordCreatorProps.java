
package com.muyun.vaadin.antd.procomponents.table.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 可编辑表格的新建行配置类。
 *
 * <p>
 * 用于配置 EditableProTable 中新建行的位置和数据。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/editable-table">EditableProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@SuppressWarnings("java:S6213")
public class RecordCreatorProps {

    /** 新建行插入的位置，'top' 或 'bottom' */
    String position;

    /** 新建行的默认数据脚本 */
    String record;

}
