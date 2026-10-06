
package com.muyun.vaadin.antd.procomponents.table.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 表单配置类。
 *
 * <p>
 * 用于配置 ProTable 内置表单的属性，包括 URL 同步等功能。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ProFormProps {
    /** 是否将表单值同步到 URL */
    String syncToUrl;
    /** 是否将表单值作为重要参数同步到 URL */
    Boolean syncToUrlAsImportant;

}
