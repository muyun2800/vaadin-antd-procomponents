
package com.muyun.vaadin.antd.procomponents.table.data;

/**
 * 客户端回调接口。
 * <p>
 * 函数式接口，用于将数据传递回客户端或在客户端操作完成后接收回调数据。
 * </p>
 *
 * @param <R> 回调数据类型
 * @see com.muyun.vaadin.antd.procomponents.table.ProTable
 */
@FunctionalInterface
public interface ClientCallback<R> {
    /**
     * 执行回调。
     *
     * @param var1 回调数据
     */
    public void call(R var1);
}
