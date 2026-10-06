
package com.muyun.vaadin.antd.procomponents.table.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 工具栏配置类。
 *
 * <p>
 * 用于配置 ProTable 表格工具栏的功能选项，包括密度设置和列设置等。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class OptionConfig {
    /** 是否显示密度设置 */
    Boolean density;
    /** 列设置配置 */
    SettingOptionType setting;

    /**
     * 列设置选项类型。
     *
     * <p>
     * 用于配置表格列的显示/隐藏、固定、排序等功能。
     * </p>
     */
    @Data
    @Accessors(chain = true)
    @JsonInclude(value = JsonInclude.Include.NON_NULL)
    public static class SettingOptionType {
        /** 是否支持拖拽排序 */
        Boolean draggable;
        /** 是否支持勾选 */
        Boolean checkable;
        /** 是否显示列表项选项 */
        Boolean showListItemOption;
        /** 是否显示选中后的重置按钮 */
        Boolean checkedReset;
        /** 列表高度 */
        Number listsHeight;

    }
}
