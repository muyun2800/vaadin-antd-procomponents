
package com.muyun.vaadin.antd.procomponents.watermark;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * ProWatermark 水印组件。
 * <p>
 * 基于 Ant Design Pro Components 的 ProWatermark，用于在页面或指定区域上添加水印， 支持文字水印和图片水印，可自定义水印样式、间距、旋转角度等属性，常用于版权保护和信息防泄漏场景。
 *
 * @see <a href="https://procomponents.ant.design/components/watermark">ProWatermark 官方文档</a>
 */
@JsModule(value = "./antd/procomponents/watermark/pro-watermark.tsx")
@Tag(value = "antd-pro-watermark")
public class ProWatermark extends BaseAntdComponent<ProWatermark> implements HasChildren<ProWatermark> {

    /** 水印内容状态键名 */
    public static final String STATE_CONTENT = "content";

    /**
     * 获取水印的宽度。
     *
     * @return 水印宽度，默认 120
     */
    public Double getWidth() {
        return this.getState("width", Double.class);
    }

    /**
     * 设置水印的宽度。
     *
     * @param width 水印宽度，默认 120
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setWidth(Number width) {
        this.setState("width", width);
        return this;
    }

    /**
     * 获取水印的高度。
     *
     * @return 水印高度，默认 64
     */
    public Double getHeight() {
        return this.getState("height", Double.class);
    }

    /**
     * 设置水印的高度。
     *
     * @param height 水印高度，默认 64
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setHeight(Number height) {
        this.setState("height", height);
        return this;
    }

    /**
     * 获取水印绘制时旋转的角度。
     *
     * @return 旋转角度，单位为 °，默认 -22
     */
    public Double getRotate() {
        return this.getState("rotate", Double.class);
    }

    /**
     * 设置水印绘制时旋转的角度。
     *
     * @param rotate 旋转角度，单位为 °，默认 -22
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setRotate(Number rotate) {
        this.setState("rotate", rotate);
        return this;
    }

    /**
     * 获取图片源地址。
     * <p>
     * 优先使用图片渲染水印，建议导出 2 倍或 3 倍图。
     *
     * @return 图片源地址
     */
    public String getImage() {
        return this.getState("image", String.class);
    }

    /**
     * 设置图片源地址。
     * <p>
     * 优先使用图片渲染水印，建议导出 2 倍或 3 倍图。
     *
     * @param image 图片源地址
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setImage(String image) {
        this.setState("image", image);
        return this;
    }

    /**
     * 获取追加的水印元素的 z-index。
     *
     * @return 水印元素的 z-index，默认 9
     */
    public Double getZIndex() {
        return this.getState("zIndex", Double.class);
    }

    /**
     * 设置追加的水印元素的 z-index。
     *
     * @param zIndex 水印元素的 z-index，默认 9
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setZIndex(Number zIndex) {
        this.setState("zIndex", zIndex);
        return this;
    }

    /**
     * 获取水印文字内容。
     *
     * @return 水印文字内容
     */
    public String getContent() {
        return this.getState(STATE_CONTENT, String.class);
    }

    /**
     * 设置水印文字内容。
     *
     * @param content 水印文字内容
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setContent(String content) {
        this.setState(STATE_CONTENT, content);
        return this;
    }

    /**
     * 设置水印文字内容（多行）。
     *
     * @param content 水印文字内容，支持多行
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setContent(String... content) {
        this.setState(STATE_CONTENT, content);
        return this;
    }

    /**
     * 获取水印文字颜色。
     *
     * @return 水印文字颜色，默认 rgba(0,0,0,.15)
     */
    public String getFontColor() {
        return this.getState("fontColor", String.class);
    }

    /**
     * 设置水印文字颜色。
     *
     * @param fontColor 水印文字颜色，默认 rgba(0,0,0,.15)
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setFontColor(String fontColor) {
        this.setState("fontColor", fontColor);
        return this;
    }

    /**
     * 获取水印文字大小。
     *
     * @return 文字大小，默认 16
     */
    public Double getFontSize() {
        return this.getState("fontSize", Double.class);
    }

    /**
     * 设置水印文字大小。
     *
     * @param fontSize 文字大小，默认 16
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setFontSize(Number fontSize) {
        this.setState("fontSize", fontSize);
        return this;
    }

    /**
     * 获取水印层的样式。
     *
     * @return 水印层的样式
     */
    public ReactStyle getMarkStyle() {
        return this.getState("markStyle", ReactStyle.class);
    }

    /**
     * 设置水印层的样式。
     *
     * @param markStyle 水印层的样式
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setMarkStyle(ReactStyle markStyle) {
        this.setState("markStyle", markStyle);
        return this;
    }

    /**
     * 获取水印层的类名。
     *
     * @return 水印层的类名
     */
    public String getMarkClassName() {
        return this.getState("markClassName", String.class);
    }

    /**
     * 设置水印层的类名。
     *
     * @param markClassName 水印层的类名
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setMarkClassName(String markClassName) {
        this.setState("markClassName", markClassName);
        return this;
    }

    /**
     * 获取水印之间的水平间距。
     *
     * @return 水平间距，默认 212
     */
    public Double getGapX() {
        return this.getState("gapX", Double.class);
    }

    /**
     * 设置水印之间的水平间距。
     *
     * @param gapX 水平间距，默认 212
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setGapX(Number gapX) {
        this.setState("gapX", gapX);
        return this;
    }

    /**
     * 获取水印之间的垂直间距。
     *
     * @return 垂直间距，默认 222
     */
    public Double getGapY() {
        return this.getState("gapY", Double.class);
    }

    /**
     * 设置水印之间的垂直间距。
     *
     * @param gapY 垂直间距，默认 222
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setGapY(Number gapY) {
        this.setState("gapY", gapY);
        return this;
    }

    /**
     * 获取水印在 canvas 画布上绘制的水平偏移量。
     *
     * @return 水平偏移量，默认 offsetLeft = gapX / 2
     */
    public Double getOffsetLeft() {
        return this.getState("offsetLeft", Double.class);
    }

    /**
     * 设置水印在 canvas 画布上绘制的水平偏移量。
     *
     * @param offsetLeft 水平偏移量，默认 offsetLeft = gapX / 2
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setOffsetLeft(Number offsetLeft) {
        this.setState("offsetLeft", offsetLeft);
        return this;
    }

    /**
     * 获取水印在 canvas 画布上绘制的垂直偏移量。
     *
     * @return 垂直偏移量，默认 offsetTop = gapY / 2
     */
    public Double getOffsetTop() {
        return this.getState("offsetTop", Double.class);
    }

    /**
     * 设置水印在 canvas 画布上绘制的垂直偏移量。
     *
     * @param offsetTop 垂直偏移量，默认 offsetTop = gapY / 2
     * @return 当前组件实例，支持链式调用
     */
    public ProWatermark setOffsetTop(Number offsetTop) {
        this.setState("offsetTop", offsetTop);
        return this;
    }
}
