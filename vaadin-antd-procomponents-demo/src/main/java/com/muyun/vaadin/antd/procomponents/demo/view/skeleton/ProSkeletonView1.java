package com.muyun.vaadin.antd.procomponents.demo.view.skeleton;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.skeleton.ProSkeleton;

/**
 * 列表页
 * @author muyun
 *
 */
@Route("demo/pro-skeleton1")
@SuppressWarnings("java:S1199")
public class ProSkeletonView1 extends Div {

    public ProSkeletonView1() {
        getStyle().set("padding", "24px").setBackground("white");
        //
        ProSkeleton skeleton = new ProSkeleton();
        add(skeleton);
        // 列表
        skeleton.setType("list");
    }
}
