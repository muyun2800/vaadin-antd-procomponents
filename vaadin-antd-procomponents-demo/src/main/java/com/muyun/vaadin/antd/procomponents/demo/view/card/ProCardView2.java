package com.muyun.vaadin.antd.procomponents.demo.view.card;


import com.muyun.vaadin.antd.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.card.ProCard;

/**
 * 加载中
 *
 * @author muyun
 */
@Route("demo/pro-card2")
@SuppressWarnings("java:S1199")
public class ProCardView2 extends Div {

    public ProCardView2() {
        //
        ProCard proCard1 = new ProCard();
        proCard1.setTitle("标题");
        proCard1.getStyle().set("maxWidth", "300px");
        {
            Div div1 = new Div("hello!");
            proCard1.add(div1);
        }
        add(proCard1);
        //
        Button btn1 = new Button("设置加载中");
        btn1.addClickListener(event -> {
            proCard1.setLoading(true);
        });
        add(btn1);
        Button btn2 = new Button("取消加载中");
        btn2.addClickListener(event -> {
            proCard1.setLoading(false);
        });
        add(btn2);
        //


    }
}
