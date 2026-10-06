
package com.muyun.vaadin.antd.procomponents.table.props;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 操作类型类。
 *
 * <p>
 * 包含 ProTable 的操作状态信息，如可编辑行的 key 列表和分页信息。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ProTableActionType {
    /** 当前可编辑行的 key 列表 */
    List<Object> editableKeys;
    /** 之前的可编辑行 key 列表 */
    List<Object> preEditableKeys;
    /** 分页信息 */
    PageInfo pageInfo;

    /**
     * 分页信息类。
     *
     * <p>
     * 包含分页的相关信息，如每页条数、页码和总页数。
     * </p>
     */
    @Data
    @Accessors(chain = true)
    @JsonInclude(value = JsonInclude.Include.NON_NULL)
    public static class PageInfo {
        /** 每页条数 */
        Long pageSize;
        /** 当前页码 */
        Long pageNum;
        /** 总页数 */
        Long totalPage;

    }
}
