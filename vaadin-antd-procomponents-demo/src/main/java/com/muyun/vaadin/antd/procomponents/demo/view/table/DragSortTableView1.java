package com.muyun.vaadin.antd.procomponents.demo.view.table;


import cn.hutool.core.lang.Console;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.procomponents.table.DragSortTable;
import com.muyun.vaadin.antd.procomponents.table.props.ProColumn;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/table/drag-sort-table1")
@SuppressWarnings("java:S1199")
public class DragSortTableView1 extends Div {

    public DragSortTableView1() {
        DragSortTable<DataSourceItem> table = new DragSortTable<>();
        table.setHeaderTitle("拖拽排序(默认把手)");
        table.setRowKey("key");
        table.setSearch(false);
        table.setPagination(false);

        List<ProColumn<DataSourceItem>> columns = createColumns();
        Console.log("columns = " + columns);
        table.setColumns(columns);
        //
        List<DataSourceItem> dataSource = getDataSource();
        table.setDataSource(dataSource);

        // 拖动相关
        table.setDragSortKey("sort");
        table.addDragSortEndListener(event -> {
            List<DataSourceItem> newDataSourceItems = event.getNewDataSource(DataSourceItem.class);
            Console.log("排序后的数据 = " + newDataSourceItems);
            table.setDataSource(newDataSourceItems);
        });

        //
        add(table);

    }


    /**
     * @return
     */
    List<ProColumn<DataSourceItem>> createColumns() {
        ProColumn<DataSourceItem> column1 = new ProColumn<DataSourceItem>()
                .setTitle("排序")
                .setDataIndex("sort")
                .setWidth("60")
                .setClassName("drag-visible");
        //
        ProColumn<DataSourceItem> column2 = new ProColumn<DataSourceItem>()
                .setTitle("姓名")
                .setDataIndex("name")
                .setClassName("drag-visible");
        //
        ProColumn <DataSourceItem>column3 = new ProColumn<DataSourceItem>()
                .setTitle("年龄")
                .setDataIndex("age");
        //
        ProColumn<DataSourceItem> column4 = new ProColumn<DataSourceItem>()
                .setTitle("地址")
                .setDataIndex("address");

        return List.of(column1, column2, column3, column4);
    }


    /**
     * @return
     */
    List<DataSourceItem> getDataSource() {
        DataSourceItem item1 = new DataSourceItem()
                .setKey("1")
                .setName("John Brown")
                .setAge(32)
                .setAddress("New York No. 1 Lake Park");
        //
        DataSourceItem item2 = new DataSourceItem()
                .setKey("2")
                .setName("Jim Green")
                .setAge(42)
                .setAddress("London No. 1 Lake Park");
        //
        DataSourceItem item3 = new DataSourceItem()
                .setKey("3")
                .setName("Joe Black")
                .setAge(32)
                .setAddress("Sidney No. 1 Lake Park");

        return List.of(item1, item2, item3);
    }


    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Accessors(chain = true)
    public static class DataSourceItem {
        String key;
        String name;
        Number age;
        String address;
    }


}
