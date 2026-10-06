
package com.muyun.vaadin.antd.procomponents.layout.props;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.vaadin.flow.component.Component;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 头像属性配置 POJO，用于配置 ProLayout 头部的用户头像。
 *
 * @see ProLayout
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class AvatarProps {

    /** 图片替代文本 */
    String alt;

    /** 响应式图片源 */
    String srcSet;

    /** 样式前缀 */
    String prefixCls;

    /** 样式类名 */
    String className;

    /** 根样式类名 */
    String rootClassName;

    /** 形状 */
    String shape;

    /** 跨域策略 */
    String crossOrigin;

    /** 间距 */
    Integer gap;

    /** 图片 URL */
    String src;

    /** 子元素 */
    String children;

    /** 图标 */
    String icon;

    /** 是否可拖拽 */
    Boolean draggable;

    /** 内联样式 */
    String style;

    /** 尺寸 */
    String size;

    /** 标题 */
    String title;

    /** 加载失败回调 */
    String onError;

    /** 自定义头像渲染回调（不参与 JSON 序列化） */
    @JsonIgnore
    AvatarRender render;

    /**
     * 头像渲染函数式接口，用于自定义头像的渲染方式。
     */
    @FunctionalInterface
    public static interface AvatarRender {
        /**
         * 渲染头像。
         *
         * @param var1 标题
         * @param var2 图片 URL
         * @param var3 尺寸
         * @return Vaadin 组件
         */
        public Component render(String var1, String var2, String var3);
    }
}
