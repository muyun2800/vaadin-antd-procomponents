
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
 * 拖拽排序表格组件。
 *
 * <p>
 * 继承自 ProTable 的功能，增加了拖拽排序能力， 支持通过拖拽行来调整数据顺序。
 * </p>
 *
 * @param <R> 表格行数据类型
 * @see <a href="https://procomponents.ant.design/components/drag-sort-table">DragSortTable 官方文档</a>
 */
@JsModule(value = "./antd/procomponents/table/drag-sort-table.tsx")
@Tag(value = "antd-drag-sort-table")
public class DragSortTable<R> extends BaseAntdComponent<DragSortTable<R>> {
    /** 搜索状态名常量 */
    public static final String STATE_SEARCH = "search";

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
    public DragSortTable setRequest(String request) {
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
     * 设置表格数据。
     *
     * @param dataSource 表格数据
     * @return 当前组件实例
     */
    public DragSortTable setDataSource(Object dataSource) {
        this.setState("dataSource", dataSource);
        return this;
    }

    /**
     * 设置列配置。
     *
     * @param columns 列配置列表
     * @return 当前组件实例
     */
    public DragSortTable setColumns(List<ProColumn<R>> columns) {
        this.setState("columns", columns);
        return this;
    }

    /**
     * 设置表格标题。
     *
     * @param headerTitle 表格标题
     * @return 当前组件实例
     */
    public DragSortTable setHeaderTitle(String headerTitle) {
        this.setState("headerTitle", headerTitle);
        return this;
    }

    /**
     * 设置行唯一标识字段。
     *
     * @param rowKey 行唯一标识字段名
     * @return 当前组件实例
     */
    public DragSortTable setRowKey(String rowKey) {
        this.setState("rowKey", rowKey);
        return this;
    }

    /**
     * 获取请求参数。
     *
     * @return 请求参数
     */
    public String getParams() {
        return this.getState("params", String.class);
    }

    /**
     * 设置请求参数。
     *
     * @param params 请求参数
     * @return 当前组件实例
     */
    public DragSortTable setParams(String params) {
        this.setState("params", params);
        return this;
    }

    /**
     * 获取数据处理脚本。
     *
     * @return 数据处理脚本
     */
    public String getPostData() {
        return this.getState("postData", String.class);
    }

    /**
     * 设置数据处理脚本。
     *
     * @param postData 数据处理脚本
     * @return 当前组件实例
     */
    public DragSortTable setPostData(String postData) {
        this.setState("postData", postData);
        return this;
    }

    /**
     * 获取默认数据。
     *
     * @return 默认数据
     */
    public String getDefaultData() {
        return this.getState("defaultData", String.class);
    }

    /**
     * 设置默认数据。
     *
     * @param defaultData 默认数据
     * @return 当前组件实例
     */
    public DragSortTable setDefaultData(String defaultData) {
        this.setState("defaultData", defaultData);
        return this;
    }

    /**
     * 获取表格操作引用脚本。
     *
     * @return 表格操作引用脚本
     */
    public String getActionRef() {
        return this.getState("actionRef", String.class);
    }

    /**
     * 设置表格操作引用脚本。
     *
     * @param actionRef 表格操作引用脚本
     * @return 当前组件实例
     */
    public DragSortTable setActionRef(String actionRef) {
        this.setState("actionRef", actionRef);
        return this;
    }

    /**
     * 获取表单引用脚本。
     *
     * @return 表单引用脚本
     */
    public String getFormRef() {
        return this.getState("formRef", String.class);
    }

    /**
     * 设置表单引用脚本。
     *
     * @param formRef 表单引用脚本
     * @return 当前组件实例
     */
    public DragSortTable setFormRef(String formRef) {
        this.setState("formRef", formRef);
        return this;
    }

    /**
     * 获取工具栏渲染脚本。
     *
     * @return 工具栏渲染脚本
     */
    public String getToolBarRender() {
        return this.getState("toolBarRender", String.class);
    }

    /**
     * 设置工具栏渲染脚本。
     *
     * @param toolBarRender 工具栏渲染脚本
     * @return 当前组件实例
     */
    public DragSortTable setToolBarRender(String toolBarRender) {
        this.setState("toolBarRender", toolBarRender);
        return this;
    }

    /**
     * 获取表格 CSS 类名。
     *
     * @return 表格 CSS 类名
     */
    public String getTableClassName() {
        return this.getState("tableClassName", String.class);
    }

    /**
     * 设置表格 CSS 类名。
     *
     * @param tableClassName 表格 CSS 类名
     * @return 当前组件实例
     */
    public DragSortTable setTableClassName(String tableClassName) {
        this.setState("tableClassName", tableClassName);
        return this;
    }

    /**
     * 获取表格样式。
     *
     * @return 表格样式
     */
    public ReactStyle getTableStyle() {
        return this.getState("tableStyle", ReactStyle.class);
    }

    /**
     * 设置表格样式。
     *
     * @param tableStyle 表格样式
     * @return 当前组件实例
     */
    public DragSortTable setTableStyle(ReactStyle tableStyle) {
        this.setState("tableStyle", tableStyle);
        return this;
    }

    /**
     * 获取工具栏配置。
     *
     * @return 工具栏配置
     */
    public Boolean getOptions() {
        return this.getState("options", Boolean.class);
    }

    /**
     * 设置工具栏配置。
     *
     * @param options 工具栏配置
     * @return 当前组件实例
     */
    public DragSortTable setOptions(OptionConfig options) {
        this.setState("options", options);
        return this;
    }

    /**
     * 设置分页配置。
     *
     * @param pagination 分页配置
     * @return 当前组件实例
     */
    public DragSortTable setPagination(TablePaginationConfig pagination) {
        this.setState("pagination", pagination);
        return this;
    }

    /**
     * 设置是否显示分页。
     *
     * @param hasPagination 是否显示分页
     * @return 当前组件实例
     */
    public DragSortTable setPagination(Boolean hasPagination) {
        this.setState("pagination", hasPagination);
        return this;
    }

    /**
     * 获取搜索配置。
     *
     * @return 搜索配置
     */
    public String getSearch() {
        return this.getState(STATE_SEARCH, String.class);
    }

    /**
     * 设置搜索配置脚本。
     *
     * @param search 搜索配置脚本
     * @return 当前组件实例
     */
    public DragSortTable setSearch(String search) {
        this.setState(STATE_SEARCH, search);
        return this;
    }

    /**
     * 设置是否显示搜索栏。
     *
     * @param search 是否显示搜索栏
     * @return 当前组件实例
     */
    public DragSortTable setSearch(Boolean search) {
        this.setState(STATE_SEARCH, search);
        return this;
    }

    /**
     * 获取默认尺寸。
     *
     * @return 默认尺寸
     */
    public String getDefaultSize() {
        return this.getState("defaultSize", String.class);
    }

    /**
     * 设置默认尺寸。
     *
     * @param defaultSize 默认尺寸
     * @return 当前组件实例
     */
    public DragSortTable setDefaultSize(String defaultSize) {
        this.setState("defaultSize", defaultSize);
        return this;
    }

    /**
     * 获取日期格式化器。
     *
     * @return 日期格式化器
     */
    public Double getDateFormatter() {
        return this.getState("dateFormatter", Double.class);
    }

    /**
     * 设置日期格式化器。
     *
     * @param dateFormatter 日期格式化器
     * @return 当前组件实例
     */
    public DragSortTable setDateFormatter(String dateFormatter) {
        this.setState("dateFormatter", dateFormatter);
        return this;
    }

    /**
     * 获取搜索提交前处理脚本。
     *
     * @return 搜索提交前处理脚本
     */
    public String getBeforeSearchSubmit() {
        return this.getState("beforeSearchSubmit", String.class);
    }

    /**
     * 设置搜索提交前处理脚本。
     *
     * @param beforeSearchSubmit 搜索提交前处理脚本
     * @return 当前组件实例
     */
    public DragSortTable setBeforeSearchSubmit(String beforeSearchSubmit) {
        this.setState("beforeSearchSubmit", beforeSearchSubmit);
        return this;
    }

    /**
     * 获取表格类型。
     *
     * @return 表格类型
     */
    public String getType() {
        return this.getState("type", String.class);
    }

    /**
     * 设置表格类型。
     *
     * @param type 表格类型
     * @return 当前组件实例
     */
    public DragSortTable setType(String type) {
        this.setState("type", type);
        return this;
    }

    /**
     * 获取表单配置。
     *
     * @return 表单配置
     */
    public String getForm() {
        return this.getState("form", String.class);
    }

    /**
     * 设置表单配置。
     *
     * @param form 表单配置
     * @return 当前组件实例
     */
    public DragSortTable setForm(ProFormProps form) {
        this.setState("form", form);
        return this;
    }

    /**
     * 获取列数据为空时的提示文本。
     *
     * @return 列数据为空时的提示文本
     */
    public String getColumnEmptyText() {
        return this.getState("columnEmptyText", String.class);
    }

    /**
     * 设置列数据为空时的提示文本。
     *
     * @param columnEmptyText 列数据为空时的提示文本
     * @return 当前组件实例
     */
    public DragSortTable setColumnEmptyText(String columnEmptyText) {
        this.setState("columnEmptyText", columnEmptyText);
        return this;
    }

    /**
     * 获取表格渲染脚本。
     *
     * @return 表格渲染脚本
     */
    public String getTableRender() {
        return this.getState("tableRender", String.class);
    }

    /**
     * 设置表格渲染脚本。
     *
     * @param tableRender 表格渲染脚本
     * @return 当前组件实例
     */
    public DragSortTable setTableRender(String tableRender) {
        this.setState("tableRender", tableRender);
        return this;
    }

    /**
     * 获取工具栏配置脚本。
     *
     * @return 工具栏配置脚本
     */
    public String getToolbar() {
        return this.getState("toolbar", String.class);
    }

    /**
     * 设置工具栏配置脚本。
     *
     * @param toolbar 工具栏配置脚本
     * @return 当前组件实例
     */
    public DragSortTable setToolbar(String toolbar) {
        this.setState("toolbar", toolbar);
        return this;
    }

    /**
     * 获取表格额外渲染脚本。
     *
     * @return 表格额外渲染脚本
     */
    public String getTableExtraRender() {
        return this.getState("tableExtraRender", String.class);
    }

    /**
     * 设置表格额外渲染脚本。
     *
     * @param tableExtraRender 表格额外渲染脚本
     * @return 当前组件实例
     */
    public DragSortTable setTableExtraRender(String tableExtraRender) {
        this.setState("tableExtraRender", tableExtraRender);
        return this;
    }

    /**
     * 获取是否手动触发请求。
     *
     * @return 是否手动触发请求
     */
    public Boolean getManualRequest() {
        return this.getState("manualRequest", Boolean.class);
    }

    /**
     * 设置是否手动触发请求。
     *
     * @param manualRequest 是否手动触发请求
     * @return 当前组件实例
     */
    public DragSortTable setManualRequest(Boolean manualRequest) {
        this.setState("manualRequest", manualRequest);
        return this;
    }

    /**
     * 获取可编辑配置。
     *
     * @return 可编辑配置
     */
    public String getEditable() {
        return this.getState("editable", String.class);
    }

    /**
     * 设置可编辑配置。
     *
     * @param editable 可编辑配置
     * @return 当前组件实例
     */
    public DragSortTable setEditable(RowEditableConfig editable) {
        this.setState("editable", editable);
        return this;
    }

    /**
     * 获取是否显示边框。
     *
     * @return 是否显示边框
     */
    public Boolean getCardBordered() {
        return this.getState("cardBordered", Boolean.class);
    }

    /**
     * 设置是否显示边框。
     *
     * @param cardBordered 是否显示边框
     * @return 当前组件实例
     */
    public DragSortTable setCardBordered(Boolean cardBordered) {
        this.setState("cardBordered", cardBordered);
        return this;
    }

    /**
     * 获取是否使用幽灵模式（透明背景）。
     *
     * @return 是否使用幽灵模式
     */
    public Boolean getGhost() {
        return this.getState("ghost", Boolean.class);
    }

    /**
     * 设置是否使用幽灵模式（透明背景）。
     *
     * @param ghost 是否使用幽灵模式
     * @return 当前组件实例
     */
    public DragSortTable setGhost(Boolean ghost) {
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
    public DragSortTable setDebounceTime(Number debounceTime) {
        this.setState("debounceTime", debounceTime);
        return this;
    }

    /**
     * 获取是否在聚焦时重新验证。
     *
     * @return 是否在聚焦时重新验证
     */
    public Boolean getRevalidateOnFocus() {
        return this.getState("revalidateOnFocus", Boolean.class);
    }

    /**
     * 设置是否在聚焦时重新验证。
     *
     * @param revalidateOnFocus 是否在聚焦时重新验证
     * @return 当前组件实例
     */
    public DragSortTable setRevalidateOnFocus(Boolean revalidateOnFocus) {
        this.setState("revalidateOnFocus", revalidateOnFocus);
        return this;
    }

    /**
     * 获取列状态配置。
     *
     * @return 列状态配置
     */
    public String getColumnsState() {
        return this.getState("columnsState", String.class);
    }

    /**
     * 设置列状态配置。
     *
     * @param columnsState 列状态配置
     * @return 当前组件实例
     */
    public DragSortTable setColumnsState(ColumnStateType columnsState) {
        this.setState("columnsState", columnsState);
        return this;
    }

    /**
     * 添加数据源变更事件监听器。
     *
     * @param listener 数据源变更事件监听器
     * @return 当前组件实例
     */
    public DragSortTable addDataSourceChangeListener(ComponentEventListener<ProTableDataSourceChangeEvent> listener) {
        super.addListener(ProTableDataSourceChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加数据加载事件监听器。
     *
     * @param listener 数据加载事件监听器
     * @return 当前组件实例
     */
    public DragSortTable addLoadListener(ComponentEventListener<ProTableLoadEvent> listener) {
        super.addListener(ProTableLoadEvent.class, listener);
        return this;
    }

    /**
     * 添加加载状态变更事件监听器。
     *
     * @param listener 加载状态变更事件监听器
     * @return 当前组件实例
     */
    public DragSortTable addLoadingChangeListener(ComponentEventListener<ProTableLoadingChangeEvent> listener) {
        super.addListener(ProTableLoadingChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加请求错误事件监听器。
     *
     * @param listener 请求错误事件监听器
     * @return 当前组件实例
     */
    public DragSortTable addRequestErrorListener(ComponentEventListener<ProTableRequestErrorEvent> listener) {
        super.addListener(ProTableRequestErrorEvent.class, listener);
        return this;
    }

    /**
     * 添加表格尺寸变更事件监听器。
     *
     * @param listener 表格尺寸变更事件监听器
     * @return 当前组件实例
     */
    public DragSortTable addSizeChangeListener(ComponentEventListener<ProTableSizeChangeEvent> listener) {
        super.addListener(ProTableSizeChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加搜索提交事件监听器。
     *
     * @param listener 搜索提交事件监听器
     * @return 当前组件实例
     */
    public DragSortTable addSubmitListener(ComponentEventListener<ProTableSubmitEvent> listener) {
        super.addListener(ProTableSubmitEvent.class, listener);
        return this;
    }

    /**
     * 添加搜索重置事件监听器。
     *
     * @param listener 搜索重置事件监听器
     * @return 当前组件实例
     */
    public DragSortTable addResetListener(ComponentEventListener<ProTableResetEvent> listener) {
        super.addListener(ProTableResetEvent.class, listener);
        return this;
    }

    /**
     * 设置拖拽排序的 key 标识脚本。
     *
     * @param dragSortKey 拖拽排序的 key 标识脚本
     * @return 当前组件实例
     */
    public DragSortTable setDragSortKey(String dragSortKey) {
        this.setState("dragSortKey", dragSortKey);
        return this;
    }

    /**
     * 设置拖拽排序手柄渲染脚本。
     *
     * @param dragSortHandlerRender 拖拽排序手柄渲染脚本
     * @return 当前组件实例
     */
    public DragSortTable setDragSortHandlerRender(String dragSortHandlerRender) {
        this.setState("dragSortHandlerRender", dragSortHandlerRender);
        return this;
    }

    /**
     * 添加拖拽排序结束事件监听器。
     *
     * @param listener 拖拽排序结束事件监听器
     * @return 当前组件实例
     */
    public DragSortTable addDragSortEndListener(ComponentEventListener<DragSortTableDragSortEndEvent> listener) {
        super.addListener(DragSortTableDragSortEndEvent.class, listener);
        return this;
    }
}
