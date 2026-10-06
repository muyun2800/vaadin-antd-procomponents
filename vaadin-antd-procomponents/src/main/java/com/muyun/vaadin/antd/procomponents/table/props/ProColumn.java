
package com.muyun.vaadin.antd.procomponents.table.props;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.procomponents.common.render.ReactRender;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.muyun.vaadin.antd.procomponents.field.ProFieldValueType;

import cn.hutool.core.lang.func.Func1;
import cn.hutool.core.lang.func.LambdaUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.RandomUtil;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 列配置类。
 *
 * <p>
 * 用于配置 ProTable 表格的列属性，包括列标题、数据索引、宽度、渲染方式、排序、搜索等功能。
 * </p>
 *
 * @param <R> 表格行数据类型
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ProColumn<R> {
    /** 列标题 */
    private String title;
    /** 列数据在数据源中的索引路径 */
    private List<String> dataIndex;
    /** 列的唯一标识 */
    private String key;
    /** 列宽度 */
    private String width;
    /** 列的 CSS 类名 */
    private String className;
    /** 列内容提示文本 */
    private String tooltip;
    /** 是否自动缩略列内容 */
    private Boolean ellipsis;
    /** 是否支持复制列内容 */
    private Boolean copyable;
    /** 值的枚举配置 */
    private Map<?, ValueEnumType> valueEnum;
    /** 值的类型 */
    private ProFieldValueType valueType;
    /** 列的顺序 */
    private Integer order;
    /** 字段属性配置脚本 */
    private String fieldProps;
    /** 表单项属性配置 */
    private Object formItemProps;
    /** 自定义渲染文本脚本 */
    private String renderText;
    /** 自定义渲染脚本 */
    private String renderScript;
    /** 单元格 ID 前缀 */
    private String cellIdPrefix;
    /** 组件渲染器 */
    @JsonIgnore
    ComponentRender<R> componentRender;
    /** React 渲染器 */
    @JsonIgnore
    ReactRender<R> reactRender;
    /** 排序脚本 */
    private String sorter;
    /** 自定义表单项渲染脚本 */
    private String renderFormItem;
    /** 搜索配置 */
    private Object search;
    /** 是否可编辑 */
    private Object editable;
    /** 搜索表单中占的列数 */
    private Integer colSize;
    /** 是否在搜索中隐藏 */
    private Boolean hideInSearch;
    /** 是否在表格中隐藏 */
    private Boolean hideInTable;
    /** 是否在表单中隐藏 */
    private Boolean hideInForm;
    /** 是否在描述中隐藏 */
    private Boolean hideInDescriptions;
    /** 是否启用筛选 */
    private Boolean filters;
    /** 是否启用筛选功能 */
    private Boolean onFilter;
    /** 数据请求脚本 */
    private String request;
    /** 初始值 */
    private String initialValue;
    /** 是否禁用 */
    private Boolean disable;

    /**
     * 设置列数据在数据源中的索引路径。
     *
     * @param dataIndex 数据索引路径列表
     * @return 当前列配置实例
     */
    public ProColumn<R> setDataIndex(List<String> dataIndex) {
        this.dataIndex = dataIndex;
        return this;
    }

    /**
     * 设置列数据在数据源中的索引路径。
     *
     * @param dataIndex 数据索引路径可变参数
     * @return 当前列配置实例
     */
    public ProColumn<R> setDataIndex(String... dataIndex) {
        List<String> list = Arrays.asList(dataIndex);
        this.dataIndex = list;
        return this;
    }

    /**
     * 使用 Lambda 表达式设置列数据索引路径。
     *
     * @param propertyGetter 属性的 getter 方法引用
     * @return 当前列配置实例
     */
    public ProColumn<R> setDataIndex(Func1<R, ?> propertyGetter) {
        String fieldName = LambdaUtil.getFieldName(propertyGetter);
        this.dataIndex = List.of(fieldName);
        return this;
    }

    /**
     * 使用集合设置值的枚举配置。
     *
     * @param optionValues 枚举值集合
     * @return 当前列配置实例
     */
    public ProColumn<R> setValueEnumWithValues(Collection<?> optionValues) {
        Map<Object, ValueEnumType> valueEnumMap = new HashMap<>();
        for (Object optionValue : optionValues) {
            valueEnumMap.put(optionValue, new ValueEnumType(optionValue.toString()));
        }
        return this.setValueEnum(valueEnumMap);
    }

    /**
     * 使用可变参数设置值的枚举配置。
     *
     * @param optionValues 枚举值可变参数
     * @return 当前列配置实例
     */
    public ProColumn<R> setValueEnumWithValues(Object... optionValues) {
        return this.setValueEnumWithValues(List.of(optionValues));
    }

    /**
     * 获取组件渲染器。
     *
     * @return 组件渲染器
     */
    public ComponentRender<R> getComponentRender() {
        return this.componentRender;
    }

    /**
     * 获取自定义渲染脚本。
     *
     * @return 自定义渲染脚本
     */
    public String getRenderScript() {
        return this.renderScript;
    }

    /**
     * 使用组件渲染器设置自定义渲染。
     *
     * @param componentRender 组件渲染器
     * @return 当前列配置实例
     */
    public ProColumn<R> setRender(ComponentRender<R> componentRender) {
        this.cellIdPrefix = "cell_" + RandomUtil.randomString(10);
        this.componentRender = componentRender;
        this.renderScript = null;
        return this;
    }

    /**
     * 使用脚本设置自定义渲染。
     *
     * @param renderScript 自定义渲染脚本
     * @return 当前列配置实例
     */
    public ProColumn<R> setRender(String renderScript) {
        this.renderScript = renderScript;
        this.componentRender = null;
        this.cellIdPrefix = null;
        return this;
    }

    /**
     * 使用 React 渲染器设置自定义渲染。
     *
     * @param reactRender React 渲染器
     * @return 当前列配置实例
     */
    public ProColumn<R> setRender(ReactRender<R> reactRender) {
        this.reactRender = reactRender;
        String script = reactRender.renderToJs();
        return this.setRender(script);
    }

    /**
     * 设置排序脚本。
     *
     * @param sorter 排序脚本
     * @return 当前列配置实例
     */
    public ProColumn<R> setSorter(String sorter) {
        this.sorter = sorter;
        return this;
    }

    /**
     * 使用 Lambda 表达式设置排序字段。
     *
     * @param propertyGetter 属性的 getter 方法引用
     * @return 当前列配置实例
     */
    public ProColumn<R> setSorter(Func1<R, ?> propertyGetter) {
        this.sorter = LambdaUtil.getFieldName(propertyGetter);
        return this;
    }

    /**
     * 设置表单项属性配置。
     *
     * @param formItemProps 表单项属性配置
     * @return 当前列配置实例
     */
    public ProColumn<R> setFormItemProps(FormItemProps formItemProps) {
        this.formItemProps = formItemProps;
        return this;
    }

    /**
     * 使用脚本设置表单项属性配置。
     *
     * @param formItemPropsScript 表单项属性配置脚本
     * @return 当前列配置实例
     */
    public ProColumn<R> setFormItemProps(String formItemPropsScript) {
        this.formItemProps = formItemPropsScript;
        return this;
    }

    /**
     * 设置是否可编辑。
     *
     * @param editable 是否可编辑
     * @return 当前列配置实例
     */
    public ProColumn<R> setEditable(Boolean editable) {
        this.editable = editable;
        return this;
    }

    /**
     * 设置搜索配置。
     *
     * @param search 是否显示搜索
     * @return 当前列配置实例
     */
    public ProColumn<R> setSearch(Boolean search) {
        this.search = search;
        return this;
    }

    /**
     * 使用脚本设置搜索配置。
     *
     * @param searchScript 搜索配置脚本
     * @return 当前列配置实例
     */
    public ProColumn<R> setSearch(String searchScript) {
        this.search = searchScript;
        return this;
    }

    /**
     * 设置范围搜索的起始和结束字段名。
     *
     * @param startFieldName 起始字段名
     * @param endFieldName 结束字段名
     * @return 当前列配置实例
     */
    public ProColumn<R> setSearch(String startFieldName, String endFieldName) {
        String template = "(value) => {\n     return {\n         {}: value[0],\n         {}: value[1],\n     };\n}\n";
        String script = CharSequenceUtil.format(template, startFieldName, endFieldName);
        return this.setSearch(script);
    }

}
