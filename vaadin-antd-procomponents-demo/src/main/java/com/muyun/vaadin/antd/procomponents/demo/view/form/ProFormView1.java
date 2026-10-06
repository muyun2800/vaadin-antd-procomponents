package com.muyun.vaadin.antd.procomponents.demo.view.form;


import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route("demo/pro-form1")
@SuppressWarnings("java:S1199")
public class ProFormView1 extends Div {

    public ProFormView1() {

        //
        Div div = new Div("hello!");
        super.add(div);

    }
}
