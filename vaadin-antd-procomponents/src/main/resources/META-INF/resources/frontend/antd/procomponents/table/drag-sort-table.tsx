import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import type { ProColumns } from '@ant-design/pro-components';
import { DragSortTable } from '@ant-design/pro-components';
import { isNil } from 'lodash-es';
import { parseToFunction } from '../common/babel-util';
import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';

class AntdDragSortTableElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [columns, setColumns] = hooks.useState<ProColumns[]>('columns');
        const [headerTitle, setHeaderTitle] = hooks.useState<string>('headerTitle');
        const [rowKey, setRowKey] = hooks.useState<string>('rowKey');
        const [pagination, setPagination] = hooks.useState<any>('pagination');

        const [request, setRequest] = hooks.useState<any>('request');

        const [params, setParams] = hooks.useState<string>('params');
        const [postData, setPostData] = hooks.useState<string>('postData');
        const [defaultData, setDefaultData] = hooks.useState<any>('defaultData');
        const [dataSource, setDataSource] = hooks.useState<any>('dataSource');
        const [actionRef, setActionRef] = hooks.useState<any>('actionRef');
        const [formRef, setFormRef] = hooks.useState<any>('formRef');
        const [toolBarRender, setToolBarRender] = hooks.useState<any>('toolBarRender');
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
        const [manualRequest, setManualRequest] = hooks.useState<any>('manualRequest');
        const [editable, setEditable] = hooks.useState<any>('editable');
        const [cardBordered, setCardBordered] = hooks.useState<boolean>('cardBordered');
        const [ghost, setGhost] = hooks.useState<boolean>('ghost');
        const [debounceTime, setDebounceTime] = hooks.useState<number>('debounceTime');
        const [revalidateOnFocus, setRevalidateOnFocus] = hooks.useState<boolean>('revalidateOnFocus');
        const [columnsState, setColumnsState] = hooks.useState<any>('columnsState');

        // ------------------------------------------------------------------------------------------
        //                      DragSortProTable 特有的
        // ------------------------------------------------------------------------------------------
        const [dragSortKey, setDragSortKey] = hooks.useState<string>('dragSortKey');
        const [dragSortHandlerRender, setDragSortHandlerRender] = hooks.useState<any>('dragSortHandlerRender');

        const fireDragSortEnd = hooks.useCustomEvent<any>('dragSortTableDragSortEndEvent');
        const onDragSortEnd = (beforeIndex: number, afterIndex: number, newDataSource: any) => {
            fireDragSortEnd({ beforeIndex, afterIndex, newDataSource });
        };

        // ErrorBoundary
        // const [hasErrorBoundary, setHasErrorBoundary] = hooks.useState<boolean>('hasErrorBoundary');
        // const ErrorBoundary = hasErrorBoundary == true ? hooks.useContent('ErrorBoundaryWrapper') : null;

        // event
        const fireDataSourceChangeEvent = hooks.useCustomEvent<any>('proTableDataSourceChange');
        const onDataSourceChange = (dataSource: any) => {
            fireDataSourceChangeEvent({ dataSource });
        };
        const fireLoadEvent = hooks.useCustomEvent<any>('proTableLoad');
        const onLoad = (e: any) => {
            fireLoadEvent({});
        };
        const fireLoadingChangeEvent = hooks.useCustomEvent<any>('proTableLoadingChange');
        const onLoadingChange = (e: any) => {
            fireLoadingChangeEvent({});
        };
        const fireRequestErrorEvent = hooks.useCustomEvent<any>('proTableRequestError');
        const onRequestError = (e: any) => {
            fireRequestErrorEvent({});
        };
        const fireSizeChangeEvent = hooks.useCustomEvent<any>('proTableSizeChange');
        const onSizeChange = (e: any) => {
            fireSizeChangeEvent({});
        };
        const fireSubmitEvent = hooks.useCustomEvent<any>('proTableSubmit');
        const onSubmit = (e: any) => {
            fireSubmitEvent({});
        };
        const fireResetEvent = hooks.useCustomEvent<any>('proTableReset');
        const onReset = () => {
            fireResetEvent({});
        };

        // render
        for (let [index, column] of columns.entries()) {
            // 处理 renderFormItem 函数
            let renderFormItemStr = column['renderFormItem'];
            if (isNil(renderFormItemStr) == false) {
                //console.log("renderFormItemStr:", renderStr);
                // @ts-ignore
                const code1 = transform(renderFormItemStr, { presets: ['react'] }).code as string;
                // console.log("code1:", code1);
                const renderFunc = eval(code1);
                //console.log('renderFormItemStr parse to func, ok', renderFunc);
                column['renderFormItem'] = renderFunc;
            }
            // 处理render函数
            let renderStr = column['render'];
            if (isNil(renderStr) == false && typeof renderStr === 'string') {
                //console.log("renderStr:", renderStr);
                //const code1 = transform(renderStr, { presets: ['react'] }).code as string;
                // console.log("code1:", code1);
                const renderFunc = parseToFunction(renderStr);
                //console.log('renderStr parse to func, ok', renderFunc);
                column['render'] = renderFunc;
            }
        }

        // form 字段处理
        let syncToUrlStr = form?.['syncToUrl'];
        if (isNil(syncToUrlStr) == false) {
            //console.log("syncToUrlStr:", syncToUrlStr);
            //const code1 = transform(syncToUrlStr, { presets: ['react'] }).code as string;
            // console.log("code1:", code1);
            const func1 = parseToFunction(syncToUrlStr);
            //console.log('syncToUrlStr parse to func, ok', syncToUrlStr);
            form['syncToUrl'] = func1;
        }

        //console.log('columns', columns);
        //console.log('dataSource', dataSource);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <DragSortTable
        className={reactClassName}
        style={reactStyle}
        columns={columns}
        headerTitle={headerTitle}
        rowKey={rowKey}
        pagination={pagination}
        request={request}
        params={params}
        postData={postData}
        defaultData={defaultData}
        dataSource={dataSource}
        actionRef={actionRef}
        formRef={formRef}
        toolBarRender={toolBarRender}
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
        tableExtraRender={tableExtraRender}
        manualRequest={manualRequest}
        editable={editable}
        cardBordered={cardBordered}
        ghost={ghost}
        debounceTime={debounceTime}
        revalidateOnFocus={revalidateOnFocus}
        columnsState={columnsState}
        // reactNode
        //ErrorBoundary={ErrorBoundary}
        // event
        onDataSourceChange={onDataSourceChange}
        onLoad={onLoad}
        onLoadingChange={onLoadingChange}
        onRequestError={onRequestError}
        onSizeChange={onSizeChange}
        onSubmit={onSubmit}
        onReset={onReset}
        // DragSortProTable 特有的
        dragSortKey={dragSortKey}
        dragSortHandlerRender={dragSortHandlerRender}
        onDragSortEnd={onDragSortEnd}></DragSortTable>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-drag-sort-table', AntdDragSortTableElement);
