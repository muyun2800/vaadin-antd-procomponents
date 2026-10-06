package com.muyun.vaadin.antd.procomponents.demo.view.card;


import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.card.ProCard;

/**
 * @author muyun
 */
@Route("demo/pro-card1")
@SuppressWarnings("java:S1199")
public class ProCardView1 extends Div {

    public ProCardView1() {
        ProCard proCard = new ProCard();
        proCard.setTitle("标题");
        proCard.setExtra("extra");
        proCard.setBordered(true);

        proCard.getStyle().set("maxWidth", "300px");

        proCard.setTooltip("这是提示");
        {
            Div div = new Div("hello!");
            proCard.add(div);
        }
        super.add(proCard);
    }
}
