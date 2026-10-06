
package com.muyun.vaadin.antd.procomponents.table.props;

import com.vaadin.flow.component.Component;

/**
 * 组件渲染函数式接口。
 *
 * <p>
 * 用于自定义 ProTable 表格单元格的渲染方式，通过 Java 组件来渲染单元格内容。
 * </p>
 *
 * @param <R> 表格行数据类型
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@FunctionalInterface
public interface ComponentRender<R> {
    /**
     * 渲染组件。
     *
     * @param var1 行数据
     * @return 渲染的 Vaadin 组件
     */
    public Component render(R var1);
}
