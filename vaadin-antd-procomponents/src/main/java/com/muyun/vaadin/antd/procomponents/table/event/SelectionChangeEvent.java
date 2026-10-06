
package com.muyun.vaadin.antd.procomponents.table.event;

import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;
import com.vaadin.flow.internal.JsonUtils;

import elemental.json.JsonValue;
import elemental.json.impl.JreJsonArray;
import lombok.Getter;
import lombok.ToString;

/**
 * ProTable 行选择变更事件。
 * <p>
 * 当用户在 ProTable 中选中或取消选中行时触发。事件携带当前选中的行键列表、行数据列表以及选择方式。
 * </p>
 *
 * @see com.muyun.vaadin.antd.procomponents.table.ProTable
 * @see com.muyun.vaadin.antd.procomponents.table.prolist.ProList
 */
@DomEvent(value = "selectionChange")
@Getter
@ToString
public class SelectionChangeEvent extends ComponentEvent<Component> {
    /** 当前选中的行键列表 */
    private transient List<Object> selectedRowKeys;
    /** 当前选中的行数据列表 */
    private transient List<Object> selectedRows;
    /** 行选择方式（如 click、checkbox 等） */
    private String rowSelectMethod;

    /**
     * 构造行选择变更事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     * @param selectedRowKeysJsonArray 选中行键的 JSON 数组
     * @param selectedRowsJsonArray 选中行数据的 JSON 数组
     * @param rowSelectMethod 行选择方式
     */
    public SelectionChangeEvent(Component source, boolean fromClient,
        @EventData(value = "event.detail.selectedRowKeys") JreJsonArray selectedRowKeysJsonArray,
        @EventData(value = "event.detail.selectedRows") JreJsonArray selectedRowsJsonArray,
        @EventData(value = "event.detail.rowSelectMethod") String rowSelectMethod) {
        super(source, fromClient);
        if (selectedRowKeysJsonArray != null) {
            this.selectedRowKeys = (List)JsonUtils.readValue((JsonValue)selectedRowKeysJsonArray,
                (TypeReference)new TypeReference<List<Object>>() {});
        }
        if (selectedRowsJsonArray != null) {
            this.selectedRows = (List)JsonUtils.readValue((JsonValue)selectedRowsJsonArray,
                (TypeReference)new TypeReference<List<Object>>() {});
        }
        this.rowSelectMethod = rowSelectMethod;
    }

}
