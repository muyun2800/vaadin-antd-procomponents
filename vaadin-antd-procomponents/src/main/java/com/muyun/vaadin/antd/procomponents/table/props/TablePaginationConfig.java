
package com.muyun.vaadin.antd.procomponents.table.props;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 分页配置类。
 *
 * <p>
 * 用于配置 ProTable 表格的分页功能，包括当前页码、每页条数、总数等属性。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class TablePaginationConfig {
    /** 分页组件的 CSS 类名 */
    String className;
    /** 选择器的前缀类名 */
    String selectPrefixCls;
    /** 分页组件的前缀类名 */
    String prefixCls;
    /** 当前页码 */
    Number current;
    /** 默认当前页码 */
    Number defaultCurrent;
    /** 默认每页条数 */
    Number defaultPageSize;
    /** 数据总数 */
    Number total;
    /** 每页条数 */
    Number pageSize;
    /** 是否显示快速跳转 */
    Boolean showQuickJumper;
    /** 分页组件的尺寸 */
    String size;
    /** 是否响应式 */
    Boolean responsive;
    /** ARIA 角色 */
    String role;
    /** 根节点的 CSS 类名 */
    String rootClassName;
    /** 总数边界显示大小切换器 */
    Number totalBoundaryShowSizeChanger;
    /** 是否显示大小切换器 */
    Boolean showSizeChanger;
    /** 每页条数选项列表 */
    List<Number> pageSizeOptions;
    /** 分页组件位置列表 */
    List<String> position;

}
