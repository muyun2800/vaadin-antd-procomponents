
package com.muyun.vaadin.antd.procomponents.table;

import java.util.List;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.procomponents.table.event.*;
import com.muyun.vaadin.antd.procomponents.table.props.*;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * 可编辑表格组件。
 *
 * <p>
 * 继承自 ProTable 的功能，增加了行内编辑、新增、删除等能力， 支持单行编辑和多行编辑模式。
 * </p>
 *
 * @param <R> 表格行数据类型
 * @see <a href="https://procomponents.ant.design/components/editable-table">EditableProTable 官方文档</a>
 */
@JsModule(value = "./antd/procomponents/table/editable-pro-table.tsx")
@Tag(value = "antd-editable-pro-table")
public class EditableProTable<R> extends BaseAntdComponent<EditableProTable<R>> {
    /**
     * 获取数据请求脚本。
     *
     * @return 数据请求脚本
     */
    public String getRequest() {
        return this.getState("request", String.class);
    }

    /**
     * 设置数据请求脚本。
     *
     * @param request 数据请求脚本
     * @return 当前组件实例
     */
    public EditableProTable setRequest(String request) {
        this.setState("request", request);
        return this;
    }

    /**
     * 获取表格数据。
     *
     * @return 表格数据
     */
    public Object getDataSource() {
        return this.getState("dataSource", String.class);
    }

    /**
     * 设置列配置。
     *
     * @param columns 列配置列表
     * @return 当前组件实例
     */
    public EditableProTable setColumns(List<ProColumn<R>> columns) {
        this.setState("columns", columns);
        return this;
    }

    /**
     * 设置表格标题。
     *
     * @param headerTitle 表格标题文本
     * @return 当前组件实例
     */
    public EditableProTable setHeaderTitle(String headerTitle) {
        this.setState("headerTitle", headerTitle);
        return this;
    }

    /**
     * 设置行唯一标识字段名。
     *
     * @param rowKey 行唯一标识字段名
     * @return 当前组件实例
     */
    public EditableProTable setRowKey(String rowKey) {
        this.setState("rowKey", rowKey);
        return this;
    }

    /**
     * 获取用于 request 查询的额外参数。
     *
     * @return 额外参数
     */
    public String getParams() {
        return this.getState("params", String.class);
    }

    /**
     * 设置用于 request 查询的额外参数。
     *
     * @param params 额外参数
     * @return 当前组件实例
     */
    public EditableProTable setParams(String params) {
        this.setState("params", params);
        return this;
    }

    /**
     * 获取对通过 request 获取的数据进行处理的脚本。
     *
     * @return 数据处理脚本
     */
    public String getPostData() {
        return this.getState("postData", String.class);
    }

    /**
     * 设置对通过 request 获取的数据进行处理的脚本。
     *
     * @param postData 数据处理脚本
     * @return 当前组件实例
     */
    public EditableProTable setPostData(String postData) {
        this.setState("postData", postData);
        return this;
    }

    /**
     * 获取默认的数据。
     *
     * @return 默认数据
     */
    public String getDefaultData() {
        return this.getState("defaultData", String.class);
    }

    /**
     * 设置默认的数据。
     *
     * @param defaultData 默认数据
     * @return 当前组件实例
     */
    public EditableProTable setDefaultData(String defaultData) {
        this.setState("defaultData", defaultData);
        return this;
    }

    /**
     * 获取 Table action 的引用。
     *
     * @return action 引用
     */
    public String getActionRef() {
        return this.getState("actionRef", String.class);
    }

    /**
     * 设置 Table action 的引用。
     *
     * @param actionRef action 引用
     * @return 当前组件实例
     */
    public EditableProTable setActionRef(String actionRef) {
        this.setState("actionRef", actionRef);
        return this;
    }

    /**
     * 获取查询表单的 form 实例。
     *
     * @return form 实例引用
     */
    public String getFormRef() {
        return this.getState("formRef", String.class);
    }

    /**
     * 设置查询表单的 form 实例。
     *
     * @param formRef form 实例引用
     * @return 当前组件实例
     */
    public EditableProTable setFormRef(String formRef) {
        this.setState("formRef", formRef);
        return this;
    }

    /**
     * 获取渲染工具栏的脚本。
     *
     * @return 工具栏渲染脚本
     */
    public String getToolBarRender() {
        return this.getState("toolBarRender", String.class);
    }

    /**
     * 设置渲染工具栏的脚本。
     *
     * @param toolBarRender 工具栏渲染脚本
     * @return 当前组件实例
     */
    public EditableProTable setToolBarRender(String toolBarRender) {
        this.setState("toolBarRender", toolBarRender);
        return this;
    }

    /**
     * 获取封装的 table 的 className。
     *
     * @return table 的 className
     */
    public String getTableClassName() {
        return this.getState("tableClassName", String.class);
    }

    /**
     * 设置封装的 table 的 className。
     *
     * @param tableClassName table 的 className
     * @return 当前组件实例
     */
    public EditableProTable setTableClassName(String tableClassName) {
        this.setState("tableClassName", tableClassName);
        return this;
    }

    /**
     * 获取封装的 table 的 style。
     *
     * @return table 的样式
     */
    public ReactStyle getTableStyle() {
        return this.getState("tableStyle", ReactStyle.class);
    }

    /**
     * 设置封装的 table 的 style。
     *
     * @param tableStyle table 的样式
     * @return 当前组件实例
     */
    public EditableProTable setTableStyle(ReactStyle tableStyle) {
        this.setState("tableStyle", tableStyle);
        return this;
    }

    /**
     * 获取 table 工具栏配置。
     *
     * @return 工具栏配置
     */
    public Boolean getOptions() {
        return this.getState("options", Boolean.class);
    }

    /**
     * 设置 table 工具栏配置。
     *
     * @param options 工具栏配置
     * @return 当前组件实例
     */
    public EditableProTable setOptions(OptionConfig options) {
        this.setState("options", options);
        return this;
    }

    /**
     * 设置分页配置。
     *
     * @param pagination 分页配置
     * @return 当前组件实例
     */
    public EditableProTable setPagination(TablePaginationConfig pagination) {
        this.setState("pagination", pagination);
        return this;
    }

    /**
     * 获取是否显示搜索表单。
     *
     * @return 是否显示搜索表单
     */
    public String getSearch() {
        return this.getState("search", String.class);
    }

    /**
     * 设置是否显示搜索表单。
     *
     * @param search 是否显示搜索表单
     * @return 当前组件实例
     */
    public EditableProTable setSearch(String search) {
        this.setState("search", search);
        return this;
    }

    /**
     * 获取默认的 size。
     *
     * @return 默认的 size
     */
    public String getDefaultSize() {
        return this.getState("defaultSize", String.class);
    }

    /**
     * 设置默认的 size。
     *
     * @param defaultSize 默认的 size
     * @return 当前组件实例
     */
    public EditableProTable setDefaultSize(String defaultSize) {
        this.setState("defaultSize", defaultSize);
        return this;
    }

    /**
     * 获取转化 moment 格式数据为特定类型的配置。
     *
     * @return 日期格式化配置
     */
    public Double getDateFormatter() {
        return this.getState("dateFormatter", Double.class);
    }

    /**
     * 设置转化 moment 格式数据为特定类型的配置。
     *
     * @param dateFormatter 日期格式化配置
     * @return 当前组件实例
     */
    public EditableProTable setDateFormatter(String dateFormatter) {
        this.setState("dateFormatter", dateFormatter);
        return this;
    }

    /**
     * 获取搜索之前的修改脚本。
     *
     * @return 搜索前修改脚本
     */
    public String getBeforeSearchSubmit() {
        return this.getState("beforeSearchSubmit", String.class);
    }

    /**
     * 设置搜索之前进行一些修改的脚本。
     *
     * @param beforeSearchSubmit 搜索前修改脚本
     * @return 当前组件实例
     */
    public EditableProTable setBeforeSearchSubmit(String beforeSearchSubmit) {
        this.setState("beforeSearchSubmit", beforeSearchSubmit);
        return this;
    }

    /**
     * 获取 pro-table 类型。
     *
     * @return pro-table 类型
     */
    public String getType() {
        return this.getState("type", String.class);
    }

    /**
     * 设置 pro-table 类型。
     *
     * @param type pro-table 类型
     * @return 当前组件实例
     */
    public EditableProTable setType(String type) {
        this.setState("type", type);
        return this;
    }

    /**
     * 获取 antd form 的配置。
     *
     * @return form 配置
     */
    public String getForm() {
        return this.getState("form", String.class);
    }

    /**
     * 设置 antd form 的配置。
     *
     * @param form form 配置
     * @return 当前组件实例
     */
    public EditableProTable setForm(ProFormProps form) {
        this.setState("form", form);
        return this;
    }

    /**
     * 获取空值时的显示文本。
     *
     * @return 空值时的显示文本
     */
    public String getColumnEmptyText() {
        return this.getState("columnEmptyText", String.class);
    }

    /**
     * 设置空值时的显示文本。
     *
     * @param columnEmptyText 空值时的显示文本
     * @return 当前组件实例
     */
    public EditableProTable setColumnEmptyText(String columnEmptyText) {
        this.setState("columnEmptyText", columnEmptyText);
        return this;
    }

    /**
     * 获取自定义渲染表格的脚本。
     *
     * @return 表格渲染脚本
     */
    public String getTableRender() {
        return this.getState("tableRender", String.class);
    }

    /**
     * 设置自定义渲染表格的脚本。
     *
     * @param tableRender 表格渲染脚本
     * @return 当前组件实例
     */
    public EditableProTable setTableRender(String tableRender) {
        this.setState("tableRender", tableRender);
        return this;
    }

    /**
     * 获取透传 ListToolBar 的配置。
     *
     * @return 工具栏配置
     */
    public String getToolbar() {
        return this.getState("toolbar", String.class);
    }

    /**
     * 设置透传 ListToolBar 的配置。
     *
     * @param toolbar 工具栏配置
     * @return 当前组件实例
     */
    public EditableProTable setToolbar(String toolbar) {
        this.setState("toolbar", toolbar);
        return this;
    }

    /**
     * 获取自定义表格的主体渲染脚本。
     *
     * @return 表格主体渲染脚本
     */
    public String getTableExtraRender() {
        return this.getState("tableExtraRender", String.class);
    }

    /**
     * 设置自定义表格的主体渲染脚本。
     *
     * @param tableExtraRender 表格主体渲染脚本
     * @return 当前组件实例
     */
    public EditableProTable setTableExtraRender(String tableExtraRender) {
        this.setState("tableExtraRender", tableExtraRender);
        return this;
    }

    /**
     * 获取是否需要手动触发首次请求。
     *
     * @return 是否手动触发首次请求
     */
    public Boolean getManualRequest() {
        return this.getState("manualRequest", Boolean.class);
    }

    /**
     * 设置是否需要手动触发首次请求。
     *
     * @param manualRequest 是否手动触发首次请求
     * @return 当前组件实例
     */
    public EditableProTable setManualRequest(Boolean manualRequest) {
        this.setState("manualRequest", manualRequest);
        return this;
    }

    /**
     * 获取可编辑表格的相关配置。
     *
     * @return 可编辑表格配置
     */
    public String getEditable() {
        return this.getState("editable", String.class);
    }

    /**
     * 设置可编辑表格的相关配置。
     *
     * @param editable 可编辑表格配置
     * @return 当前组件实例
     */
    public EditableProTable setEditable(RowEditableConfig editable) {
        this.setState("editable", editable);
        return this;
    }

    /**
     * 获取 Table 和 Search 外围 Card 组件的边框设置。
     *
     * @return 是否显示边框
     */
    public Boolean getCardBordered() {
        return this.getState("cardBordered", Boolean.class);
    }

    /**
     * 设置 Table 和 Search 外围 Card 组件的边框。
     *
     * @param cardBordered 是否显示边框
     * @return 当前组件实例
     */
    public EditableProTable setCardBordered(Boolean cardBordered) {
        this.setState("cardBordered", cardBordered);
        return this;
    }

    /**
     * 获取幽灵模式设置。
     *
     * @return 是否为幽灵模式
     */
    public Boolean getGhost() {
        return this.getState("ghost", Boolean.class);
    }

    /**
     * 设置幽灵模式。
     *
     * @param ghost 是否为幽灵模式
     * @return 当前组件实例
     */
    public EditableProTable setGhost(Boolean ghost) {
        this.setState("ghost", ghost);
        return this;
    }

    /**
     * 获取防抖时间。
     *
     * @return 防抖时间（毫秒）
     */
    public Double getDebounceTime() {
        return this.getState("debounceTime", Double.class);
    }

    /**
     * 设置防抖时间。
     *
     * @param debounceTime 防抖时间（毫秒）
     * @return 当前组件实例
     */
    public EditableProTable setDebounceTime(Number debounceTime) {
        this.setState("debounceTime", debounceTime);
        return this;
    }

    /**
     * 获取窗口聚焦时是否自动重新请求。
     *
     * @return 是否自动重新请求
     */
    public Boolean getRevalidateOnFocus() {
        return this.getState("revalidateOnFocus", Boolean.class);
    }

    /**
     * 设置窗口聚焦时是否自动重新请求。
     *
     * @param revalidateOnFocus 是否自动重新请求
     * @return 当前组件实例
     */
    public EditableProTable setRevalidateOnFocus(Boolean revalidateOnFocus) {
        this.setState("revalidateOnFocus", revalidateOnFocus);
        return this;
    }

    /**
     * 获取受控的列状态配置。
     *
     * @return 列状态配置
     */
    public String getColumnsState() {
        return this.getState("columnsState", String.class);
    }

    /**
     * 设置受控的列状态。
     *
     * @param columnsState 列状态配置
     * @return 当前组件实例
     */
    public EditableProTable setColumnsState(ColumnStateType columnsState) {
        this.setState("columnsState", columnsState);
        return this;
    }

    /**
     * 添加数据源变化监听器。
     *
     * @param listener 数据源变化事件监听器
     * @return 当前组件实例
     */
    public EditableProTable
        addDataSourceChangeListener(ComponentEventListener<ProTableDataSourceChangeEvent> listener) {
        super.addListener(ProTableDataSourceChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加数据加载完成事件监听器。
     *
     * @param listener 加载完成事件监听器
     * @return 当前组件实例
     */
    public EditableProTable addLoadListener(ComponentEventListener<ProTableLoadEvent> listener) {
        super.addListener(ProTableLoadEvent.class, listener);
        return this;
    }

    /**
     * 添加 loading 状态变化事件监听器。
     *
     * @param listener loading 状态变化事件监听器
     * @return 当前组件实例
     */
    public EditableProTable addLoadingChangeListener(ComponentEventListener<ProTableLoadingChangeEvent> listener) {
        super.addListener(ProTableLoadingChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加数据加载失败事件监听器。
     *
     * @param listener 请求错误事件监听器
     * @return 当前组件实例
     */
    public EditableProTable addRequestErrorListener(ComponentEventListener<ProTableRequestErrorEvent> listener) {
        super.addListener(ProTableRequestErrorEvent.class, listener);
        return this;
    }

    /**
     * 添加 table 尺寸变化事件监听器。
     *
     * @param listener 尺寸变化事件监听器
     * @return 当前组件实例
     */
    public EditableProTable addSizeChangeListener(ComponentEventListener<ProTableSizeChangeEvent> listener) {
        super.addListener(ProTableSizeChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加提交表单事件监听器。
     *
     * @param listener 提交事件监听器
     * @return 当前组件实例
     */
    public EditableProTable addSubmitListener(ComponentEventListener<ProTableSubmitEvent> listener) {
        super.addListener(ProTableSubmitEvent.class, listener);
        return this;
    }

    /**
     * 添加重置表单事件监听器。
     *
     * @param listener 重置事件监听器
     * @return 当前组件实例
     */
    public EditableProTable addResetListener(ComponentEventListener<ProTableResetEvent> listener) {
        super.addListener(ProTableResetEvent.class, listener);
        return this;
    }

    /**
     * 设置最大可编辑行数。
     *
     * @param maxLength 最大行数
     * @return 当前组件实例
     */
    public EditableProTable setMaxLength(Number maxLength) {
        this.setState("maxLength", maxLength);
        return this;
    }

    /**
     * 设置新建行按钮的配置。
     *
     * @param recordCreatorProps 新建行配置
     * @return 当前组件实例
     */
    public EditableProTable setRecordCreatorProps(RecordCreatorProps recordCreatorProps) {
        this.setState("recordCreatorProps", recordCreatorProps);
        return this;
    }

    /**
     * 设置是否显示新建行按钮。
     *
     * @param hasRecordCreator 是否显示新建行按钮
     * @return 当前组件实例
     */
    public EditableProTable setRecordCreatorProps(Boolean hasRecordCreator) {
        this.setState("recordCreatorProps", hasRecordCreator);
        return this;
    }

    /**
     * 设置表格滚动配置。
     *
     * @param scroll 滚动配置
     * @return 当前组件实例
     */
    public EditableProTable setScroll(ScrollProps scroll) {
        this.setState("scroll", scroll);
        return this;
    }

    /**
     * 设置表格加载状态。
     *
     * @param loading 是否加载中
     * @return 当前组件实例
     */
    public EditableProTable setLoading(Boolean loading) {
        this.setState("loading", loading);
        return this;
    }

    /**
     * 设置表格的值。
     *
     * @param value 表格数据值
     * @return 当前组件实例
     */
    public EditableProTable setValue(Object value) {
        this.setState("value", value);
        return this;
    }
}
