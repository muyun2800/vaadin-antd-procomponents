
package com.muyun.vaadin.antd.procomponents.table.data;

import java.util.Collection;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 数据查询结果。
 * <p>
 * 封装 ProTable 数据请求的返回结果，包含当前页的记录列表和总记录数。 在 {@link FetchCallback} 的实现中返回此对象以提供表格数据。
 * </p>
 *
 * @param <T> 记录数据类型
 * @see FetchCallback
 * @see FetchParam
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class FetchResult<T> {
    /** 当前页的记录列表 */
    private Collection<T> records;
    /** 总记录数 */
    private long total;

    /**
     * 默认构造。
     */
    public FetchResult() {}

    /**
     * 构造查询结果。
     *
     * @param records 当前页的记录列表
     * @param total 总记录数
     */
    public FetchResult(Collection<T> records, long total) {
        this.records = records;
        this.total = total;
    }

}
