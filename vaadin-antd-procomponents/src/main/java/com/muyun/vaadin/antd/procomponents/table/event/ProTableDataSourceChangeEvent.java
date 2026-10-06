
package com.muyun.vaadin.antd.procomponents.table.event;

import java.util.List;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import cn.hutool.json.JSONUtil;
import elemental.json.impl.JreJsonArray;
import elemental.json.impl.JsonUtil;
import lombok.Getter;
import lombok.ToString;

/**
 * ProTable 数据源变更事件。
 * <p>
 * 当 ProTable 的数据源发生变化时触发。事件携带最新的数据源数据， 可通过 {@link #getNewDataSource(Class)} 方法将其转换为指定类型的列表。
 * </p>
 *
 * @see com.muyun.vaadin.antd.procomponents.table.ProTable
 * @see com.muyun.vaadin.antd.procomponents.table.prolist.ProList
 */
@DomEvent(value = "proTableDataSourceChange")
@Getter
@ToString
public class ProTableDataSourceChangeEvent
    extends ComponentEvent<Component> {
    /** 最新数据源的 JSON 数组 */
    private final JreJsonArray dataSourceJsonArray;

    /**
     * 构造数据源变更事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     * @param dataSourceJsonArray 最新数据源的 JSON 数组
     */
    public ProTableDataSourceChangeEvent(Component source, boolean fromClient,
        @EventData(value = "event.detail.dataSource") JreJsonArray dataSourceJsonArray) {
        super(source, fromClient);
        this.dataSourceJsonArray = dataSourceJsonArray;
    }

    /**
     * 获取变更后的新数据源列表。
     *
     * @param <T> 目标数据类型
     * @param clazz 目标类型的 Class 对象
     * @return 转换后的数据列表
     */
    public <T> List<T> getNewDataSource(Class<T> clazz) {
        String json = JsonUtil.stringify(this.dataSourceJsonArray);
        return JSONUtil.toList(json, clazz);
    }

}
