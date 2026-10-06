
package com.muyun.vaadin.antd.procomponents.table.event;

import java.util.List;

import com.muyun.vaadin.antd.procomponents.table.DragSortTable;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import cn.hutool.json.JSONUtil;
import elemental.json.impl.JreJsonArray;
import elemental.json.impl.JsonUtil;
import lombok.Getter;
import lombok.ToString;

/**
 * DragSortTable 拖拽排序结束事件。
 * <p>
 * 当用户在 DragSortTable 中完成一次拖拽排序操作后触发。 事件携带拖拽前后的索引位置以及排序后的新数据源。
 * </p>
 *
 * @see com.muyun.vaadin.antd.procomponents.table.DragSortTable
 */
@DomEvent(value = "dragSortTableDragSortEndEvent")
@Getter
@ToString
public class DragSortTableDragSortEndEvent extends ComponentEvent<DragSortTable> {
    /** 拖拽前的行索引 */
    private Integer beforeIndex;
    /** 拖拽后的行索引 */
    private Integer afterIndex;
    /** 排序后新数据源的 JSON 数组 */
    private JreJsonArray newDataSourceJsonArray;

    /**
     * 构造拖拽排序结束事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     * @param beforeIndex 拖拽前的行索引
     * @param afterIndex 拖拽后的行索引
     * @param newDataSourceJsonArray 排序后新数据源的 JSON 数组
     */
    public DragSortTableDragSortEndEvent(DragSortTable source, boolean fromClient,
        @EventData(value = "event.detail.beforeIndex") Integer beforeIndex,
        @EventData(value = "event.detail.afterIndex") Integer afterIndex,
        @EventData(value = "event.detail.newDataSource") JreJsonArray newDataSourceJsonArray) {
        super(source, fromClient);
        this.beforeIndex = beforeIndex;
        this.afterIndex = afterIndex;
        this.newDataSourceJsonArray = newDataSourceJsonArray;
    }

    /**
     * 获取排序后的新数据源列表。
     *
     * @param <T> 目标数据类型
     * @param clazz 目标类型的 Class 对象
     * @return 转换后的数据列表
     */
    public <T> List<T> getNewDataSource(Class<T> clazz) {
        String json = JsonUtil.stringify(this.newDataSourceJsonArray);
        return JSONUtil.toList(json, clazz);
    }

}
