
package com.muyun.vaadin.antd.procomponents.table.prolist.props;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProList 分页配置。
 * <p>
 * 用于配置 ProList 的分页行为，对应 Ant Design 的 Pagination 组件属性。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/list">ProList 官方文档</a>
 * @see <a href="https://ant.design/components/pagination-cn">Pagination 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ListPaginationConfig {
    /** 默认每页条数 */
    Number defaultPageSize;
    /** CSS 类名 */
    String className;
    /** 选择器前缀 */
    String selectPrefixCls;
    /** 样式前缀 */
    String prefixCls;
    /** 当前页码 */
    Number current;
    /** 默认当前页码 */
    Number defaultCurrent;
    /** 数据总数 */
    Number total;
    /** 每页条数 */
    Number pageSize;
    /** 是否显示快速跳转 */
    Boolean showQuickJumper;
    /** 尺寸 */
    String size;
    /** 是否响应式 */
    Boolean responsive;
    /** 无障碍角色 */
    String role;
    /** 显示页码切换器的总数边界 */
    Double totalBoundaryShowSizeChanger;
    /** 是否显示每页条数切换器 */
    Boolean showSizeChanger;
    /** 每页条数选项 */
    List<Double> pageSizeOptions;
    /** 分页器位置 */
    List<String> position;

}
