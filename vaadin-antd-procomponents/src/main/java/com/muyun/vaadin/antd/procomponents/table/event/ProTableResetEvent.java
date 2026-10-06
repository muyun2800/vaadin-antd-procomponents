
package com.muyun.vaadin.antd.procomponents.table.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProTable 重置事件。
 * <p>
 * 当用户点击 ProTable 搜索表单的重置按钮时触发。
 * </p>
 *
 * @see com.muyun.vaadin.antd.procomponents.table.ProTable
 * @see com.muyun.vaadin.antd.procomponents.table.prolist.ProList
 */
@DomEvent(value = "proTableReset")
@Getter
@ToString
public class ProTableResetEvent extends ComponentEvent<Component> {

    /**
     * 构造重置事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     */
    public ProTableResetEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }

}
