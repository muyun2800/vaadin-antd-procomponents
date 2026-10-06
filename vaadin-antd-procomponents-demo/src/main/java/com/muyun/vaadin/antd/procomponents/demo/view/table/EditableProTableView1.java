package com.muyun.vaadin.antd.procomponents.demo.view.table;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.muyun.vaadin.antd.procomponents.field.ProFieldValueType;
import com.muyun.vaadin.antd.procomponents.table.EditableProTable;
import com.muyun.vaadin.antd.procomponents.table.props.ProColumn;
import com.muyun.vaadin.antd.procomponents.table.props.RecordCreatorProps;
import com.muyun.vaadin.antd.procomponents.table.props.ScrollProps;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author muyun
 */
@Route("demo/table/editable-pro-table1")
@SuppressWarnings("java:S1199")
public class EditableProTableView1 extends Div {


    public EditableProTableView1() {
        EditableProTable<DataItem> proTable = new EditableProTable<>();
        //
        proTable.setRowKey("id");
        proTable.setHeaderTitle("可编辑表格");
        proTable.setMaxLength(5);
        proTable.setLoading(false);

        RecordCreatorProps creatorProps = new RecordCreatorProps();
        creatorProps.setPosition("bottom");
        // language=JavaScript
        creatorProps.setRecord("""
                 () => ({ id: (Math.random() * 1000000).toFixed(0) })
                """);
        proTable.setRecordCreatorProps(creatorProps);
        proTable.setScroll(new ScrollProps(960));
        List<ProColumn<DataItem>> columns = createColumns();
        proTable.setColumns(columns);
        //
        List<DataItem> datasource = getDatasource();
        proTable.setValue(datasource);


        //
        add(proTable);
    }


    /**
     * @return
     */
    List<ProColumn<DataItem>> createColumns() {
        ProColumn<DataItem> column1 = new ProColumn<DataItem>()
                .setTitle("活动名称1")
                .setDataIndex("title")
                .setTooltip("只读，使用form.getFieldValue获取不到值")
                .setWidth("15%")
                // language=JavaScript
                .setFormItemProps("""
                         (_form, { rowIndex }) => {
                                 return {
                                   rules:
                                     rowIndex > 1 ? [{ required: true, message: '此项为必填项' }] : [],
                                 };
                         }
                        """);
        //
        ProColumn<DataItem>  column2 = new ProColumn<DataItem> ()
                .setTitle("活动名称2")
                .setDataIndex("readonly")
                .setWidth("15%")
                .setTooltip("只读，使用form.getFieldValue可以获取到值");
        //
        ProColumn <DataItem> column3 = new ProColumn<DataItem> ()
                .setTitle("状态")
                .setDataIndex("state")
                .setKey("state")
                .setValueType(ProFieldValueType.SELECT);
        Map<String, ValueEnumType> enumTypeMap = new HashMap<>();
        enumTypeMap.put("all", new ValueEnumType("全部", "Default"));
        enumTypeMap.put("open", new ValueEnumType("未解决", "Error"));
        enumTypeMap.put("closed", new ValueEnumType("已解决", "Success"));
        column3.setValueEnum(enumTypeMap);

        //
        ProColumn<DataItem>  column4 = new ProColumn<DataItem> ()
                .setTitle("描述")
                .setDataIndex("decs")
                // language=JavaScript
                .setFieldProps("""
                        (form, { rowKey, rowIndex }) => {
                                if (form.getFieldValue([rowKey || '', 'title']) === '不好玩') {
                                  return {
                                    disabled: true,
                                  };
                                }
                                if (rowIndex > 9) {
                                  return {
                                    disabled: true,
                                  };
                                }
                                return {};
                              }
                        
                        """);

        //
        ProColumn <DataItem> column5 = new ProColumn<DataItem> ()
                .setTitle("活动时间")
                .setDataIndex("createdAt")
                .setValueType(ProFieldValueType.DATE);

        //
        ProColumn<DataItem>  column6 = new ProColumn<DataItem> ()
                .setTitle("操作")
                .setValueType(ProFieldValueType.OPTION)
                .setWidth("200px")
                // language=JavaScript
                .setRender("""
                        (_text, record, _, action) => [
                                <a
                                  key="editable"
                                  onClick={() => {
                                    action?.startEditable?.(record.id);
                                  }}
                                >
                                  编辑
                                </a>,
                                <a
                                  key="delete"
                                  onClick={() => {
                                    setDataSource2(dataSource2.filter((item) => item.id !== record.id));
                                  }}
                                >
                                  删除
                                </a>,
                              ]
                        """);
        return List.of(column1, column2, column3, column4, column5, column6);
    }


    /**
     * @return
     */
    List<DataItem> getDatasource() {
        DataItem item1 = new DataItem()
                .setId(624748504L)
                .setTitle("活动名称一")
                .setReadonly("活动名称一")
                .setDecs("这个活动真好玩")
                .setState("open")
                .setCreatedAt(1590486176000L)
                .setUpdateAt(1590486176000L);
        //
        DataItem item2 = new DataItem()
                .setId(624691229L)
                .setTitle("活动名称二")
                .setReadonly("活动名称二")
                .setDecs("这个活动真好玩")
                .setState("closed")
                .setCreatedAt(1590481162000L)
                .setUpdateAt(1590481162000L);
        return List.of(item1, item2);
    }


    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Accessors(chain = true)
    public static class DataItem {

        Long id;

        String title;

        String readonly;

        String decs;

        String state;

        Long createdAt;

        Long updateAt;

        Object[] children;


    }


}
