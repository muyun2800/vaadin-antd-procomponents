
package com.muyun.vaadin.antd.procomponents.table.data;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 数据查询参数。
 * <p>
 * 封装 ProTable 发起数据请求时的分页、排序和筛选参数， 由框架自动构造并通过 {@link FetchCallback} 传递给服务端。
 * </p>
 *
 * @see FetchCallback
 * @see FetchResult
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class FetchParam {
    /** 当前页码 */
    private long current;
    /** 每页条数 */
    private long pageSize;
    /** 排序字段映射，key 为字段名，value 为排序方向（ascend/descend） */
    private Map<String, String> sort;
    /** 筛选条件映射 */
    private FilterMap filter;

    /**
     * 默认构造。
     */
    public FetchParam() {}

    /**
     * 构造查询参数。
     *
     * @param current 当前页码
     * @param pageSize 每页条数
     * @param filter 筛选条件映射
     * @param sort 排序字段映射
     */
    public FetchParam(long current, long pageSize, FilterMap filter, Map<String, String> sort) {
        this.current = current;
        this.pageSize = pageSize;
        this.filter = filter;
        this.sort = sort;
    }

}
