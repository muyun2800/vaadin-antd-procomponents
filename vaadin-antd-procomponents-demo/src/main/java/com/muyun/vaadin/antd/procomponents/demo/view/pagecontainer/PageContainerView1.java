package com.muyun.vaadin.antd.procomponents.demo.view.pagecontainer;


import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.pagecontainer.PageContainer;
import com.muyun.vaadin.antd.procomponents.pagecontainer.props.BreadcrumbProps;
import com.muyun.vaadin.antd.procomponents.pagecontainer.props.PageHeader;
import com.muyun.vaadin.antd.procomponents.pagecontainer.props.TabPaneProps;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/page-container1")
@SuppressWarnings("java:S1199")
public class PageContainerView1 extends Div {

    public PageContainerView1() {
        PageContainer pageContainer = new PageContainer();
        PageHeader header = new PageHeader();
        // 面包屑
        {
            BreadcrumbProps breadcrumbProps = new BreadcrumbProps();
            {
                BreadcrumbProps.BreadcrumbItem item1 = new BreadcrumbProps.BreadcrumbItem()
                        .setTitle("一级页面")
                        .setPath("");
                BreadcrumbProps.BreadcrumbItem item2 = new BreadcrumbProps.BreadcrumbItem()
                        .setTitle("二级页面")
                        .setPath("");
                BreadcrumbProps.BreadcrumbItem item3 = new BreadcrumbProps.BreadcrumbItem()
                        .setTitle("三级页面")
                        .setPath("");
                breadcrumbProps.setItems(List.of(item1, item2, item3));
            }
            header.setTitle("页面标题")
                  .setBreadcrumb(breadcrumbProps);
            pageContainer.setHeader(header);
        }
        // TabList
        {
            TabPaneProps tab1 = new TabPaneProps().setTabKey("1").setTab("已选择");
            TabPaneProps tab2 = new TabPaneProps().setTabKey("2").setTab("可点击");
            TabPaneProps tab3 = new TabPaneProps().setTabKey("3").setTab("禁用").setDisabled(true);
            pageContainer.setTabList(List.of(tab1, tab2, tab3));
        }

        add(pageContainer);
    }
}
