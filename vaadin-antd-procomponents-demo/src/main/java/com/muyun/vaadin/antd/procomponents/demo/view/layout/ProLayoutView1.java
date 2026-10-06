package com.muyun.vaadin.antd.procomponents.demo.view.layout;


import com.muyun.vaadin.antd.procomponents.layout.ProLayout;
import com.muyun.vaadin.antd.procomponents.layout.enums.MenuLayout;
import com.muyun.vaadin.antd.procomponents.layout.props.AvatarProps;
import com.muyun.vaadin.antd.procomponents.layout.props.BgLayoutImg;
import com.muyun.vaadin.antd.procomponents.layout.props.RouteItem;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLayout;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/pro-layout1")
@SuppressWarnings("java:S1199")
public class ProLayoutView1 extends Div implements RouterLayout {

    private static final String ICON_URL = "https://gw.alipayobjects.com/zos/antfincdn/upvrAjAPQX/Logo_Tech%252520UI.svg";

    ProLayout proLayout;

    public ProLayoutView1() {
        proLayout = new ProLayout();
        proLayout.setLayout(MenuLayout.MIX);
        proLayout.setTitle("Ant Design Pro2");
        proLayout.setLogo("https://gw.alipayobjects.com/zos/rmsportal/KDpgvguMpGfqaHPjicRK.svg");
        proLayout.setFixSiderbar(true);
        // 头像
        {
            AvatarProps avatarProps = new AvatarProps()
                    .setSrc("https://gw.alipayobjects.com/zos/antfincdn/efFD%24IOql2/weixintupian_20170331104822.jpg")
                    .setSize("small")
                    .setTitle("七妮妮");
            proLayout.setAvatarProps(avatarProps);
        }
        // BgLayoutImgList
        {
            BgLayoutImg img1 = new BgLayoutImg().setLeft(85).setBottom(100).setHeight("303px")
                                                .setSrc("https://img.alicdn.com/imgextra/i2/O1CN01O4etvp1DvpFLKfuWq_!!6000000000279-2-tps-609-606.png");
            BgLayoutImg img2 = new BgLayoutImg().setRight(-45).setBottom(-68).setHeight("303px")
                                                .setSrc("https://img.alicdn.com/imgextra/i2/O1CN01O4etvp1DvpFLKfuWq_!!6000000000279-2-tps-609-606.png");
            BgLayoutImg img3 = new BgLayoutImg().setLeft(0).setBottom(0).setHeight("331x")
                                                .setSrc("https://img.alicdn.com/imgextra/i3/O1CN018NxReL1shX85Yz6Cx_!!6000000005798-2-tps-884-496.png");
            proLayout.setBgLayoutImgList(List.of(img1, img2, img3));
        }
        //
        RouteItem routeItem = createRouteItem();
        proLayout.setRoute(routeItem);

        //


        add(proLayout);


    }


    private RouteItem createRouteItem() {
        RouteItem rootItem = new RouteItem();
        rootItem.setPath("/");
        {
            RouteItem item1 = new RouteItem();
            item1.setPath("/welcome");
            item1.setName("欢迎");
            item1.setIcon("smile");
            //
            rootItem.add(item1);
        }
        {
            RouteItem item2 = new RouteItem();
            item2.setPath("/admin");
            item2.setName("管理页");
            item2.setIcon("crown");
            //
            rootItem.add(item2);
            {
                RouteItem item21 = new RouteItem();
                item21.setPath("/admin/sub-page1");
                item21.setName("一级页面");
                item21.setIcon(ICON_URL);
                item2.add(item21);
                //
                RouteItem item22 = new RouteItem();
                item22.setPath("/admin/sub-page2");
                item22.setName("二级页面");
                item22.setIcon(ICON_URL);
                item2.add(item22);
                //
                RouteItem item23 = new RouteItem();
                item23.setPath("/admin/sub-page3");
                item23.setName("三级页面");
                item23.setIcon(ICON_URL);
                item2.add(item23);
            }
        }
        //
        {
            RouteItem item3 = new RouteItem();
            item3.setPath("/list");
            item3.setName("列表页");
            item3.setIcon("table");
            rootItem.add(item3);
            {
                RouteItem item31 = new RouteItem();
                item31.setPath("/list/sub-page");
                item31.setName("列表页面");
                item3.add(item31);
                {
                    RouteItem item311 = new RouteItem();
                    item311.setPath("/list/sub-page/sub-sub-page1");
                    item311.setName("一一级列表页面");
                    item31.add(item311);
                    //
                    RouteItem item312 = new RouteItem();
                    item312.setPath("/list/sub-page/sub-sub-page2");
                    item312.setName("一二级列表页面");
                    item31.add(item312);
                    //
                    RouteItem item313 = new RouteItem();
                    item313.setPath("/list/sub-page/sub-sub-page3");
                    item313.setName("一三级列表页面");
                    item31.add(item313);
                }
                //
                RouteItem item32 = new RouteItem();
                item32.setPath("/list/sub-page2");
                item32.setName("二级列表页面");
                item3.add(item32);
                //
                RouteItem item33 = new RouteItem();
                item33.setPath("/list/sub-page3");
                item33.setName("三级列表页面");
                item3.add(item33);
            }
        }
        return rootItem;

    }
}
