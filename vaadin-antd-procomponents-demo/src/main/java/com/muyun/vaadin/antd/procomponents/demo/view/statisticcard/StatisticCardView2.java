package com.muyun.vaadin.antd.procomponents.demo.view.statisticcard;


import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.statisticcard.Statistic;
import com.muyun.vaadin.antd.procomponents.statisticcard.StatisticCard;
import com.muyun.vaadin.antd.procomponents.statisticcard.props.StatisticProps;

/**
 * @author muyun
 */
@Route("demo/statistic-card2")
@SuppressWarnings("java:S1199")
public class StatisticCardView2 extends Div {


    public StatisticCardView2() {
        StatisticCard statisticCard = new StatisticCard();
        statisticCard.setTitle("大盘趋势");
        statisticCard.getStyle().set("maxWidth", "480px");
        {
            StatisticProps statisticParam = new StatisticProps();
            statisticParam.setTitle("实际完成度");
            statisticParam.setValue("82.3%");
            {
                Statistic statistic = new Statistic();
                statistic.setTitle("日同比");
                statistic.setValue("6.47%");
                statistic.setTrend("up");
                statisticParam.setDescription(statistic);
            }
            statisticCard.setStatistic(statisticParam);
        }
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
