package com.muyun.vaadin.antd.procomponents.demo.view.table;


import cn.hutool.core.lang.TypeReference;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.muyun.vaadin.antd.procomponents.field.ProFieldValueType;
import com.muyun.vaadin.antd.procomponents.schemaform.props.FormSchema;
import com.muyun.vaadin.antd.procomponents.table.ProTable;
import com.muyun.vaadin.antd.procomponents.table.props.*;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author muyun
 */
@Route("demo/table/pro-table1")
@SuppressWarnings("java:S1199")
public class ProTableView1 extends Div {


    public ProTableView1() {
        ProTable<DataSourceItem> proTable = new ProTable<>(DataSourceItem.class);
        List<ProColumn<DataSourceItem>> columns = createColumns();
        proTable.setColumns(columns);
        proTable.setCardBordered(true);
        proTable.setDateFormatter("string");
        proTable.setHeaderTitle("高级表格");
        proTable.setRowKey("id");
        //
        UI ui = UI.getCurrent();
        ThreadUtil.execAsync(() -> {
            List<DataSourceItem> datasource = getDatasource();
            ui.access(() -> {
                        // nop
                    }
            );
        });
        //
        RowEditableConfig editableConfig = new RowEditableConfig();
        editableConfig.setType("multiple");
        proTable.setEditable(editableConfig);
        //
        ColumnStateType stateType = new ColumnStateType()
                .setPersistenceKey("pro-table-singe-demos")
                .setPersistenceType("localStorage");
        stateType.setDefaultValue(Collections.singletonMap("option",
                new ColumnStateType.ColumnsState().setFixed("'right").setDisable(true)));
        proTable.setColumnsState(stateType);
        //
        OptionConfig optionConfig = new OptionConfig()
                .setSetting(new OptionConfig.SettingOptionType().setListsHeight(400));
        proTable.setOptions(optionConfig);
        //
        TablePaginationConfig paginationConfig = new TablePaginationConfig().setPageSize(5);
        proTable.setPagination(paginationConfig);
        //
        ProFormProps formProps = new ProFormProps()
                .setSyncToUrl("""
                        (values, type) => {
                                  if (type === 'get') {
                                    return {
                                      ...values,
                                      createdAt: [values.startTime, values.endTime],
                                    };
                                  }
                                  return values;
                                }                 
                        """);
        proTable.setForm(formProps);

        //
        add(proTable);
    }


    /**
     * @return
     */
    List<ProColumn<DataSourceItem>> createColumns() {
        ProColumn<DataSourceItem> column1 = new ProColumn<DataSourceItem>()
                .setDataIndex("index")
                .setWidth("48px")
                .setValueType(ProFieldValueType.INDEX_BORDER);
        //
        ProColumn<DataSourceItem> column2 = new ProColumn<DataSourceItem>()
                .setTitle("标题")
                .setDataIndex("title")
                .setCopyable(true)
                .setTooltip("标题过长会自动收缩");
        FormItemProps formItemProps2 = new FormItemProps()
                .setRules(new FormSchema.Rule("此项为必填项", true));
        column2.setFormItemProps(formItemProps2);
        //
        ProColumn<DataSourceItem> column3 = new ProColumn<DataSourceItem>()
                .setDisable(true)
                .setTitle("状态")
                .setDataIndex("state")
                .setFilters(true)
                .setEllipsis(true)
                .setValueType(ProFieldValueType.SELECT);
        Map<String, ValueEnumType> enumTypeMap = new HashMap<>();
        String longText = CharSequenceUtil.repeat("超长", 50);
        enumTypeMap.put("all", new ValueEnumType(longText));
        enumTypeMap.put("open", new ValueEnumType("未解决", "Error"));
        enumTypeMap.put("closed", new ValueEnumType("已解决", "Success", true));
        enumTypeMap.put("processing", new ValueEnumType("解决中", "Processing"));
        column3.setValueEnum(enumTypeMap);
        //
        ProColumn<DataSourceItem> column4 = new ProColumn<DataSourceItem>()
                .setTitle("标签")
                .setDataIndex("labels")
                .setDisable(true)
                .setSearch(false);
        column4.setRenderFormItem("""
                (_, { defaultRender }) => {
                      return defaultRender(_);
                    }
                """);
        column4.setRender("""
                (_, record) => (
                      <Space>
                        {record.labels.map(({ name, color }) => (
                          <Tag color={color} key={name}>
                            {name}
                          </Tag>
                        ))}
                      </Space>
                    )
                """);
        //
        ProColumn<DataSourceItem> column5 = new ProColumn<DataSourceItem>()
                .setTitle("创建时间")
                .setKey("showTime")
                .setDataIndex("createdAt")
                .setValueType(ProFieldValueType.DATE)
                .setSorter("true")
                .setHideInSearch(true);
        //
        ProColumn<DataSourceItem> column6 = new ProColumn<DataSourceItem>()
                .setTitle("创建时间")
                //.setKey("showTime")
                .setDataIndex("createdAt")
                .setValueType(ProFieldValueType.DATE_RANGE)
                .setHideInTable(true);
        //  column6.setSearch()

        //
        ProColumn<DataSourceItem> column7 = new ProColumn<DataSourceItem>()
                .setTitle("操作")
                .setValueType(ProFieldValueType.OPTION)
                .setKey("option")
                .setRender("""
                        (text, record, _, action) => [
                              <a
                                key="editable"
                                onClick={() => {
                                  action?.startEditable?.(record.id);
                                }}
                              >
                                编辑
                              </a>,
                              <a href={record.url} target="_blank" rel="noopener noreferrer" key="view">
                                查看
                              </a>,
                            ]
                        """);
        return List.of(column1, column2, column3, column4, column5, column6, column7);
    }


    public static final String AVATAR_URL = "https://gw.alipayobjects.com/zos/antfincdn/XAosXuNZyF/BiazfanxmamNRoxxVxka.png";

    public static final String ERROR ="error";

    public static final String USER_1 ="chenshuai2144";

    /**
     * @return
     */
    List<DataSourceItem> getDatasource() {
        DataSourceItem item1 = new DataSourceItem()
                .setId(624748504)
                .setNumber(6689)
                .setTitle("\uD83D\uDC1B [BUG]yarn install命令 antd2.4.5会报错")
                .setLabels(List.of(new Label("bug", ERROR)))
                .setState("open")
                .setLocked(false)
                .setComments(1)
                .setCreatedAt("1590486176000")
                .setUpdatedAt("1590487382000")
                .setClosedAt(null)
                .setAuthorAssociation("NONE")
                .setUser(USER_1)
                .setAvatar(AVATAR_URL);
        //
        DataSourceItem item2 = new DataSourceItem()
                .setId(624691229)
                .setNumber(6688)
                .setTitle("🐛 [BUG]无法创建工程npm create umi")
                .setLabels(List.of(new Label("bug", ERROR)))
                .setState("open")
                .setLocked(false)
                .setComments(0)
                .setCreatedAt("1590481162000")
                .setUpdatedAt("1590481162000")
                .setClosedAt(null)
                .setAuthorAssociation("NONE")
                .setUser(USER_1)
                .setAvatar(AVATAR_URL);
        //
        DataSourceItem item3 = new DataSourceItem()
                .setId(624674790)
                .setNumber(6685)
                .setTitle("🧐 [问题] build 后还存在 es6 的代码（Umi@2.13.13）")
                .setLabels(List.of(new Label("question", "success")))
                .setState("processing")
                .setLocked(false)
                .setComments(0)
                .setCreatedAt("1590479665000")
                .setUpdatedAt("1590479665000")
                .setClosedAt(null)
                .setAuthorAssociation("NONE")
                .setUser(USER_1)
                .setAvatar(AVATAR_URL);
        //
        DataSourceItem item4 = new DataSourceItem()
                .setId(624620220)
                .setNumber(6683)
                .setTitle("2.3.1版本如何在业务页面修改头部状态")
                .setLabels(List.of(new Label("question", "success")))
                .setState("closed")
                .setLocked(false)
                .setComments(2)
                .setCreatedAt("1590472704000")
                .setUpdatedAt("1590477459000")
                .setClosedAt(null)
                .setAuthorAssociation("NONE")
                .setUser(USER_1)
                .setAvatar(AVATAR_URL);
        //
        DataSourceItem item5 = new DataSourceItem()
                .setId(624592471)
                .setNumber(6682)
                .setTitle("hideChildrenInMenu设置后，子路由找不到了")
                .setLabels(List.of(new Label("bug", ERROR)))
                .setState("open")
                .setLocked(false)
                .setComments(2)
                .setCreatedAt("1590467159000")
                .setUpdatedAt("1590480051000")
                .setClosedAt(null)
                .setAuthorAssociation("NONE")
                .setUser(USER_1)
                .setAvatar(AVATAR_URL);
        //
        DataSourceItem item6 = new DataSourceItem()
                .setId(624556297)
                .setNumber(6680)
                .setTitle("🐛 [BUG]Umi UI 添加多个空白页，就会出错！把空白页都变成选中状态！")
                .setLabels(List.of(new Label("bug", ERROR)))
                .setState("open")
                .setLocked(false)
                .setComments(0)
                .setCreatedAt("1590459227000")
                .setUpdatedAt("1590459227000")
                .setClosedAt(null)
                .setAuthorAssociation("NONE")
                .setUser(USER_1)
                .setAvatar(AVATAR_URL);
        //
        DataSourceItem item7 = new DataSourceItem()
                .setId(624415799)
                .setNumber(6678)
                .setTitle("🐛 [BUG]第一次载入页面，菜单仅图标时，图标没有居中")
                .setLabels(List.of(new Label("bug", ERROR)))
                .setState("open")
                .setLocked(false)
                .setComments(1)
                .setCreatedAt("1590428061000")
                .setUpdatedAt("1590462355000")
                .setClosedAt(null)
                .setAuthorAssociation("NONE")
                .setUser(USER_1)
                .setAvatar(AVATAR_URL);
        //
        DataSourceItem item8 = new DataSourceItem()
                .setId(624300343)
                .setNumber(6675)
                .setTitle("build(deps-dev): bump eslint from 6.8.0 to 7.1.0")
                .setLabels(List.of(new Label("dependencies", "default")))
                .setState("open")
                .setLocked(false)
                .setComments(1)
                .setCreatedAt("1590413229000")
                .setUpdatedAt("1590413230000")
                .setClosedAt(null)
                .setAuthorAssociation("CONTRIBUTOR")
                .setUser(USER_1)
                .setAvatar(AVATAR_URL);


        return List.of(item1, item2, item3, item4, item5, item6, item7, item8);
    }


    /**
     * 这个地址不可靠，有时无法访问
     *
     * @return
     */
    List<DataSourceItem> getDatasource2() {
        String jsonStr = HttpUtil.get("https://proapi.azurewebsites.net/github/issues");
        List<DataSourceItem> dataSourceItems = JSONUtil.toBean(jsonStr, new TypeReference<List<DataSourceItem>>() {
        }, false);
        return dataSourceItems;
    }


    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Accessors(chain = true)
    public static class DataSourceItem {
        String url;

        Number id;


        Number number;

        String title;

        Boolean locked;

        String authorAssociation;

        String user;

        String avatar;


        List<Label> labels;


        String state;

        Number comments;

        String createdAt;

        String updatedAt;

        String closedAt;


    }

    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Label {
        String name;
        String color;

        public Label() {
        }

        public Label(String name, String color) {
            this.name = name;
            this.color = color;
        }
    }


}
