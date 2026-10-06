package com.muyun.vaadin.antd.procomponents.demo.view.table;


import cn.hutool.core.lang.Console;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.procomponents.table.prolist.ProList;
import com.muyun.vaadin.antd.procomponents.table.prolist.props.*;
import com.muyun.vaadin.antd.procomponents.table.props.RowEditableConfig;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/table/pro-list2")
@SuppressWarnings("java:S1199")
public class ProListView2 extends Div {

    public static final String IMAGE_URL = "https://gw.alipayobjects.com/zos/antfincdn/efFD%24IOql2/weixintupian_20170331104822.jpg";


    public ProListView2() {
        ProList proList = new ProList();
        proList.setRowKey("id");
        proList.setHeaderTitle("基础列表");
        proList.setDataSource(getDataSource());
        proList.setShowActions("hover");
        proList.setEditable(new RowEditableConfig().setOnSave("""
                async (key, record, originRow) => {
                    console.log(key, record, originRow);
                    return false;
                }
                """));

        proList.addDataSourceChangeListener(dataSource -> {
            List<DataSourceItem> newDataSource = dataSource.getNewDataSource(DataSourceItem.class);
            Console.log("newDataSource = " + newDataSource);
            proList.setDataSource(newDataSource);

        });
        // metas
        ProListMetas metas = new ProListMetas()
                .setTitle(new ProListMeta().setDataIndex("name"))
                .setAvatar(new ProListMeta().setDataIndex("image").setEditable(false))
                .setDescription(new ProListMeta().setDataIndex("desc"))
                .setSubTitle(new ProListMeta().setRenderScript("""
                        () => {
                            return (
                                <Space size={0}>
                                    <Tag color="blue">Ant Design</Tag>
                                    <Tag color="#5BD8A6">TechUI</Tag>
                                </Space>
                            );
                        }  
                        """))
                .setActions(new ProListMetaAction().setRenderScript("""
                         (text, row, index, action) => [
                                <a
                                    onClick={() => {
                                         action?.startEditable(row.id);
                                    }}
                                    key="link"
                                >
                                    编辑
                                </a>
                            ]
                        """));
        proList.setMetas(metas);
        // card
        proList.setItemCardProps(new CheckCardProps().setGhost(true));
        proList.setGrid(new ListGridType().setGutter(16).setColumn(2));
        //
        add(proList);

    }


    /**
     * @return
     */
    List<DataSourceItem> getDataSource() {
        DataSourceItem item1 = new DataSourceItem()
                .setId("1")
                .setName("语雀的天空")
                .setImage(IMAGE_URL)
                .setDesc("我是一条测试的描述1");
        //
        DataSourceItem item2 = new DataSourceItem()
                .setId("2")
                .setName("Ant Design")
                .setImage(IMAGE_URL)
                .setDesc("我是一条测试的描述2");
        //
        DataSourceItem item3 = new DataSourceItem()
                .setId("3")
                .setName("蚂蚁金服体验科技")
                .setImage(IMAGE_URL)
                .setDesc("我是一条测试的描述3");
        //
        DataSourceItem item4 = new DataSourceItem()
                .setId("4")
                .setName("TechUI")
                .setImage(IMAGE_URL)
                .setDesc("我是一条测试的描述4");


        return List.of(item1, item2, item3, item4);

    }


    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Accessors(chain = true)
    public static class DataSourceItem {
        String id;
        String name;
        String image;
        String desc;
    }


}
