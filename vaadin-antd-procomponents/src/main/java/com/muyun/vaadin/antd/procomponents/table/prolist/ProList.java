
package com.muyun.vaadin.antd.procomponents.table.prolist;

import java.util.List;

import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.procomponents.table.event.*;
import com.muyun.vaadin.antd.procomponents.table.prolist.props.CheckCardProps;
import com.muyun.vaadin.antd.procomponents.table.prolist.props.ListGridType;
import com.muyun.vaadin.antd.procomponents.table.prolist.props.ListPaginationConfig;
import com.muyun.vaadin.antd.procomponents.table.prolist.props.ProListMetas;
import com.muyun.vaadin.antd.procomponents.table.props.*;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.react.ReactAdapterComponent;

/**
 * ProList - 高级列表组件。
 * <p>
 * 基于 Ant Design Pro 的 ProList 组件封装的 Vaadin 服务端组件。 ProList 在 List 基础上提供了数据驱动、搜索表单、分页、工具栏等增强功能， 适用于需要快速搭建列表页面的场景。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/list">ProList 官方文档</a>
 */
@JsModule(value = "./antd/procomponents/table/pro-list.tsx")
@Tag(value = "antd-pro-list")
public class ProList extends ReactAdapterComponent {
    /**
     * 获取请求配置。
     *
     * @return 请求配置 JSON 字符串
     */
    public String getRequest() {
        return this.getState("request", String.class);
    }

    /**
     * 设置请求配置。
     *
     * @param request 请求配置 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setRequest(String request) {
        this.setState("request", request);
        return this;
    }

    /**
     * 获取数据源。
     *
     * @return 数据源对象
     */
    public Object getDataSource() {
        return this.getState("dataSource", String.class);
    }

    /**
     * 设置数据源。
     *
     * @param dataSource 数据源对象
     * @return 当前实例，支持链式调用
     */
    public ProList setDataSource(Object dataSource) {
        this.setState("dataSource", dataSource);
        return this;
    }

    /**
     * 设置列配置。
     *
     * @param columns 列配置列表
     * @return 当前实例，支持链式调用
     */
    public ProList setColumns(List<ProColumn<Object>> columns) {
        this.setState("columns", columns);
        return this;
    }

    /**
     * 设置头部标题。
     *
     * @param headerTitle 头部标题文本
     * @return 当前实例，支持链式调用
     */
    public ProList setHeaderTitle(String headerTitle) {
        this.setState("headerTitle", headerTitle);
        return this;
    }

    /**
     * 设置行唯一标识字段名。
     *
     * @param rowKey 行唯一标识字段名
     * @return 当前实例，支持链式调用
     */
    public ProList setRowKey(String rowKey) {
        this.setState("rowKey", rowKey);
        return this;
    }

    /**
     * 获取附加参数。
     *
     * @return 附加参数 JSON 字符串
     */
    public String getParams() {
        return this.getState("params", String.class);
    }

    /**
     * 设置附加参数（会在请求时传递给服务端）。
     *
     * @param params 附加参数 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setParams(String params) {
        this.setState("params", params);
        return this;
    }

    /**
     * 获取 postData 配置。
     *
     * @return postData 配置 JSON 字符串
     */
    public String getPostData() {
        return this.getState("postData", String.class);
    }

    /**
     * 设置 postData，用于在请求后对返回数据进行二次处理。
     *
     * @param postData postData 配置 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setPostData(String postData) {
        this.setState("postData", postData);
        return this;
    }

    /**
     * 获取默认数据。
     *
     * @return 默认数据 JSON 字符串
     */
    public String getDefaultData() {
        return this.getState("defaultData", String.class);
    }

    /**
     * 设置默认数据。
     *
     * @param defaultData 默认数据 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setDefaultData(String defaultData) {
        this.setState("defaultData", defaultData);
        return this;
    }

    /**
     * 获取操作引用配置。
     *
     * @return 操作引用 JSON 字符串
     */
    public String getActionRef() {
        return this.getState("actionRef", String.class);
    }

    /**
     * 设置操作引用，用于手动触发刷新等操作。
     *
     * @param actionRef 操作引用 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setActionRef(String actionRef) {
        this.setState("actionRef", actionRef);
        return this;
    }

    /**
     * 获取表单引用配置。
     *
     * @return 表单引用 JSON 字符串
     */
    public String getFormRef() {
        return this.getState("formRef", String.class);
    }

    /**
     * 设置表单引用。
     *
     * @param formRef 表单引用 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setFormRef(String formRef) {
        this.setState("formRef", formRef);
        return this;
    }

    /**
     * 获取工具栏渲染配置。
     *
     * @return 工具栏渲染 JSON 字符串
     */
    public String getToolBarRender() {
        return this.getState("toolBarRender", String.class);
    }

    /**
     * 设置工具栏渲染配置。
     *
     * @param toolBarRender 工具栏渲染 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setToolBarRender(String toolBarRender) {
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
     * @return 当前实例，支持链式调用
     */
    public ProList setTableClassName(String tableClassName) {
        this.setState("tableClassName", tableClassName);
        return this;
    }

    /**
     * 获取表格内联样式。
     *
     * @return 表格内联样式对象
     */
    public ReactStyle getTableStyle() {
        return this.getState("tableStyle", ReactStyle.class);
    }

    /**
     * 设置表格内联样式。
     *
     * @param tableStyle 表格内联样式对象
     * @return 当前实例，支持链式调用
     */
    public ProList setTableStyle(ReactStyle tableStyle) {
        this.setState("tableStyle", tableStyle);
        return this;
    }

    /**
     * 获取工具栏操作区配置。
     *
     * @return 是否显示操作区
     */
    public Boolean getOptions() {
        return this.getState("options", Boolean.class);
    }

    /**
     * 设置工具栏操作区配置（如密度、列设置、全屏等）。
     *
     * @param options 操作区配置对象
     * @return 当前实例，支持链式调用
     */
    public ProList setOptions(OptionConfig options) {
        this.setState("options", options);
        return this;
    }

    /**
     * 设置分页配置。
     *
     * @param pagination 分页配置对象
     * @return 当前实例，支持链式调用
     */
    public ProList setPagination(ListPaginationConfig pagination) {
        this.setState("pagination", pagination);
        return this;
    }

    /**
     * 获取搜索配置。
     *
     * @return 搜索配置 JSON 字符串
     */
    public String getSearch() {
        return this.getState("search", String.class);
    }

    /**
     * 设置搜索配置（可配置搜索表单的显示与行为）。
     *
     * @param search 搜索配置 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setSearch(String search) {
        this.setState("search", search);
        return this;
    }

    /**
     * 获取默认尺寸。
     *
     * @return 默认尺寸值
     */
    public String getDefaultSize() {
        return this.getState("defaultSize", String.class);
    }

    /**
     * 设置默认尺寸。
     *
     * @param defaultSize 默认尺寸值（如 small、middle、default）
     * @return 当前实例，支持链式调用
     */
    public ProList setDefaultSize(String defaultSize) {
        this.setState("defaultSize", defaultSize);
        return this;
    }

    /**
     * 获取日期格式化配置。
     *
     * @return 日期格式化配置值
     */
    public Double getDateFormatter() {
        return this.getState("dateFormatter", Double.class);
    }

    /**
     * 设置日期格式化方式。
     *
     * @param dateFormatter 日期格式化方式
     * @return 当前实例，支持链式调用
     */
    public ProList setDateFormatter(String dateFormatter) {
        this.setState("dateFormatter", dateFormatter);
        return this;
    }

    /**
     * 获取搜索提交前的数据处理配置。
     *
     * @return 提交前处理 JSON 字符串
     */
    public String getBeforeSearchSubmit() {
        return this.getState("beforeSearchSubmit", String.class);
    }

    /**
     * 设置搜索提交前的数据处理函数，可用于修改搜索参数。
     *
     * @param beforeSearchSubmit 提交前处理 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setBeforeSearchSubmit(String beforeSearchSubmit) {
        this.setState("beforeSearchSubmit", beforeSearchSubmit);
        return this;
    }

    /**
     * 获取列表类型。
     *
     * @return 列表类型值
     */
    public String getType() {
        return this.getState("type", String.class);
    }

    /**
     * 设置列表类型（如 simple、card 等）。
     *
     * @param type 列表类型值
     * @return 当前实例，支持链式调用
     */
    public ProList setType(String type) {
        this.setState("type", type);
        return this;
    }

    /**
     * 获取表单配置。
     *
     * @return 表单配置 JSON 字符串
     */
    public String getForm() {
        return this.getState("form", String.class);
    }

    /**
     * 设置搜索表单的配置属性。
     *
     * @param form 表单配置属性对象
     * @return 当前实例，支持链式调用
     */
    public ProList setForm(ProFormProps form) {
        this.setState("form", form);
        return this;
    }

    /**
     * 获取列空值时显示的文本。
     *
     * @return 空值显示文本
     */
    public String getColumnEmptyText() {
        return this.getState("columnEmptyText", String.class);
    }

    /**
     * 设置列数据为空时显示的默认文本。
     *
     * @param columnEmptyText 空值显示文本
     * @return 当前实例，支持链式调用
     */
    public ProList setColumnEmptyText(String columnEmptyText) {
        this.setState("columnEmptyText", columnEmptyText);
        return this;
    }

    /**
     * 获取表格渲染配置。
     *
     * @return 表格渲染 JSON 字符串
     */
    public String getTableRender() {
        return this.getState("tableRender", String.class);
    }

    /**
     * 设置自定义表格渲染。
     *
     * @param tableRender 表格渲染 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setTableRender(String tableRender) {
        this.setState("tableRender", tableRender);
        return this;
    }

    /**
     * 获取工具栏配置。
     *
     * @return 工具栏配置 JSON 字符串
     */
    public String getToolbar() {
        return this.getState("toolbar", String.class);
    }

    /**
     * 设置工具栏配置。
     *
     * @param toolbar 工具栏配置 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setToolbar(String toolbar) {
        this.setState("toolbar", toolbar);
        return this;
    }

    /**
     * 获取表格额外渲染配置。
     *
     * @return 额外渲染 JSON 字符串
     */
    public String getTableExtraRender() {
        return this.getState("tableExtraRender", String.class);
    }

    /**
     * 设置表格额外渲染内容（在表格上方显示）。
     *
     * @param tableExtraRender 额外渲染 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setTableExtraRender(String tableExtraRender) {
        this.setState("tableExtraRender", tableExtraRender);
        return this;
    }

    /**
     * 获取是否手动触发请求。
     *
     * @return 是否手动请求
     */
    public Boolean getManualRequest() {
        return this.getState("manualRequest", Boolean.class);
    }

    /**
     * 设置是否手动触发请求（设为 true 时不会自动发起首次请求）。
     *
     * @param manualRequest 是否手动请求
     * @return 当前实例，支持链式调用
     */
    public ProList setManualRequest(Boolean manualRequest) {
        this.setState("manualRequest", manualRequest);
        return this;
    }

    /**
     * 获取行编辑配置。
     *
     * @return 行编辑配置 JSON 字符串
     */
    public String getEditable() {
        return this.getState("editable", String.class);
    }

    /**
     * 设置行编辑配置。
     *
     * @param editable 行编辑配置对象
     * @return 当前实例，支持链式调用
     */
    public ProList setEditable(RowEditableConfig editable) {
        this.setState("editable", editable);
        return this;
    }

    /**
     * 获取是否显示卡片边框。
     *
     * @return 是否显示卡片边框
     */
    public Boolean getCardBordered() {
        return this.getState("cardBordered", Boolean.class);
    }

    /**
     * 设置是否显示卡片边框。
     *
     * @param cardBordered 是否显示卡片边框
     * @return 当前实例，支持链式调用
     */
    public ProList setCardBordered(Boolean cardBordered) {
        this.setState("cardBordered", cardBordered);
        return this;
    }

    /**
     * 获取是否使用幽灵模式（透明背景）。
     *
     * @return 是否幽灵模式
     */
    public Boolean getGhost() {
        return this.getState("ghost", Boolean.class);
    }

    /**
     * 设置是否使用幽灵模式（透明背景）。
     *
     * @param ghost 是否幽灵模式
     * @return 当前实例，支持链式调用
     */
    public ProList setGhost(Boolean ghost) {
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
     * 设置搜索表单的防抖时间（毫秒），避免频繁触发请求。
     *
     * @param debounceTime 防抖时间（毫秒）
     * @return 当前实例，支持链式调用
     */
    public ProList setDebounceTime(Number debounceTime) {
        this.setState("debounceTime", debounceTime);
        return this;
    }

    /**
     * 获取聚焦时是否重新校验。
     *
     * @return 是否聚焦时重新校验
     */
    public Boolean getRevalidateOnFocus() {
        return this.getState("revalidateOnFocus", Boolean.class);
    }

    /**
     * 设置聚焦时是否重新校验数据。
     *
     * @param revalidateOnFocus 是否聚焦时重新校验
     * @return 当前实例，支持链式调用
     */
    public ProList setRevalidateOnFocus(Boolean revalidateOnFocus) {
        this.setState("revalidateOnFocus", revalidateOnFocus);
        return this;
    }

    /**
     * 获取列状态配置。
     *
     * @return 列状态配置 JSON 字符串
     */
    public String getColumnsState() {
        return this.getState("columnsState", String.class);
    }

    /**
     * 设置列状态配置（控制列的显示/隐藏、固定、排序等）。
     *
     * @param columnsState 列状态配置对象
     * @return 当前实例，支持链式调用
     */
    public ProList setColumnsState(ColumnStateType columnsState) {
        this.setState("columnsState", columnsState);
        return this;
    }

    /**
     * 添加数据源变更事件监听器。
     *
     * @param listener 事件监听器
     * @return 当前实例，支持链式调用
     */
    public ProList addDataSourceChangeListener(ComponentEventListener<ProTableDataSourceChangeEvent> listener) {
        super.addListener(ProTableDataSourceChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加数据加载完成事件监听器。
     *
     * @param listener 事件监听器
     * @return 当前实例，支持链式调用
     */
    public ProList addLoadListener(ComponentEventListener<ProTableLoadEvent> listener) {
        super.addListener(ProTableLoadEvent.class, listener);
        return this;
    }

    /**
     * 添加加载状态变更事件监听器。
     *
     * @param listener 事件监听器
     * @return 当前实例，支持链式调用
     */
    public ProList addLoadingChangeListener(ComponentEventListener<ProTableLoadingChangeEvent> listener) {
        super.addListener(ProTableLoadingChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加请求错误事件监听器。
     *
     * @param listener 事件监听器
     * @return 当前实例，支持链式调用
     */
    public ProList addRequestErrorListener(ComponentEventListener<ProTableRequestErrorEvent> listener) {
        super.addListener(ProTableRequestErrorEvent.class, listener);
        return this;
    }

    /**
     * 添加表格尺寸变更事件监听器。
     *
     * @param listener 事件监听器
     * @return 当前实例，支持链式调用
     */
    public ProList addSizeChangeListener(ComponentEventListener<ProTableSizeChangeEvent> listener) {
        super.addListener(ProTableSizeChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加搜索表单提交事件监听器。
     *
     * @param listener 事件监听器
     * @return 当前实例，支持链式调用
     */
    public ProList addSubmitListener(ComponentEventListener<ProTableSubmitEvent> listener) {
        super.addListener(ProTableSubmitEvent.class, listener);
        return this;
    }

    /**
     * 添加搜索表单重置事件监听器。
     *
     * @param listener 事件监听器
     * @return 当前实例，支持链式调用
     */
    public ProList addResetListener(ComponentEventListener<ProTableResetEvent> listener) {
        super.addListener(ProTableResetEvent.class, listener);
        return this;
    }

    /**
     * 设置提示信息（鼠标悬停在标题上时显示）。
     *
     * @param tooltip 提示信息文本
     * @return 当前实例，支持链式调用
     */
    public ProList setTooltip(String tooltip) {
        this.setState("tooltip", tooltip);
        return this;
    }

    /**
     * 设置列表元数据配置（定义标题、描述、头像等区域的字段映射）。
     *
     * @param metas 列表元数据配置对象
     * @return 当前实例，支持链式调用
     */
    public ProList setMetas(ProListMetas metas) {
        this.setState("metas", metas);
        return this;
    }

    /**
     * 设置操作区显示方式。
     *
     * @param showActions 操作区显示方式
     * @return 当前实例，支持链式调用
     */
    public ProList setShowActions(String showActions) {
        this.setState("showActions", showActions);
        return this;
    }

    /**
     * 设置额外内容显示方式。
     *
     * @param showExtra 额外内容显示方式
     * @return 当前实例，支持链式调用
     */
    public ProList setShowExtra(String showExtra) {
        this.setState("showExtra", showExtra);
        return this;
    }

    /**
     * 设置列表项卡片属性。
     *
     * @param itemCardProps 卡片属性配置对象
     * @return 当前实例，支持链式调用
     */
    public ProList setItemCardProps(CheckCardProps itemCardProps) {
        this.setState("itemCardProps", itemCardProps);
        return this;
    }

    /**
     * 设置行的 CSS 类名。
     *
     * @param rowClassName 行 CSS 类名或 JS 表达式
     * @return 当前实例，支持链式调用
     */
    public ProList setRowClassName(String rowClassName) {
        this.setState("rowClassName", rowClassName);
        return this;
    }

    /**
     * 设置列表项头部渲染。
     *
     * @param itemHeaderRender 头部渲染 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setItemHeaderRender(String itemHeaderRender) {
        this.setState("itemHeaderRender", itemHeaderRender);
        return this;
    }

    /**
     * 设置列表项标题渲染。
     *
     * @param itemTitleRender 标题渲染 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setItemTitleRender(String itemTitleRender) {
        this.setState("itemTitleRender", itemTitleRender);
        return this;
    }

    /**
     * 设置行属性（React 事件处理等）。
     *
     * @param onRow 行属性 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setOnRow(String onRow) {
        this.setState("onRow", onRow);
        return this;
    }

    /**
     * 设置列表项属性（React 事件处理等）。
     *
     * @param onItem 列表项属性 JSON 字符串
     * @return 当前实例，支持链式调用
     */
    public ProList setOnItem(String onItem) {
        this.setState("onItem", onItem);
        return this;
    }

    /**
     * 设置网格布局配置。
     *
     * @param gridType 网格布局配置对象
     * @return 当前实例，支持链式调用
     */
    public ProList setGrid(ListGridType gridType) {
        this.setState("grid", gridType);
        return this;
    }

    /**
     * 设置是否显示边框。
     *
     * @param bordered 是否显示边框
     * @return 当前实例，支持链式调用
     */
    public ProList setBordered(Boolean bordered) {
        this.setState("bordered", bordered);
        return this;
    }
}
