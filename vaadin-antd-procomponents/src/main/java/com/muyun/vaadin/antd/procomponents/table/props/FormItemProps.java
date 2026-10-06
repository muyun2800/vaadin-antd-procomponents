
package com.muyun.vaadin.antd.procomponents.table.props;

import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.procomponents.schemaform.props.FormSchema;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 表单项配置类。
 *
 * <p>
 * 用于配置 ProTable 表格中编辑表单项的属性，包括行标识、编辑状态和验证规则等。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class FormItemProps {
    /** 行的唯一标识 */
    String rowKey;
    /** 行的索引 */
    Double rowIndex;
    /** 是否处于编辑状态 */
    Boolean isEditable;
    /** 表单验证规则列表 */
    private List<FormSchema.Rule> rules;

    /**
     * 使用可变参数设置表单验证规则。
     *
     * @param rules 表单验证规则可变参数
     * @return 当前表单项配置实例
     */
    public FormItemProps setRules(FormSchema.Rule... rules) {
        return this.setRules(Arrays.stream(rules).toList());
    }

    /**
     * 使用列表设置表单验证规则。
     *
     * @param rules 表单验证规则列表
     * @return 当前表单项配置实例
     */
    public FormItemProps setRules(List<FormSchema.Rule> rules) {
        this.rules = rules;
        return this;
    }

}
