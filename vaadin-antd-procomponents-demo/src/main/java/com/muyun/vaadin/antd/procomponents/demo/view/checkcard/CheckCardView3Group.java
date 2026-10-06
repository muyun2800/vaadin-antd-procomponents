package com.muyun.vaadin.antd.procomponents.demo.view.checkcard;


import cn.hutool.core.lang.Console;
import com.muyun.vaadin.antd.procomponents.checkcard.CheckCardGroup;
import com.muyun.vaadin.antd.procomponents.checkcard.props.CheckCardGroupOption;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.router.Route;

import java.util.List;

/**
 * @author muyun
 */
@Route("demo/check-card3")
@SuppressWarnings("java:S1199")
public class CheckCardView3Group extends Div {

    public CheckCardView3Group() {

        CheckCardGroup group = new CheckCardGroup();
        group.setDefaultValue("B");
        {
            CheckCardGroupOption option1 = new CheckCardGroupOption("图像分类", "这是一段关于该算法的说明1", "A");
            //
            CheckCardGroupOption option2 = new CheckCardGroupOption("物体检测", "这是一段关于该算法的说明2", "B");
            option2.setAvatar(new Image("https://gw.alipayobjects.com/zos/bmw-prod/ae0adacf-9456-4ed3-b1ab-51e4417d8d0c.svg", "xx"));
            //
            CheckCardGroupOption option3 = new CheckCardGroupOption("OCR自定义", "这是一段关于该算法的说明3", "C");
            option3.setAvatar(new Image("https://gw.alipayobjects.com/zos/bmw-prod/ae0adacf-9456-4ed3-b1ab-51e4417d8d0c.svg", "xx"));
            option3.setOnChange(checked -> {
                
                Console.log("checked = " + checked);
            });

            //
            group.setOptions(List.of(option1, option2, option3));
        }
        // 事件
        group.addChangeListener(event -> {
            Console.log("event = " + event);
        });
        add(group);

    }
}
