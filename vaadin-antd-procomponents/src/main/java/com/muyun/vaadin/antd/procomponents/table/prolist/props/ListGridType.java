
package com.muyun.vaadin.antd.procomponents.table.prolist.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProList 网格布局类型配置。
 * <p>
 * 用于配置 ProList 的网格布局模式，支持响应式断点设置。 对应 Ant Design 的 Grid 布局属性。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/list">ProList 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ListGridType {
    /** 栅格间隔 */
    Number gutter;
    /** 列数 */
    Number column;
    /** 屏幕 {@code < 576px} 时的列数 */
    Number xs;
    /** 屏幕 {@code >= 576px} 时的列数 */
    Number sm;
    /** 屏幕 {@code >= 768px} 时的列数 */
    Number md;
    /** 屏幕 {@code >= 992px} 时的列数 */
    Number lg;
    /** 屏幕 {@code >= 1200px} 时的列数 */
    Number xl;
    /** 屏幕 {@code >= 1600px} 时的列数 */
    Number xxl;

}
