package com.muyun.vaadin.antd.procomponents.demo.view.watermark;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;
import com.muyun.vaadin.antd.procomponents.watermark.ProWatermark;

/**
 * 图片水印
 *
 * @author muyun
 */
@Route("demo/pro-watermark3")
@SuppressWarnings("java:S1199")
public class ProWatermarkView3 extends Div {

    public ProWatermarkView3() {
        ProWatermark watermark = new ProWatermark();
        watermark.setContent("qixian.cs");
        watermark.setHeight(36);
        watermark.setWidth(115);
        watermark.setImage("https://gw.alipayobjects.com/zos/bmw-prod/59a18171-ae17-4fc5-93a0-2645f64a3aca.svg");
        {
            Div div = new Div();
            div.getStyle().setHeight("500px");
            watermark.add(div);
        }
        super.add(watermark);
    }
}
