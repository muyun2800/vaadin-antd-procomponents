import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ProCard } from '@ant-design/pro-components';

import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';

class AntdProCardElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [title, setTitle] = hooks.useState<string>('title');
        const [subTitle, setSubTitle] = hooks.useState<string>('subTitle');
        const [tooltip, setTooltip] = hooks.useState<string>('tooltip');
        const [headStyle, setHeadStyle] = hooks.useState<React.CSSProperties>('headStyle');
        const [bodyStyle, setBodyStyle] = hooks.useState<React.CSSProperties>('bodyStyle');
        const [extra, setExtra] = hooks.useState<string>('extra');
        const [layout, setLayout] = hooks.useState<any>('layout');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [colSpan, setColSpan] = hooks.useState<number>('colSpan');
        const [gutter, setGutter] = hooks.useState<number>('gutter');
        const [split, setSplit] = hooks.useState<any>('split');
        const [type, setType] = hooks.useState<any>('type');
        const [size, setSize] = hooks.useState<any>('size');
        const [actions, setActions] = hooks.useState<string>('actions');
        const [direction, setDirection] = hooks.useState<any>('direction');
        const [wrap, setWrap] = hooks.useState<boolean>('wrap');
        const [bordered, setBordered] = hooks.useState<boolean>('bordered');
        const [ghost, setGhost] = hooks.useState<boolean>('ghost');
        const [headerBordered, setHeaderBordered] = hooks.useState<boolean>('headerBordered');
        const [collapsed, setCollapsed] = hooks.useState<boolean>('collapsed');
        const [collapsible, setCollapsible] = hooks.useState<boolean>('collapsible');
        const [collapsibleIconRender, setCollapsibleIconRender] = hooks.useState<any>('collapsibleIconRender');
        const [defaultCollapsed, setDefaultCollapsed] = hooks.useState<boolean>('defaultCollapsed');
        const [tabs, setTabs] = hooks.useState<any>('tabs');
        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // event
        const fireCollapseEvent = hooks.useCustomEvent<unknown>('proCardCollapse');
        const onCollapse = (e: any) => {
            fireCollapseEvent({});
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <ProCard
        className={reactClassName}
        style={reactStyle}
        title={title}
        subTitle={subTitle}
        tooltip={tooltip}
        headStyle={headStyle}
        bodyStyle={bodyStyle}
        extra={extra}
        layout={layout}
        loading={loading}
        colSpan={colSpan}
        gutter={gutter}
        split={split}
        type={type}
        size={size}
        actions={actions}
        direction={direction}
        wrap={wrap}
        bordered={bordered}
        ghost={ghost}
        headerBordered={headerBordered}
        collapsed={collapsed}
        collapsible={collapsible}
        collapsibleIconRender={collapsibleIconRender}
        defaultCollapsed={defaultCollapsed}
        tabs={tabs}
        // reactNode
        // event
        onCollapse={onCollapse}>
        {contentWrapper}
        </ProCard>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-pro-card', AntdProCardElement);
