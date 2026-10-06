package com.muyun.vaadin.antd.procomponents.table.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProTable 请求错误事件。
 * <p>
 * 当 ProTable 在请求数据过程中发生错误时触发。
 * </p>
 *
 * @see com.muyun.vaadin.antd.procomponents.table.ProTable
 * @see com.muyun.vaadin.antd.procomponents.table.prolist.ProList
 */
@DomEvent(value = "proTableRequestError")
@Getter
@ToString
public class ProTableRequestErrorEvent extends ComponentEvent<Component> {
    /**
     * 构造请求错误事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     */
    public ProTableRequestErrorEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }

}
