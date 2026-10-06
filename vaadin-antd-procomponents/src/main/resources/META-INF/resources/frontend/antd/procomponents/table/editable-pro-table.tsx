import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import React, { ReactElement, useState } from 'react';

import { EditableProTable } from '@ant-design/pro-components';

import * as _ from 'lodash';
import { parseToFunction } from '../common/babel-util';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';

class AntdEditableProTableElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [columns, setColumns] = hooks.useState<any>('columns');
        const [headerTitle, setHeaderTitle] = hooks.useState<string>('headerTitle');
        const [rowKey, setRowKey] = hooks.useState<string>('rowKey');
        const [pagination, setPagination] = hooks.useState<any>('pagination');

        const [request, setRequest] = hooks.useState<string>('request');
        const [params, setParams] = hooks.useState<string>('params');
        const [postData, setPostData] = hooks.useState<string>('postData');
        const [defaultData, setDefaultData] = hooks.useState<string>('defaultData');
        //  const [dataSource, setDataSource] = hooks.useState < string > ('dataSource')

        const [actionRef, setActionRef] = hooks.useState<string>('actionRef');
        const [formRef, setFormRef] = hooks.useState<string>('formRef');
        const [toolBarRender, setToolBarRender] = hooks.useState<any>('toolBarRender');
        const [tableClassName, setTableClassName] = hooks.useState<string>('tableClassName');
        const [tableStyle, setTableStyle] = hooks.useState<React.CSSProperties>('tableStyle');
        const [options, setOptions] = hooks.useState<boolean>('options');
        const [search, setSearch] = hooks.useState<string>('search');
        const [defaultSize, setDefaultSize] = hooks.useState<string>('defaultSize');
        const [dateFormatter, setDateFormatter] = hooks.useState<number>('dateFormatter');
        const [beforeSearchSubmit, setBeforeSearchSubmit] = hooks.useState<string>('beforeSearchSubmit');
        const [type, setType] = hooks.useState<string>('type');
        const [form, setForm] = hooks.useState<any>('form');
        const [columnEmptyText, setColumnEmptyText] = hooks.useState<string>('columnEmptyText');
        const [tableRender, setTableRender] = hooks.useState<string>('tableRender');
        const [toolbar, setToolbar] = hooks.useState<string>('toolbar');
        const [tableExtraRender, setTableExtraRender] = hooks.useState<string>('tableExtraRender');
        const [manualRequest, setManualRequest] = hooks.useState<boolean>('manualRequest');
        //  const [editable, setEditable] = hooks.useState < string > ('editable')

        const [cardBordered, setCardBordered] = hooks.useState<boolean>('cardBordered');
        const [ghost, setGhost] = hooks.useState<boolean>('ghost');
        const [debounceTime, setDebounceTime] = hooks.useState<number>('debounceTime');
        const [revalidateOnFocus, setRevalidateOnFocus] = hooks.useState<boolean>('revalidateOnFocus');
        const [columnsState, setColumnsState] = hooks.useState<string>('columnsState');

        // ErrorBoundary
        const [hasErrorBoundary, setHasErrorBoundary] = hooks.useState<boolean>('hasErrorBoundary');
        const ErrorBoundary = hasErrorBoundary == true ? hooks.useContent('ErrorBoundaryWrapper') : null;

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
        const onReset = (e: any) => {
            fireResetEvent({});
        };

        // column中的render
        for (let [index, column] of columns.entries()) {
            // 处理 renderFormItem 函数
            let renderFormItemStr = column['renderFormItem'];
            if (_.isNil(renderFormItemStr) == false) {
                //console.log("renderFormItemStr:", renderStr);
                //  const code1 = transform(renderFormItemStr, { presets: ['react'] }).code as string;
                // console.log("code1:", code1);
                const renderFunc = parseToFunction(renderFormItemStr);
                // console.log("renderFormItemStr parse to func, ok", renderFunc);
                column['renderFormItem'] = renderFunc;
            }
            // 处理render函数
            let renderStr = column['render'];
            if (_.isNil(renderStr) == false) {
                //console.log("renderStr:", renderStr);
                //  const code1 = transform(renderStr, { presets: ['react'] }).code as string;
                // console.log("code1:", code1);
                const renderFunc = parseToFunction(renderStr);
                // console.log("renderStr parse to func, ok", renderFunc);
                column['render'] = renderFunc;
            }
        }
        //console.log('columns', columns);

        // form 字段处理
        let syncToUrlStr = form?.['syncToUrl'];
        //console.log('syncToUrlStr', syncToUrlStr);
        if (_.isNil(syncToUrlStr) == false) {
            //console.log("syncToUrlStr:", syncToUrlStr);
            //const code1 = transform(syncToUrlStr, { presets: ['react'] }).code as string;
            // console.log("code1:", code1);
            const func1 = parseToFunction(syncToUrlStr);
            //  console.log("syncToUrlStr parse to func, ok", syncToUrlStr);
            form['syncToUrl'] = func1;
        }
        // toolBarRender 字段处理
        const toolBarRenderStr = toolBarRender;
        if (_.isNil(toolBarRenderStr) == false) {
            //console.log("toolBarRenderStr:", toolBarRenderStr);
            //  const code1 = transform(toolBarRenderStr, { presets: ['react'] }).code as string;
            // console.log("code1:", code1);
            const func1 = parseToFunction(toolBarRenderStr);
            //  console.log("toolBarRenderStr parse to func, ok", toolBarRenderStr);
            setToolBarRender(func1);
        }

        // ------------------------------------------------------------------------------------------
        //                      EditableProTable 特有的
        // ------------------------------------------------------------------------------------------
        const [maxLength, setMaxLength] = hooks.useState<number>('maxLength');
        const [recordCreatorProps, setRecordCreatorProps] = hooks.useState<any>('recordCreatorProps');
        const [scroll, setScroll] = hooks.useState<any>('scroll');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [value, setValue] = hooks.useState<any>('value');

        // column render
        for (let [index, column] of columns.entries()) {
            // 处理 formItemProps 函数
            let formItemPropsStr = column['formItemProps'];
            // console.log("formItemPropsStr", formItemPropsStr);
            if (typeof formItemPropsStr === 'string') {
                //const code1 = transform(formItemPropsStr, { presets: ['react'] }).code as string;
                // console.log("code1:", code1);
                const renderFunc = parseToFunction(formItemPropsStr);
                //console.log("formItemPropsStr parse to func, ok", renderFunc);
                column['formItemProps'] = renderFunc;
            }
            //
            // 处理 fieldProps 函数
            let fieldPropsStr = column['fieldProps'];
            // console.log("fieldPropsStr", fieldPropsStr);
            if (typeof fieldPropsStr === 'string') {
                // const code1 = transform(fieldPropsStr, { presets: ['react'] }).code as string;
                // console.log("code1:", code1);
                const renderFunc = parseToFunction(fieldPropsStr);
                // console.log("fieldPropsStr parse to func, ok", renderFunc);
                column['fieldProps'] = renderFunc;
            }
        }
        // recordCreatorProps 的record 函数处理
        if (_.isNil(recordCreatorProps.record) == false) {
            // console.log("recordCreatorProps.record:", recordCreatorProps.record);
            // const code1 = transform(recordCreatorProps.record, { presets: ['react'] }).code as string;
            //  console.log("code1:", code1);
            const func1 = parseToFunction(recordCreatorProps.record);
            // console.log("recordCreatorProps.record parse to func, ok", recordCreatorProps.record);
            recordCreatorProps.record = func1;
        }
        // console.log("recordCreatorProps:", recordCreatorProps);

        // const recordCreatorProps2 = {
        //   position: 'top',
        //  record: () => ({ id: (Math.random() * 1000000).toFixed(0) }),
        // }

        // console.log('dataSource', dataSource);

        //
        const [editableKeys, setEditableRowKeys] = useState<React.Key[]>([]);

        const defaultData2 = [
            {
                id: 624748504,
                title: '活动名称一',
                readonly: '活动名称一',
                decs: '这个活动真好玩',
                state: 'open',
                createdAt: 1590486176000,
                updateAt: 1590486176000,
            },
            {
                id: 624691229,
                title: '活动名称二',
                readonly: '活动名称二',
                decs: '这个活动真好玩',
                state: 'closed',
                createdAt: 1590481162000,
                updateAt: 1590481162000,
            },
        ];

        const [dataSource2, setDataSource2] = useState<any>([]);

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <EditableProTable
        className={reactClassName}
        style={reactStyle}
        columns={columns}
        headerTitle={headerTitle}
        rowKey={rowKey}
        // pagination={pagination}
        //  request={request}
        //  params={params}
        // postData={postData}

        //   defaultData={defaultData2}

        // dataSource={dataSource2}
        //   actionRef={actionRef}
        //  formRef={formRef}
        toolBarRender={toolBarRender}
        //  tableClassName={tableClassName}
        // tableStyle={tableStyle}
        //  options={options}
        //search={search}
        //   defaultSize={defaultSize}
        //   dateFormatter={dateFormatter}
        //  beforeSearchSubmit={beforeSearchSubmit}
        //   type={type}
        //   form={form}
        //  columnEmptyText={columnEmptyText}
        //  tableRender={tableRender}
        // toolbar={toolbar}
        //  tableExtraRender={tableExtraRender}
        //  manualRequest={manualRequest}

        //   cardBordered={cardBordered}
        // ghost={ghost}
        //   debounceTime={debounceTime}
        //  revalidateOnFocus={revalidateOnFocus}
        //  columnsState={columnsState}
        // reactNode
        // ErrorBoundary={ErrorBoundary}
        // event
        //   onDataSourceChange={onDataSourceChange}
        // onLoad={onLoad}
        //  onLoadingChange={onLoadingChange}
        // onRequestError={onRequestError}
        //  onSizeChange={onSizeChange}
        //  onSubmit={onSubmit}
        //  onReset={onReset}
        // ------------------------------------------------------------------------------------------
        //                      EditableProTable 特有的
        // ------------------------------------------------------------------------------------------
        maxLength={maxLength}
        recordCreatorProps={recordCreatorProps}
        scroll={scroll}
        loading={loading}
        value={dataSource2}
        onChange={setDataSource2}
        //  editable={editable}

        editable={{
            type: 'multiple',
            editableKeys,
            onSave: async (rowKey, data, row) => {
                //console.log(rowKey, data, row);
                // await waitTime(2000);
            },
            onChange: setEditableRowKeys,
        }}
        request={async () => ({
            data: defaultData2,
            total: 3,
            success: true,
        })}></EditableProTable>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-editable-pro-table', AntdEditableProTableElement);
