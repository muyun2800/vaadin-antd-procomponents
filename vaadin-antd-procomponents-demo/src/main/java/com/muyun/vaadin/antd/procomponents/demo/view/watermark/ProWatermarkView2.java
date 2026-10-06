package com.muyun.vaadin.antd.procomponents.demo.view.watermark;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.watermark.ProWatermark;

/**
 * 多行文字水印
 *
 * @author muyun
 */
@Route("demo/pro-watermark2")
@SuppressWarnings("java:S1199")
public class ProWatermarkView2 extends Div {

    public ProWatermarkView2() {
        Div div = new Div();
        div.getStyle().setHeight("500px");

        ProWatermark watermark = new ProWatermark();
        watermark.setContent("蚂蚁集团", "多行文字");
        watermark.add(div);

        super.add(watermark);

    }
}
