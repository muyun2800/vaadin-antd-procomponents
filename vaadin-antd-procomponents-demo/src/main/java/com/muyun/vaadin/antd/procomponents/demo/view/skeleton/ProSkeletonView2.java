package com.muyun.vaadin.antd.procomponents.demo.view.skeleton;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.skeleton.ProSkeleton;

/**
 * 结果页
 * @author muyun
 *
 */
@Route("demo/pro-skeleton2")
@SuppressWarnings("java:S1199")
public class ProSkeletonView2 extends Div {


    public ProSkeletonView2() {
        getStyle().set("padding", "24px").setBackground("white");
        //
        ProSkeleton skeleton = new ProSkeleton();
        add(skeleton);
        // 结果
        skeleton.setType("result");
    }
}
