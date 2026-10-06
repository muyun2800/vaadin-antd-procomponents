
package com.muyun.vaadin.antd.procomponents.table.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProTable 表格尺寸变更事件。
 * <p>
 * 当 ProTable 的表格尺寸（如 default、middle、small）发生变化时触发。
 * </p>
 *
 * @see com.muyun.vaadin.antd.procomponents.table.ProTable
 * @see com.muyun.vaadin.antd.procomponents.table.prolist.ProList
 */
@DomEvent(value = "proTableSizeChange")
@Getter
@ToString
public class ProTableSizeChangeEvent extends ComponentEvent<Component> {

    /**
     * 构造表格尺寸变更事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     */
    public ProTableSizeChangeEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }

}
