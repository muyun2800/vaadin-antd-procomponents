
package com.muyun.vaadin.antd.procomponents.table.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProTable 提交事件。
 * <p>
 * 当用户提交 ProTable 搜索表单时触发。
 * </p>
 *
 * @see com.muyun.vaadin.antd.procomponents.table.ProTable
 * @see com.muyun.vaadin.antd.procomponents.table.prolist.ProList
 */
@DomEvent(value = "proTableSubmit")
@Getter
@ToString
public class ProTableSubmitEvent extends ComponentEvent<Component> {
    /**
     * 构造提交事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     */
    public ProTableSubmitEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }

}
