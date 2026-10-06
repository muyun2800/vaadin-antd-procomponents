package com.muyun.vaadin.antd.procomponents.demo.view.skeleton;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.skeleton.ProSkeleton;

/**
 * 详情页
 * @author muyun
 *
 */
@Route("demo/pro-skeleton3")
@SuppressWarnings("java:S1199")
public class ProSkeletonView3 extends Div {

    public ProSkeletonView3() {
        getStyle().set("padding", "24px").setBackground("white");
        //
        ProSkeleton skeleton = new ProSkeleton();
        add(skeleton);
        // 详情
        skeleton.setType("descriptions");

    }
}
