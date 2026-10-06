
package com.muyun.vaadin.antd.procomponents.table.props;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 列状态类型配置类。
 *
 * <p>
 * 用于配置 ProTable 表格列的状态，包括持久化、默认值和当前值等。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ColumnStateType {
    /** 持久化类型，'localStorage' 或 'sessionStorage' */
    String persistenceType;
    /** 持久化的 key */
    String persistenceKey;
    /** 列状态的默认值映射 */
    Map<String, ColumnsState> defaultValue;
    /** 列状态的当前值映射 */
    Map<String, ColumnsState> value;

    /**
     * 列状态配置类。
     *
     * <p>
     * 用于配置单个列的显示、固定、顺序和禁用状态。
     * </p>
     */
    @Data
    @Accessors(chain = true)
    @JsonInclude(value = JsonInclude.Include.NON_NULL)
    public static class ColumnsState {
        /** 是否显示该列 */
        Boolean show;
        /** 列的固定位置，'left' 或 'right' */
        String fixed;
        /** 列的顺序 */
        Double order;
        /** 是否禁用该列 */
        Boolean disable;

    }
}
