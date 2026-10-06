
package com.muyun.vaadin.antd.procomponents.table.props;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.procomponents.table.ProTable;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 操作引用类。
 *
 * <p>
 * 提供对 ProTable 表格的各种操作方法，包括重新加载、重置、清空选择、编辑等功能。
 * </p>
 *
 * @param <T> 表格行数据类型
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ActionRef<T> {
    /** 关联的 ProTable 实例 */
    ProTable<T> proTable;

    /**
     * 构造函数。
     *
     * @param proTable 关联的 ProTable 实例
     */
    public ActionRef(ProTable<T> proTable) {
        this.proTable = proTable;
    }

    /**
     * 重新加载表格数据。
     */
    public void reload() {
        this.proTable.getElement().executeJs("        this.actionRef?.reload();\n");
    }

    /**
     * 重新加载表格数据并重置分页到第一页。
     */
    public void reloadAndRest() {
        this.proTable.getElement().executeJs("        this.actionRef?.reloadAndRest();\n");
    }

    /**
     * 重置表格到初始状态。
     */
    public void reset() {
        this.proTable.getElement().executeJs("        this.actionRef?.reset();\n");
    }

    /**
     * 清空选中的行。
     */
    public void clearSelected() {
        this.proTable.getElement().executeJs("        this.actionRef?.clearSelected();\n");
    }

    /**
     * 开始编辑指定行。
     *
     * @param rowKey 行的唯一标识
     */
    public void startEditable(Serializable rowKey) {
        this.proTable.getElement().executeJs("        this.actionRef?.startEditable($0);\n", rowKey);
    }

    /**
     * 取消编辑指定行。
     *
     * @param rowKey 行的唯一标识
     */
    public void cancelEditable(Serializable rowKey) {
        this.proTable.getElement().executeJs("        this.actionRef?.cancelEditable($0);\n", rowKey);
    }

}
