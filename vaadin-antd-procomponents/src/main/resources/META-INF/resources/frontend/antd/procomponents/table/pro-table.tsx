import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement, useEffect, useRef, useState } from 'react';
import React from 'react';
import { ActionType, ProFormInstance, ProTable } from '@ant-design/pro-components';
import { isNil } from 'lodash-es';
import { parseToFunction, parseToFunction3 } from '../common/babel-util';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';



const cellArray1: any[] = [];
class AntdProTableElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [columns, setColumns] = hooks.useState<any>('columns');
        const [headerTitle, setHeaderTitle] = hooks.useState<string>('headerTitle');
        const [rowKey, setRowKey] = hooks.useState<string>('rowKey');
        const [pagination, setPagination] = hooks.useState<any>('pagination');

        const [params, setParams] = hooks.useState<string>('params');
        const [postData, setPostData] = hooks.useState<string>('postData');
        const [defaultData, setDefaultData] = hooks.useState<any>('defaultData');
        const [dataSource, setDataSource] = hooks.useState<any>('dataSource');

        const [tableClassName, setTableClassName] = hooks.useState<string>('tableClassName');
        const [tableStyle, setTableStyle] = hooks.useState<React.CSSProperties>('tableStyle');
        const [options, setOptions] = hooks.useState<any>('options');
        const [search, setSearch] = hooks.useState<any>('search');
        const [defaultSize, setDefaultSize] = hooks.useState<any>('defaultSize');
        const [dateFormatter, setDateFormatter] = hooks.useState<any>('dateFormatter');
        const [beforeSearchSubmit, setBeforeSearchSubmit] = hooks.useState<any>('beforeSearchSubmit');
        const [type, setType] = hooks.useState<any>('type');
        const [form, setForm] = hooks.useState<any>('form');
        const [columnEmptyText, setColumnEmptyText] = hooks.useState<string>('columnEmptyText');
        const [tableRender, setTableRender] = hooks.useState<any>('tableRender');
        const [toolbar, setToolbar] = hooks.useState<any>('toolbar');
        const [tableExtraRender, setTableExtraRender] = hooks.useState<any>('tableExtraRender');
        const [manualRequest, setManualRequest] = hooks.useState<boolean>('manualRequest');
        const [editable, setEditable] = hooks.useState<any>('editable');
        const [cardBordered, setCardBordered] = hooks.useState<boolean>('cardBordered');
        const [ghost, setGhost] = hooks.useState<boolean>('ghost');
        const [debounceTime, setDebounceTime] = hooks.useState<number>('debounceTime');
        const [revalidateOnFocus, setRevalidateOnFocus] = hooks.useState<boolean>('revalidateOnFocus');
        const [columnsState, setColumnsState] = hooks.useState<any>('columnsState');

        //
        const actionRef = useRef<ActionType>();
        useEffect(() => {
        (this as any).actionRef = actionRef.current;
    });

//
const formRef = useRef<any>();
useEffect(() => {
(this as any).formRef = formRef.current;
});

// 自定义状态。取值： dataSource | request
const [itemsType, setItemsType] = hooks.useState<string>('itemsType');

// ErrorBoundary
// const [hasErrorBoundary, setHasErrorBoundary] = hooks.useState<boolean>('hasErrorBoundary');
//  const ErrorBoundary = hasErrorBoundary == true ? hooks.useContent('ErrorBoundaryWrapper') : null;

// event
const fireDataSourceChangeEvent = hooks.useCustomEvent<unknown>('proTableDataSourceChange');
const onDataSourceChange = (dataSource: any) => {
fireDataSourceChangeEvent({ dataSource });
};
const fireLoadEvent = hooks.useCustomEvent<unknown>('proTableLoad');
const onLoad = (e: any) => {
fireLoadEvent({});
};
const fireLoadingChangeEvent = hooks.useCustomEvent<unknown>('proTableLoadingChange');
const onLoadingChange = (e: any) => {
fireLoadingChangeEvent({});
};
const fireRequestErrorEvent = hooks.useCustomEvent<unknown>('proTableRequestError');
const onRequestError = (e: any) => {
fireRequestErrorEvent({});
};
const fireSizeChangeEvent = hooks.useCustomEvent<unknown>('proTableSizeChange');
const onSizeChange = (e: any) => {
fireSizeChangeEvent({});
};
const fireSubmitEvent = hooks.useCustomEvent<unknown>('proTableSubmit');
const onSubmit = (e: any) => {
fireSubmitEvent({});
};
const fireResetEvent = hooks.useCustomEvent<unknown>('proTableReset');
const onReset = () => {
fireResetEvent({});
};

// toolBarRender
const toolBarWrapper = hooks.useContent('toolBarWrapper');
const toolBarRender = (action: any, rows: any) => {
//  setTimeout(() => {
// @ts-ignore 调用服务端方法, 这个为异步方法
this.$server.onToolBarRender(action, rows?.selectedRowKeys, rows?.selectedRows);
//  }, 100);
return [<>{toolBarWrapper}</>];
};


// column
for (let [index, column] of columns.entries()) {
// 处理 renderFormItem 函数
let renderFormItemStr = column['renderFormItem'];
if (isNil(renderFormItemStr) == false) {
//console.log("renderFormItemStr:", renderStr);
//const code1 = transform(renderFormItemStr, { presets: ['react'] }).code as string;
// console.log("code1:", code1);
const renderFunc = parseToFunction(renderFormItemStr);
//console.log('renderFormItemStr parse to func, ok', renderFunc);
column['renderFormItem'] = renderFunc;
}
// ***** render *****
// 处理render 1。渲染脚本
let renderStr = column['renderScript'];
if (isNil(renderStr) == false) {
const renderFunc = parseToFunction3(renderStr, this);
// console.log('renderStr parse to func, ok', renderFunc);
column['render'] = renderFunc;
}
//  处理render 2。回调函数
if (column.cellIdPrefix) {
const cellIdPrefix = column.cellIdPrefix;
column.render = (text: any, record: any, index: number, action: any) => {
//console.log('renderWrapper rendering ....index: ' + index, 'action:', action);
// 单元格id
const cellId = cellIdPrefix + '_' + index;
// @ts-ignore 调用服务端方法
this.$server.onComponentRender(record, index, cellId, cellIdPrefix);
return (
<>
<div key="cell" id={cellId}></div>
</>
);
};
}
// 处理 search对象
if (typeof column['search'] != 'boolean') {
let searchStr = column['search'];
if (isNil(searchStr) == false) {
const searchFunc = parseToFunction(searchStr);
//console.log('searchStr parse to func, ok', searchFunc);
// 补齐参数
column['search'] = {
transform: searchFunc,
};
}
}
// columns处理结束
}

// form 字段处理
let syncToUrlStr = form?.['syncToUrl'];
if (isNil(syncToUrlStr) == false) {
//console.log("syncToUrlStr:", syncToUrlStr);
// const code1 = transform(syncToUrlStr, { presets: ['react'] }).code as string;
// console.log("code1:", code1);
const func1 = parseToFunction(syncToUrlStr);
//console.log('syncToUrlStr parse to func, ok', syncToUrlStr);
form['syncToUrl'] = func1;
}

//console.log('columns after', columns);

// request
const request = async (params: any, sort: any, filter: any) => {
// console.log('params', params);
//console.log('sort', sort);

// @ts-ignore 调用服务端方法
const msg = await this.$server.onRequest(params, sort, filter);
//console.log(msg);
return {
data: msg.records,
// success 请返回 true，
// 不然 table 会停止解析数据，即使有数据
success: true,
// 不传会使用 data 的长度，如果是分页一定要传
total: msg.total,
};
};

// let requestFinal = undefined;
// let dataSourceFinal = undefined;
// if (itemsType == 'request') {
//   requestFinal = request;
// } else {
//   dataSourceFinal = dataSource;
// }

//console.log('itemsType:', itemsType);

// ----------------------------------------------- rowSelection 相关   ---------------------------------------------------------
let rowSelection: any = undefined;
// 自定义属性
const [rowSelectionEnabled, setRowSelectionEnabled] = hooks.useState<boolean>('rowSelectionEnabled');
const [selectedRowKeys, setSelectedRowKeys] = hooks.useState<any>('selectedRowKeys');
// 自定义事件
const fireSelectedRowKeysChange = hooks.useCustomEvent<unknown>('selectionChange');
const onSelectChange = (selectedRowKeys: React.Key[], selectedRows: any[], info: any) => {
//console.log('selectedRowKeys changed: ', selectedRowKeys);
setSelectedRowKeys(selectedRowKeys);
//
fireSelectedRowKeysChange({ selectedRowKeys, selectedRows, rowSelectMethod: info?.type });
};
// 当前支持的属性
const rowSelectionObj = {
selectedRowKeys: selectedRowKeys,
onChange: onSelectChange,
};
//
if (!rowSelectionEnabled) {
rowSelection = false;
} else {
rowSelection = rowSelectionObj;
}

const globalLocale = useLocaleStore((state: any) => state.locale);
const globalTheme = useThemeStore((state: any) => state.theme);

return (
<ConfigProvider locale={globalLocale} theme={globalTheme}>
<ProTable
className={reactClassName}
style={reactStyle}
rowSelection={rowSelection}
columns={columns}
headerTitle={headerTitle}
rowKey={rowKey}
pagination={pagination}
request={itemsType === 'request' ? request : undefined}
params={params}
postData={postData}
defaultData={defaultData}
//
dataSource={itemsType === 'dataSource' ? dataSource : undefined}
actionRef={actionRef}
formRef={formRef}
tableClassName={tableClassName}
tableStyle={tableStyle}
options={options}
search={search}
defaultSize={defaultSize}
dateFormatter={dateFormatter}
beforeSearchSubmit={beforeSearchSubmit}
type={type}
form={form}
columnEmptyText={columnEmptyText}
tableRender={tableRender}
toolbar={toolbar}
toolBarRender={toolBarRender}
tableExtraRender={tableExtraRender}
manualRequest={manualRequest}
editable={editable}
cardBordered={cardBordered}
ghost={ghost}
debounceTime={debounceTime}
revalidateOnFocus={revalidateOnFocus}
columnsState={columnsState}
// reactNode
// ErrorBoundary={ErrorBoundary}
// event
onDataSourceChange={onDataSourceChange}
onLoad={onLoad}
onLoadingChange={onLoadingChange}
onRequestError={onRequestError}
onSizeChange={onSizeChange}
onSubmit={onSubmit}
onReset={onReset}></ProTable>
</ConfigProvider>
);
}
}

customElements.define('antd-pro-table', AntdProTableElement);
