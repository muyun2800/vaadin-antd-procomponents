package com.muyun.vaadin.antd.procomponents.demo.view.layout;


import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/pro-layout2")
@SuppressWarnings("java:S1199")
public class ProLayoutView2 extends Div {

    public ProLayoutView2() {
        //
        Div div = new Div("hello!");
        super.add(div);
    }
}
