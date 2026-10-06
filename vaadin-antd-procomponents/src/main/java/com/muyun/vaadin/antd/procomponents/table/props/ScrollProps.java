
package com.muyun.vaadin.antd.procomponents.table.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 滚动配置类。
 *
 * <p>
 * 用于配置 ProTable 表格的滚动功能，支持设置横向和纵向滚动。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ScrollProps {
    /** 横向滚动配置，可以是字符串（如 '100%'）、数字或布尔值 */
    Object x;
    /** 纵向滚动配置，可以是字符串（如 '100%'）或数字 */
    Object y;

    /**
     * 使用字符串设置横向滚动配置。
     *
     * @param x 横向滚动配置字符串
     * @return 当前滚动配置实例
     */
    public ScrollProps setX(String x) {
        this.x = x;
        return this;
    }

    /**
     * 使用数字设置横向滚动配置。
     *
     * @param x 横向滚动配置数字
     * @return 当前滚动配置实例
     */
    public ScrollProps setX(Number x) {
        this.x = x;
        return this;
    }

    /**
     * 使用布尔值设置横向滚动配置。
     *
     * @param x 横向滚动配置布尔值
     * @return 当前滚动配置实例
     */
    public ScrollProps setX(Boolean x) {
        this.x = x;
        return this;
    }

    /**
     * 使用字符串设置纵向滚动配置。
     *
     * @param y 纵向滚动配置字符串
     * @return 当前滚动配置实例
     */
    public ScrollProps setY(String y) {
        this.y = y;
        return this;
    }

    /**
     * 使用数字设置纵向滚动配置。
     *
     * @param y 纵向滚动配置数字
     * @return 当前滚动配置实例
     */
    public ScrollProps setY(Number y) {
        this.y = y;
        return this;
    }

    /**
     * 默认构造函数。
     */
    public ScrollProps() {}

    /**
     * 使用横向滚动配置构造。
     *
     * @param x 横向滚动配置
     */
    public ScrollProps(Object x) {
        this.x = x;
    }

    /**
     * 使用横向和纵向滚动配置构造。
     *
     * @param x 横向滚动配置
     * @param y 纵向滚动配置
     */
    public ScrollProps(Object x, Object y) {
        this.x = x;
        this.y = y;
    }

}
