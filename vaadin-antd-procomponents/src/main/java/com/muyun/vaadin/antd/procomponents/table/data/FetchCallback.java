
package com.muyun.vaadin.antd.procomponents.table.data;

/**
 * ProTable 数据查询回调接口。
 * <p>
 * 函数式接口，用于实现 ProTable 的远程数据请求逻辑。 框架在需要加载数据时调用 {@link #fetch(FetchParam)} 方法， 传入分页、排序和筛选参数，期望返回对应的查询结果。
 * </p>
 *
 * @param <T> 记录数据类型
 * @see FetchParam
 * @see FetchResult
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@FunctionalInterface
public interface FetchCallback<T> {
    /**
     * 执行数据查询。
     *
     * @param var1 查询参数，包含分页、排序和筛选信息
     * @return 查询结果，包含记录列表和总数
     */
    public FetchResult<T> fetch(FetchParam var1);
}
