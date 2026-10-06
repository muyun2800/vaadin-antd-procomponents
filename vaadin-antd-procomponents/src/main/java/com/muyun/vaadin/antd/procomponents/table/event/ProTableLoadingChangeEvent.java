
package com.muyun.vaadin.antd.procomponents.table.event;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProTable 加载状态变更事件。
 * <p>
 * 当 ProTable 的加载状态发生变化时触发（例如开始加载或加载完成）。
 * </p>
 *
 * @see com.muyun.vaadin.antd.procomponents.table.ProTable
 * @see com.muyun.vaadin.antd.procomponents.table.prolist.ProList
 */
@DomEvent(value = "proTableLoadingChange")
@Getter
@ToString
public class ProTableLoadingChangeEvent extends ComponentEvent<Component> {

    /**
     * 构造加载状态变更事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     */
    public ProTableLoadingChangeEvent(Component source, boolean fromClient) {
        super(source, fromClient);
    }

}
