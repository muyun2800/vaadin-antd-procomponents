package com.muyun.vaadin.antd.procomponents.demo.view.statisticcard;


import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.statisticcard.StatisticCard;

/**
 * @author muyun
 */
@Route("demo/statistic-card1")
@SuppressWarnings("java:S1199")
public class StatisticCardView1 extends Div {

    public StatisticCardView1() {
        StatisticCard statisticCard = new StatisticCard();
        statisticCard.setTitle("大盘趋势");
        statisticCard.getStyle().set("maxWidth", "980px");


        statisticCard.setTooltip("大盘说明");
        {
            Image image = new Image();
            image.setSrc("https://gw.alipayobjects.com/zos/alicdn/a-LN9RTYq/zhuzhuangtu.svg");
            image.setAlt("柱状图");
            image.setWidth("100%");
            statisticCard.setChart(image);
        }
        super.add(statisticCard);

    }
}
