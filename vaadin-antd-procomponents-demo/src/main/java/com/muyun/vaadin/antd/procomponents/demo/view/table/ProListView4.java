package com.muyun.vaadin.antd.procomponents.demo.view.table;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.procomponents.table.prolist.props.*;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.table.prolist.*;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;

/**
 * 卡片列表
 *
 * @author muyun
 */
@Route("demo/table/pro-list4")
@SuppressWarnings("java:S1199")
public class ProListView4 extends Div {

    public ProListView4() {
        ProList proList = new ProList();
        proList.setRowKey("id");
        proList.setGhost(true);
        proList.setItemCardProps(new CheckCardProps().setGhost(true));
        proList.setPagination(new ListPaginationConfig().setDefaultPageSize(8).setShowSizeChanger(false));
        proList.setShowActions("hover");
        proList.setGrid(new ListGridType().setGutter(16).setColumn(2));
        // metas
        ProListMetas metas = new ProListMetas()
                .setTitle(new ProListMeta().setDataIndex("title"))
                .setSubTitle(new ProListMeta()
                        .setDataIndex("subTitle")
                        .setRenderScript("""
                                (text, row, index, action) => [
                                      <Tag color="#5BD8A6">语雀专栏</Tag>
                                ]
                                """))
                .setAvatar(new ProListMeta().setDataIndex("avatar"))
                .setContent(new ProListMeta()
                        .setDataIndex("content")
                        .setRenderScript("""
                                    (text, row, index, action) => [
                                        <div
                                          style={{
                                            flex: 1,
                                          }}>
                                           <div
                                            style={{
                                                width: 200,
                                            }}>
                                              <div>发布中</div>
                                              <Progress percent={80} />
                                          </div>
                                       </div>
                                    ]
                                """)
                )
                .setActions(new ProListMetaAction()
                        .setRenderScript("""
                                     (text, row, index, action) => [
                                            <a key="run">邀请</a>, <a key="delete">删除</a>
                                      ]
                                """)
                        .setCardActionProps("actions"));


        proList.setMetas(metas);


        proList.setHeaderTitle("卡片列表展示");

        //
        List<DataSourceItem> dataSource = getDataSource();
        proList.setDataSource(dataSource);


        //
        add(proList);

    }


    /**
     * @return
     */
    List<DataSourceItem> getDataSource() {
        List<DataSourceItem> itemList = new ArrayList<>();
        String[] titleArray = new String[]{"语雀的天空", "Ant Design", "蚂蚁金服体验科技", "TechUI", "TechUI 2.0",
                "Bigfish", "Umi", "Ant Design Pro"};
        for (int i = 0; i < titleArray.length; i++) {
            String title = titleArray[i];
            DataSourceItem item = new DataSourceItem()
                    .setId(Integer.toString(i))
                    .setTitle(title)
                    .setSubTitle("语雀")
                    .setAvatar("https://gw.alipayobjects.com/zos/antfincdn/UCSiy1j6jx/xingzhuang.svg")
                    .setContent("发布中...");
            itemList.add(item);
        }


        return itemList;
    }


    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Accessors(chain = true)
    public static class DataSourceItem {
        String id;
        String title;
        String subTitle;
        String actions;
        String avatar;
        String content;

    }


}
