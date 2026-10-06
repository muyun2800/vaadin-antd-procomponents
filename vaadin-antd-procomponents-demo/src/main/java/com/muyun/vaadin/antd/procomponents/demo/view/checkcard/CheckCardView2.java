package com.muyun.vaadin.antd.procomponents.demo.view.checkcard;


import cn.hutool.core.lang.Console;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.checkcard.CheckCard;
import com.muyun.vaadin.antd.procomponents.checkcard.CheckCardGroup;

/**
 *
 *
 * @author muyun
 */
@Route("demo/check-card2")
@SuppressWarnings("java:S1199")
public class CheckCardView2 extends Div {


    public CheckCardView2() {

        CheckCardGroup group = new CheckCardGroup();
        group.setDefaultValue("B");
        {
            CheckCard checkCard1 = new CheckCard();
            checkCard1.setAvatar("https://gw.alipayobjects.com/zos/bmw-prod/f601048d-61c2-44d0-bf57-ca1afe7fd92e.svg");
            checkCard1.setTitle("示例一");
            checkCard1.setDescriptionText("选择一个由流程编排提供的典型用户案例，可以从中学习到流程编排很多设计理念。");
            //
            CheckCard checkCard2 = new CheckCard();
            checkCard2.setAvatar("https://gw.alipayobjects.com/zos/bmw-prod/f601048d-61c2-44d0-bf57-ca1afe7fd92e.svg");
            checkCard2.setTitle("示例一");
            checkCard2.setDescriptionText("选择一个由流程编排提供的典型用户案例，可以从中学习到流程编排很多设计理念。");
            //
            group.add(checkCard1, checkCard2);

        }
        // 事件
        group.addChangeListener(event -> {
            Console.log("event = " + event);
        });
        add(group);

    }
}
