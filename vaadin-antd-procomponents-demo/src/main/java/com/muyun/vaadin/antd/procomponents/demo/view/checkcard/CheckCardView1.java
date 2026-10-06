package com.muyun.vaadin.antd.procomponents.demo.view.checkcard;


import cn.hutool.core.lang.Console;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.checkcard.CheckCard;

/**
 *
 * @author muyun
 *
 */
@Route("demo/check-card1")
@SuppressWarnings("java:S1199")
public class CheckCardView1 extends Div {

    public CheckCardView1() {
        CheckCard checkCard = new CheckCard();
        checkCard.setAvatar("https://gw.alipayobjects.com/zos/bmw-prod/f601048d-61c2-44d0-bf57-ca1afe7fd92e.svg");
        checkCard.setTitle("示例一");
        checkCard.setDescriptionText("选择一个由流程编排提供的典型用户案例，可以从中学习到流程编排很多设计理念。");
        checkCard.addChangeListener(checked ->{
            Console.log("checked = " + checked);
        });

        add(checkCard);
    }
}
