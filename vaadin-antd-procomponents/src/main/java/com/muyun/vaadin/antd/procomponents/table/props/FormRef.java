
package com.muyun.vaadin.antd.procomponents.table.props;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.procomponents.table.ProTable;
import com.vaadin.flow.internal.JsonUtils;

import elemental.json.JsonObject;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 表单引用类。
 *
 * <p>
 * 提供对 ProTable 内置表单的操作方法，包括设置表单值和提交表单。
 * </p>
 *
 * @param <T> 表格行数据类型
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class FormRef<T> {
    /** 关联的 ProTable 实例 */
    ProTable<T> proTable;

    /**
     * 构造函数。
     *
     * @param proTable 关联的 ProTable 实例
     */
    public FormRef(ProTable<T> proTable) {
        this.proTable = proTable;
    }

    /**
     * 设置表单字段的值。
     *
     * @param values 字段名和值的映射
     */
    public void setFieldsValue(Map<String, Object> values) {
        JsonObject jsonObject = JsonUtils.mapToJson(values);
        this.proTable.getElement().executeJs("   this.formRef?.setFieldsValue($0);\n", jsonObject);
    }

    /**
     * 提交表单。
     */
    public void submit() {
        this.proTable.getElement().executeJs("   this.formRef?.submit();\n");
    }

}
