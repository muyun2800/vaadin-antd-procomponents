package com.muyun.vaadin.antd.procomponents.demo.view.watermark;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.watermark.ProWatermark;

/**
 * 更多配置
 *
 * @author muyun
 */
@Route("demo/pro-watermark4")
@SuppressWarnings("java:S1199")
public class ProWatermarkView4 extends Div {

    public ProWatermarkView4() {
        ProWatermark watermark = new ProWatermark();
        watermark.setContent("示例水印");
        // 旋转角度
        watermark.setRotate(-60);
        // 字体大小
        watermark.setFontSize(42);
        // 字体颜色
        watermark.setFontColor("red");
        {
            Div div = new Div();
            div.getStyle().setHeight("900px");
            watermark.add(div);
        }
        super.add(watermark);
    }
}
