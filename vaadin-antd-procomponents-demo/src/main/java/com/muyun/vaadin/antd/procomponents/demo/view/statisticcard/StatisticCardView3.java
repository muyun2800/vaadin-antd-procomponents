package com.muyun.vaadin.antd.procomponents.demo.view.statisticcard;


import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.statisticcard.Statistic;
import com.muyun.vaadin.antd.procomponents.statisticcard.StatisticCard;
import com.muyun.vaadin.antd.procomponents.statisticcard.props.StatisticProps;

/**
 * 带footer的统计组件
 *
 * @author muyun
 */
@Route("demo/statistic-card3")
@SuppressWarnings("java:S1199")
public class StatisticCardView3 extends Div {

    public StatisticCardView3() {
        //
        StatisticCard statisticCard = new StatisticCard();
        statisticCard.setTitle("财年业绩目标");
        statisticCard.getStyle().set("maxWidth", "480px");
        {
            StatisticProps statisticProps = new StatisticProps();
            statisticProps.setTitle("实际完成度");
            statisticProps.setValue("82.6");
            statisticProps.setSuffix("亿");
            {
                Statistic statistic = new Statistic();
                statistic.setTitle("日同比");
                statistic.setValue("6.47%");
                statistic.setTrend("up");
                statisticProps.setDescription(statistic);
            }
            statisticCard.setStatistic(statisticProps);
        }
        {
            Image image = new Image();
            image.setSrc("https://gw.alipayobjects.com/zos/alicdn/PmKfn4qvD/mubiaowancheng-lan.svg");
            image.setAlt("进度条");
            image.setWidth("100%");
            statisticCard.setChart(image);
        }
        // footer
        {
            Div divFooter = new Div();
            {
                Statistic statistic1 = new Statistic("财年业绩完成率", "70.98%");
                Statistic statistic2 = new Statistic("去年同期业绩完成率", "86.98%").setLayout("horizontal");
                Statistic statistic3 = new Statistic("前年同期业绩完成率", "88.98%").setLayout("horizontal");
                divFooter.add(statistic1, statistic2, statistic3);
            }
            statisticCard.setFooter(divFooter);
        }

        super.add(statisticCard);

    }
}
