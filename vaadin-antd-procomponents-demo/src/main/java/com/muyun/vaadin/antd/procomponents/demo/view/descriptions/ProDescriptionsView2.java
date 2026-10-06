package com.muyun.vaadin.antd.procomponents.demo.view.descriptions;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.muyun.vaadin.antd.procomponents.descriptions.ProDescriptions;
import com.muyun.vaadin.antd.procomponents.descriptions.props.ProDescriptionsColumn;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 演示 dataSource 和 column
 *
 * @author muyun
 */
@Route("demo/pro-descriptions2")
@SuppressWarnings("java:S1199")
public class ProDescriptionsView2 extends Div {

    private static final String MONEY = "money";

    private static final String PERCENT = "percent";

    private static final String PROGRESS =  "progress";




    public ProDescriptionsView2() {

        ProDescriptions descriptions = new ProDescriptions();
        descriptions.setTitle("dataSource and columns");
        //
        ProDescriptionsColumn column1 = new ProDescriptionsColumn()
                .setTitle("文本")
                .setKey("text")
                .setDataIndex("id")
                .setEllipsis(true)
                .setCopyable(true);
        //
        Map<String, ValueEnumType> valueEnumMap = new HashMap<>();
        valueEnumMap.put("all", new ValueEnumType("全部", "Default"));
        valueEnumMap.put("open", new ValueEnumType("未解决", "Error"));
        valueEnumMap.put("closed", new ValueEnumType("已解决", "Success"));
        valueEnumMap.put("processing", new ValueEnumType("解决中", "Processing"));
        ProDescriptionsColumn column2 = new ProDescriptionsColumn()
                .setTitle("状态")
                .setKey("state")
                .setDataIndex("state")
                .setValueType("select")
                .setValueEnum(valueEnumMap);
        //
        ProDescriptionsColumn column3 = new ProDescriptionsColumn();
        column3.setTitle("状态")
               .setKey("state2")
               .setDataIndex("state2");
        //
        //
        ProDescriptionsColumn column4 = new ProDescriptionsColumn()
                .setTitle("日期")
                .setKey("date")
                .setDataIndex("date")
                .setValueType("date");
        //
        ProDescriptionsColumn column5 = new ProDescriptionsColumn()
                .setTitle(MONEY)
                .setKey(MONEY)
                .setDataIndex(MONEY)
                .setValueType(MONEY);
        //
        Div wrapper1 = new Div();
        wrapper1.add(new Button("链路"));
        wrapper1.add(new Button("报警"));
        wrapper1.add(new Button("查看"));
        ProDescriptionsColumn column6 = new ProDescriptionsColumn()
                .setTitle("操作")
                .setValueType("option")
                .setRenderComponent(wrapper1);

        //
        ProDescriptionsColumn column7 = new ProDescriptionsColumn()
                .setTitle("百分比")
                .setKey(PERCENT)
                .setDataIndex(PERCENT)
                .setValueType(PERCENT);

        ProDescriptionsColumn column8 = new ProDescriptionsColumn()
                .setTitle("进度条")
                .setKey(PROGRESS)
                .setDataIndex(PROGRESS)
                .setValueType(PROGRESS);

        List<ProDescriptionsColumn> columnList = List.of(column1, column2, column3, column4, column5, column6, column7, column8);
        descriptions.setColumns(columnList);
        //
        DataSourceItem dataSourceItem = new DataSourceItem()
                .setId("这是一段文本columns")
                .setDate("20200809")
                .setMoney("1212100")
                .setState("all")
                .setPercent(80.1)
                .setProgress(50.43)
                .setState2("open");
        descriptions.setDataSource(dataSourceItem);

        add(descriptions);
    }


    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Accessors(chain = true)
    static class DataSourceItem {
        private String id;
        private String date;
        private String money;
        private String state;
        private String state2;

        private Double percent;

        private Double progress;
    }

}
