
package com.muyun.vaadin.antd.procomponents.table;

import java.util.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.muyun.vaadin.antd.common.ReactStyle;
import com.muyun.vaadin.antd.procomponents.common.render.ReactRender;
import com.muyun.vaadin.antd.procomponents.table.data.FetchCallback;
import com.muyun.vaadin.antd.procomponents.table.data.FetchParam;
import com.muyun.vaadin.antd.procomponents.table.data.FetchResult;
import com.muyun.vaadin.antd.procomponents.table.data.FilterMap;
import com.muyun.vaadin.antd.procomponents.table.event.*;
import com.muyun.vaadin.antd.procomponents.table.props.*;
import com.vaadin.flow.component.ClientCallable;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.react.ReactAdapterComponent;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.internal.JsonUtils;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.json.JSONUtil;
import elemental.json.JsonArray;
import elemental.json.JsonObject;
import elemental.json.JsonValue;
import elemental.json.impl.JsonUtil;

/**
 * ProTable 高级表格组件。
 *
 * <p>
 * 在 Ant Design Table 的基础上，增加了工具栏、搜索表单、分页等功能， 封装了常用的表格操作，简化了数据请求、列配置等流程。
 * </p>
 *
 * @param <R> 表格行数据类型
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@JsModule(value = "./antd/procomponents/table/pro-table.tsx")
@Tag(value = "antd-pro-table")
@SuppressWarnings("java:S6539")
public class ProTable<R> extends ReactAdapterComponent {

    /** 选中行的 key 列表状态名 */
    private static final String SELECTED_ROW_KEYS = "selectedRowKeys";

    /** 工具栏配置状态名 */
    private static final String OPTIONS = "options";

    /** 记录类型 Class 对象，用于 JSON 反序列化 */
    private final Class<R> recordType;
    /** 列配置列表 */
    transient List<ProColumn<R>> columns;
    /** 工具栏渲染容器的 ID */
    String toolBarWrapperId = "";
    /** 工具栏渲染回调 */
    transient ToolBarRender toolBarRender;
    /** 数据请求回调，用于服务端分页查询 */
    transient FetchCallback<R> fetchCallback;
    /** 行选择配置 */
    transient RowSelection rowSelection;
    /** 查询表单引用，可用于操作查询表单 */
    transient FormRef<R> formRef;
    /** 表格操作引用，可用于 reload、reset 等操作 */
    transient ActionRef<R> actionRef;

    /**
     * 构造 ProTable 实例。
     *
     * @param recordType 行数据类型的 Class 对象，用于 JSON 反序列化
     */
    public ProTable(Class<R> recordType) {
        this.recordType = recordType;
        this.setToolBarWrapperId("toolbar_" + RandomUtil.randomString(5));
        this.addStateChangeListener(SELECTED_ROW_KEYS, List.class, p -> {
        });
    }

    /**
     * 设置列配置。
     *
     * @param columns 列配置列表
     * @return 当前组件实例
     */
    public ProTable<R> setColumns(List<ProColumn<R>> columns) {
        this.setState("columns", columns);
        this.columns = columns;
        return this;
    }

    /**
     * 设置表格标题。
     *
     * @param headerTitle 表格标题文本
     * @return 当前组件实例
     */
    public ProTable<R> setHeaderTitle(String headerTitle) {
        this.setState("headerTitle", headerTitle);
        return this;
    }

    /**
     * 设置行唯一标识字段名。
     *
     * @param rowKey 行唯一标识字段名
     * @return 当前组件实例
     */
    public ProTable<R> setRowKey(String rowKey) {
        this.setState("rowKey", rowKey);
        return this;
    }

    /**
     * 获取用于 request 查询的额外参数。
     *
     * @return 额外参数 Map
     */
    public Map<String, Object> getParams() {
        return this.getState("params", Map.class);
    }

    /**
     * 设置用于 request 查询的额外参数。
     *
     * @param params 额外参数 Map
     * @return 当前组件实例
     */
    public ProTable<R> setParams(Map<String, Object> params) {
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
    public ProTable<R> setPostData(String postData) {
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
    public ProTable<R> setDefaultData(String defaultData) {
        this.setState("defaultData", defaultData);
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
    public ProTable<R> setTableClassName(String tableClassName) {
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
    public ProTable<R> setTableStyle(ReactStyle tableStyle) {
        this.setState("tableStyle", tableStyle);
        return this;
    }

    /**
     * 获取 table 工具栏配置。
     *
     * @return 工具栏配置
     */
    public OptionConfig getOptions() {
        return this.getState(OPTIONS, OptionConfig.class);
    }

    /**
     * 设置 table 工具栏配置。
     *
     * @param options 工具栏配置
     * @return 当前组件实例
     */
    public ProTable<R> setOptions(OptionConfig options) {
        this.setState(OPTIONS, options);
        return this;
    }

    /**
     * 设置 table 工具栏配置（布尔值）。
     *
     * @param options 是否显示工具栏
     * @return 当前组件实例
     */
    public ProTable<R> setOptions(Boolean options) {
        this.setState(OPTIONS, options);
        return this;
    }

    /**
     * 设置分页配置。
     *
     * @param pagination 分页配置
     * @return 当前组件实例
     */
    public ProTable<R> setPagination(TablePaginationConfig pagination) {
        this.setState("pagination", pagination);
        return this;
    }

    /**
     * 获取是否显示搜索表单。
     *
     * @return 是否显示搜索表单
     */
    public Boolean getSearch() {
        return this.getState("search", Boolean.class);
    }

    /**
     * 设置是否显示搜索表单。
     *
     * @param search 是否显示搜索表单
     * @return 当前组件实例
     */
    public ProTable<R> setSearch(Boolean search) {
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
    public ProTable<R> setDefaultSize(String defaultSize) {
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
    public ProTable<R> setDateFormatter(String dateFormatter) {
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
    public ProTable<R> setBeforeSearchSubmit(String beforeSearchSubmit) {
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
    public ProTable<R> setType(String type) {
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
    public ProTable<R> setForm(ProFormProps form) {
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
    public ProTable<R> setColumnEmptyText(String columnEmptyText) {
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
    public ProTable<R> setTableRender(String tableRender) {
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
    public ProTable<R> setToolbar(String toolbar) {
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
    public ProTable<R> setTableExtraRender(String tableExtraRender) {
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
    public ProTable<R> setManualRequest(Boolean manualRequest) {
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
    public ProTable<R> setEditable(RowEditableConfig editable) {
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
    public ProTable<R> setCardBordered(Boolean cardBordered) {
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
    public ProTable<R> setGhost(Boolean ghost) {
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
    public ProTable<R> setDebounceTime(Number debounceTime) {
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
    public ProTable<R> setRevalidateOnFocus(Boolean revalidateOnFocus) {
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
    public ProTable<R> setColumnsState(ColumnStateType columnsState) {
        this.setState("columnsState", columnsState);
        return this;
    }

    /**
     * 添加数据源变化监听器。
     *
     * @param listener 数据源变化事件监听器
     * @return 当前组件实例
     */
    public ProTable<R> addDataSourceChangeListener(ComponentEventListener<ProTableDataSourceChangeEvent> listener) {
        super.addListener(ProTableDataSourceChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加数据加载完成事件监听器。
     *
     * @param listener 加载完成事件监听器
     * @return 当前组件实例
     */
    public ProTable<R> addLoadListener(ComponentEventListener<ProTableLoadEvent> listener) {
        super.addListener(ProTableLoadEvent.class, listener);
        return this;
    }

    /**
     * 添加 loading 状态变化事件监听器。
     *
     * @param listener loading 状态变化事件监听器
     * @return 当前组件实例
     */
    public ProTable<R> addLoadingChangeListener(ComponentEventListener<ProTableLoadingChangeEvent> listener) {
        super.addListener(ProTableLoadingChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加数据加载失败事件监听器。
     *
     * @param listener 请求错误事件监听器
     * @return 当前组件实例
     */
    public ProTable<R> addRequestErrorListener(ComponentEventListener<ProTableRequestErrorEvent> listener) {
        super.addListener(ProTableRequestErrorEvent.class, listener);
        return this;
    }

    /**
     * 添加 table 尺寸变化事件监听器。
     *
     * @param listener 尺寸变化事件监听器
     * @return 当前组件实例
     */
    public ProTable<R> addSizeChangeListener(ComponentEventListener<ProTableSizeChangeEvent> listener) {
        super.addListener(ProTableSizeChangeEvent.class, listener);
        return this;
    }

    /**
     * 添加提交表单事件监听器。
     *
     * @param listener 提交事件监听器
     * @return 当前组件实例
     */
    public ProTable<R> addSubmitListener(ComponentEventListener<ProTableSubmitEvent> listener) {
        super.addListener(ProTableSubmitEvent.class, listener);
        return this;
    }

    /**
     * 添加重置表单事件监听器。
     *
     * @param listener 重置事件监听器
     * @return 当前组件实例
     */
    public ProTable<R> addResetListener(ComponentEventListener<ProTableResetEvent> listener) {
        super.addListener(ProTableResetEvent.class, listener);
        return this;
    }

    @ClientCallable
    private void onComponentRender(JsonObject rowJson, int index, String cellId, String cellIdPrefix) {
        ProColumn<R> column = this.columns.stream().filter(p -> Objects.equals(p.getCellIdPrefix(), cellIdPrefix))
            .findFirst().orElse(null);
        if (column == null || column.getComponentRender() == null) {
            return;
        }
        String jsonStr = JsonUtil.stringify(rowJson);
        R record2 = JSONUtil.toBean(jsonStr, this.recordType);
        Component child = column.getComponentRender().render(record2);
        if (child == null) {
            return;
        }
        this.getElement().appendVirtualChild(child.getElement());
        this.getElement().callJsFunction("attachToParent", child.getElement(), cellId);
    }

    private ProTable<R> setToolBarWrapperId(String toolBarWrapperId) {
        this.setState("toolBarWrapperId", toolBarWrapperId);
        this.toolBarWrapperId = toolBarWrapperId;
        return this;
    }

    /**
     * 设置工具栏渲染回调。
     *
     * @param toolBarRender 工具栏渲染回调
     * @return 当前组件实例
     */
    public ProTable<R> setToolBarRender(ToolBarRender toolBarRender) {
        this.toolBarRender = toolBarRender;
        return this;
    }

    @ClientCallable
    private void onToolBarRender(JsonObject actionJsonObject, JsonArray selectedRowKeysJsonArray,
        JsonArray selectedRowsJsonArray) {
        if (this.toolBarRender == null) {
            return;
        }
        ProTableActionType action = null;
        if (actionJsonObject != null) {
            String actionJson = JsonUtil.stringify(actionJsonObject);
            action = JSONUtil.toBean(actionJson, ProTableActionType.class);
        }
        List<Object> selectedRowKeys = Collections.emptyList();
        if (selectedRowKeysJsonArray != null) {
            String selectedRowKeysJson = JsonUtil.stringify(selectedRowKeysJsonArray);
            selectedRowKeys = JSONUtil.toList(selectedRowKeysJson, Object.class);
        }
        List<Object> selectedRows = Collections.emptyList();
        if (selectedRowsJsonArray != null) {
            String selectedRowsJson = JsonUtil.stringify(selectedRowsJsonArray);
            selectedRows = JSONUtil.toList(selectedRowsJson, Object.class);
        }
        Component toolBarComponent = this.toolBarRender.render(action, selectedRowKeys, selectedRows);
        Element toolBarWrapper = this.getContentElement("toolBarWrapper");
        toolBarWrapper.removeAllChildren();
        toolBarWrapper.appendChild(toolBarComponent.getElement());
    }

    /**
     * 设置数据请求回调，用于服务端分页查询。
     *
     * @param fetchCallback 数据请求回调
     * @return 当前组件实例
     */
    public ProTable<R> setItems(FetchCallback<R> fetchCallback) {
        this.setItemsType("request");
        this.fetchCallback = fetchCallback;
        return this;
    }

    /**
     * 设置表格数据源（客户端模式）。
     *
     * @param items 数据集合
     * @return 当前组件实例
     */
    public ProTable<R> setItems(Collection<R> items) {
        this.setItemsType("dataSource");
        this.setDataSource(items);
        return this;
    }

    @ClientCallable
    private JsonValue onRequest(JsonObject params, JsonObject sort, JsonObject filter) {
        if (this.fetchCallback == null) {
            throw new IllegalArgumentException("请设置 FetchCallback");
        }
        double current = params.getNumber("current");
        double pageSize = params.getNumber("pageSize");
        Map<String, Object> filterMap0 = JsonUtils.readValue(filter, new TypeReference<HashMap<String, Object>>() {});
        FilterMap filterMap = new FilterMap();
        for (Map.Entry<String, Object> entry : filterMap0.entrySet()) {
            String key = entry.getKey();
            filterMap.put(key, filterMap0.get(key));
        }
        Map<String, Object> paramMap = JsonUtils.readValue(params, new TypeReference<HashMap<String, Object>>() {});

        for (Map.Entry<String, Object> entry : paramMap.entrySet()) {
            String key = entry.getKey();
            if ("current".equals(key) || "pageSize".equals(key))
                continue;
            filterMap.put(key, paramMap.get(key));
        }
        Map<String, String> sortMap = JsonUtils.readValue(sort, new TypeReference<HashMap<String, String>>() {});
        FetchParam fetchParam = new FetchParam((long)current, (long)pageSize, filterMap, sortMap);
        FetchResult<R> fetchedData = this.fetchCallback.fetch(fetchParam);
        return JsonUtils.beanToJson(fetchedData);
    }

    private ProTable<R> setDataSource(Object dataSource) {
        this.setState("dataSource", dataSource);
        return this;
    }

    private ProTable<R> setItemsType(String itemsType) {
        this.setState("itemsType", itemsType);
        return this;
    }

    @ClientCallable
    private void onReactRender(String renderId, String functionName, JsonObject row) {
        String json = JsonUtil.stringify(row);
        R record2 = JSONUtil.toBean(json, this.recordType);
        ReactRender<R> reactRender = this.columns.stream().map(ProColumn::getReactRender)
            .filter(p -> p != null && Objects.equals(p.getRenderId(), renderId))
            .findFirst()
            .orElse(null);
        if (reactRender != null && reactRender.getClientCallback(functionName) != null) {
            reactRender.getClientCallback(functionName).call(record2);
        }
    }

    /**
     * 获取行选择配置。
     *
     * @return 行选择配置对象
     */
    public RowSelection getRowSelection() {
        if (this.rowSelection == null) {
            this.rowSelection = new RowSelection();
        }
        return this.rowSelection;
    }

    /**
     * 获取查询表单引用，可用于操作查询表单。
     *
     * @return 查询表单引用对象
     */
    public FormRef<R> getFormRef() {
        if (this.formRef == null) {
            this.formRef = new FormRef<>(this);
        }
        return this.formRef;
    }

    /**
     * 获取表格操作引用，可用于 reload、reset 等操作。
     *
     * @return 表格操作引用对象
     */
    public ActionRef<R> getActionRef() {
        if (this.actionRef == null) {
            this.actionRef = new ActionRef<>(this);
        }
        return this.actionRef;
    }

    /**
     * 工具栏渲染函数式接口。
     */
    @FunctionalInterface
    public interface ToolBarRender {
        /**
         * 渲染工具栏内容。
         *
         * @param var1 表格操作引用
         * @param var2 选中行的 key 列表
         * @param var3 选中行的数据列表
         * @return 工具栏组件
         */
        Component render(ProTableActionType var1, List<Object> var2, List<Object> var3);
    }

    /**
     * 行选择配置内部类。
     */
    public class RowSelection {
        /**
         * 获取是否启用行选择。
         *
         * @return 是否启用行选择
         */
        public Boolean getEnabled() {
            return ProTable.this.getState("rowSelectionEnabled", Boolean.class);
        }

        /**
         * 设置是否启用行选择。
         *
         * @param enabled 是否启用行选择
         * @return 当前行选择配置实例
         */
        public RowSelection setEnabled(Boolean enabled) {
            ProTable.this.setState("rowSelectionEnabled", enabled);
            return this;
        }

        /**
         * 获取选中行的 key 列表。
         *
         * @param <T2> key 的类型
         * @return 选中行的 key 列表
         */
        public <T2> List<T2> getSelectedRowKeys() {
            return ProTable.this.getState(SELECTED_ROW_KEYS, new TypeReference<List<T2>>() {});
        }

        /**
         * 设置选中行的 key 列表。
         *
         * @param <T2> key 的类型
         * @param selectedRowKeys 选中行的 key 列表
         * @return 当前行选择配置实例
         */
        public <T2> RowSelection setSelectedRowKeys(List<T2> selectedRowKeys) {
            if (selectedRowKeys == null) {
                selectedRowKeys = new ArrayList<>();
            }
            ProTable.this.setState(SELECTED_ROW_KEYS, selectedRowKeys);
            return this;
        }

        /**
         * 添加选中行变化事件监听器。
         *
         * @param listener 选中行变化事件监听器
         * @return 当前行选择配置实例
         */
        public RowSelection addSelectionChangeListener(ComponentEventListener<SelectionChangeEvent> listener) {
            ProTable.this.addListener(SelectionChangeEvent.class, listener);
            return this;
        }
    }
}
