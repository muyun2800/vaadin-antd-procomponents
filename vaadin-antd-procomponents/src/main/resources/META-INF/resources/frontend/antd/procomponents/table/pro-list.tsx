import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ProColumns, ProList } from '@ant-design/pro-components';
import { isNil } from 'lodash-es';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

import { parseToFunction } from '../common/babel-util';
// 关键 这个不能引入，会跟antd重复定义
//import { Space, Tag, Button } from 'antd';

//import registerAntdToWindow from '../common/dynamic-script';

//const reactExports = React;

import * as antd from 'antd';
import { transform } from 'sucrase';
import { ConfigProvider } from 'antd';
(window as any).antd = antd;

class AntdProListElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        // registerAntdToWindow();

        // todo 这个放到 入口文件中定义？vaadin组件库如何定义入口文件？
        // window.Space = antd.Space;
        // window.Tag = antd.Tag;
        // window.Button = antd.Button;

        // window.antd = antd;

        const [columns, setColumns] = hooks.useState<ProColumns[]>('columns');
        const [headerTitle, setHeaderTitle] = hooks.useState<string>('headerTitle');
        const [rowKey, setRowKey] = hooks.useState<string>('rowKey');
        const [pagination, setPagination] = hooks.useState<any>('pagination');

        const [request, setRequest] = hooks.useState<string>('request');

        const [params, setParams] = hooks.useState<string>('params');
        const [postData, setPostData] = hooks.useState<string>('postData');
        const [defaultData, setDefaultData] = hooks.useState<string>('defaultData');
        const [dataSource, setDataSource] = hooks.useState<any>('dataSource');
        const [actionRef, setActionRef] = hooks.useState<string>('actionRef');
        const [formRef, setFormRef] = hooks.useState<string>('formRef');
        const [toolBarRender, setToolBarRender] = hooks.useState<string>('toolBarRender');
        const [tableClassName, setTableClassName] = hooks.useState<string>('tableClassName');
        const [tableStyle, setTableStyle] = hooks.useState<React.CSSProperties>('tableStyle');
        const [options, setOptions] = hooks.useState<boolean>('options');
        const [search, setSearch] = hooks.useState<string>('search');
        const [defaultSize, setDefaultSize] = hooks.useState<string>('defaultSize');
        const [dateFormatter, setDateFormatter] = hooks.useState<number>('dateFormatter');
        const [beforeSearchSubmit, setBeforeSearchSubmit] = hooks.useState<string>('beforeSearchSubmit');
        const [type, setType] = hooks.useState<string>('type');
        const [form, setForm] = hooks.useState<string>('form');
        const [columnEmptyText, setColumnEmptyText] = hooks.useState<string>('columnEmptyText');
        const [tableRender, setTableRender] = hooks.useState<string>('tableRender');
        const [toolbar, setToolbar] = hooks.useState<string>('toolbar');
        const [tableExtraRender, setTableExtraRender] = hooks.useState<string>('tableExtraRender');
        const [manualRequest, setManualRequest] = hooks.useState<boolean>('manualRequest');
        const [editable, setEditable] = hooks.useState<any>('editable');
        const [cardBordered, setCardBordered] = hooks.useState<boolean>('cardBordered');
        const [ghost, setGhost] = hooks.useState<boolean>('ghost');
        const [debounceTime, setDebounceTime] = hooks.useState<number>('debounceTime');
        const [revalidateOnFocus, setRevalidateOnFocus] = hooks.useState<boolean>('revalidateOnFocus');
        const [columnsState, setColumnsState] = hooks.useState<string>('columnsState');

        // ErrorBoundary
        const [hasErrorBoundary, setHasErrorBoundary] = hooks.useState<boolean>('hasErrorBoundary');
        const ErrorBoundary = hasErrorBoundary == true ? hooks.useContent('ErrorBoundaryWrapper') : null;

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
        const onReset = (e: any) => {
            fireResetEvent({});
        };

        //console.log('dataSource', dataSource);

        // ------------------------------------------------------------------------------------------
        //                      ProList 特有的
        // ------------------------------------------------------------------------------------------
        const [grid, setGrid] = hooks.useState<any>('grid');
        const [bordered, setBordered] = hooks.useState<boolean>('bordered');

        const [tooltip, setTooltip] = hooks.useState<string>('tooltip');
        const [metas, setMetas] = hooks.useState<any>('metas');
        //console.log('metas before', metas);

        const [showActions, setShowActions] = hooks.useState<string>('showActions');
        const [showExtra, setShowExtra] = hooks.useState<string>('showExtra');
        const [onRow, setOnRow] = hooks.useState<string>('onRow');
        const [onItem, setOnItem] = hooks.useState<string>('onItem');
        const [itemCardProps, setItemCardProps] = hooks.useState<any>('itemCardProps');
        const [rowClassName, setRowClassName] = hooks.useState<any>('rowClassName');
        const [itemHeaderRender, setItemHeaderRender] = hooks.useState<any>('itemHeaderRender');
        const [itemTitleRender, setItemTitleRender] = hooks.useState<any>('itemTitleRender');

        // metas 处理。 metas.entries()表示 metas下的各个字段
        for (let [key, meta] of Object.entries(metas)) {
            // 处理render函数
            let renderScript = meta['renderScript'];
            //console.log('renderScript:', renderScript);
            meta['render'] = parseToFunction(renderScript);
        }
        //console.log('metas after', metas);

        // editable.onSave 处理
        let onSaveStr = editable?.['onSave'];
        if (isNil(onSaveStr) == false && typeof onSaveStr === 'string') {
            //console.log('onSaveStr:', onSaveStr);
            const code1 = transform(onSaveStr, { presets: ['react'] }).code as string;
            //console.log('code1:', code1);
            const func1 = eval(code1);
            //console.log('onSaveStr parse to func, ok', onSaveStr);
            editable['onSave'] = func1;
        }

        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <ProList
        className={reactClassName}
        style={reactStyle}
        //  columns={columns}
        headerTitle={headerTitle}
        rowKey={rowKey}
        pagination={pagination}
        //  request={request}
        //   params={params}
        //  postData={postData}
        // defaultData={defaultData}
        dataSource={dataSource}
        //  actionRef={actionRef}
        //  formRef={formRef}
        //  toolBarRender={toolBarRender}
        //   tableClassName={tableClassName}
        //  tableStyle={tableStyle}
        //  options={options}
        //  search={search}
        //  defaultSize={defaultSize}
        //  dateFormatter={dateFormatter}
        //  beforeSearchSubmit={beforeSearchSubmit}
        //  type={type}
        //  form={form}
        //  columnEmptyText={columnEmptyText}
        //  tableRender={tableRender}
        //  toolbar={toolbar}
        // tableExtraRender={tableExtraRender}
        //  manualRequest={manualRequest}
        editable={editable}
        //  cardBordered={cardBordered}
        ghost={ghost}
        //  debounceTime={debounceTime}
        //  revalidateOnFocus={revalidateOnFocus}
        //  columnsState={columnsState}
        // reactNode
        //  ErrorBoundary={ErrorBoundary}
        // event
        onDataSourceChange={onDataSourceChange}
        //  onLoad={onLoad}
        //  onLoadingChange={onLoadingChange}
        //  onRequestError={onRequestError}
        //  onSizeChange={onSizeChange}
        //  onSubmit={onSubmit}
        //  onReset={onReset}

        // ------------------------------------------------------------------------------------------
        //                      ProList 特有的
        // ------------------------------------------------------------------------------------------
        grid={grid}
        //bordered={bordered}
        //  tooltip={tooltip}
        metas={metas}
        // showActions={showActions}
        //  showExtra={showExtra}
        //   onRow={onRow}
        //  onItem={onItem}
        itemCardProps={itemCardProps}
        //   rowClassName={rowClassName}
        //  itemHeaderRender={itemHeaderRender}
        //   itemTitleRender={itemTitleRender}
        ></ProList>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-pro-list', AntdProListElement);
