
package com.muyun.vaadin.antd.procomponents.table.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProTable 数据加载完成事件。
 * <p>
 * 当 ProTable 完成一次数据加载后触发。
 * </p>
 *
 * @see com.muyun.vaadin.antd.procomponents.table.ProTable
 * @see com.muyun.vaadin.antd.procomponents.table.prolist.ProList
 */
@DomEvent(value = "proTableLoad")
@Getter
@ToString
public class ProTableLoadEvent extends ComponentEvent<Component> {
    /**
     * 构造数据加载完成事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     */
    public ProTableLoadEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }

}
