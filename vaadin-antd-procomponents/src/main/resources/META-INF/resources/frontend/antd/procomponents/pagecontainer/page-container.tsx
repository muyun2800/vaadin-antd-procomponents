import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { PageContainer } from '@ant-design/pro-components';
import { parseToFunction } from '../common/babel-util';

import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';

class AntdPageContainerElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [tabList, setTabList] = hooks.useState<any>('tabList');
        const [tabActiveKey, setTabActiveKey] = hooks.useState<string>('tabActiveKey');
        const [tabBarExtraContent, setTabBarExtraContent] = hooks.useState<string>('tabBarExtraContent');
        const [header, setHeader] = hooks.useState<any>('header');
        const [ghost, setGhost] = hooks.useState<boolean>('ghost');
        const [fixedHeader, setFixedHeader] = hooks.useState<boolean>('fixedHeader');
        const [affixProps, setAffixProps] = hooks.useState<any>('affixProps');
        const [waterMarkProps, setWaterMarkProps] = hooks.useState<any>('waterMarkProps');
        const [tabProps, setTabProps] = hooks.useState<any>('tabProps');
        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // content
        const [hasContent, setHasContent] = hooks.useState<boolean>('hasContent');
        const content = hasContent == true ? hooks.useContent('contentWrapper') : null;
        // extraContent
        const [hasExtraContent, setHasExtraContent] = hooks.useState<boolean>('hasExtraContent');
        const extraContent = hasExtraContent == true ? hooks.useContent('extraContentWrapper') : null;
        // footer
        const [hasFooter, setHasFooter] = hooks.useState<boolean>('hasFooter');
        const footer = hasFooter == true ? hooks.useContent('footerWrapper') : null;

        // event
        const fireTabChangeEvent = hooks.useCustomEvent<unknown>('pageContainerTabChange');
        const onTabChange = (e: unknown) => {
            fireTabChangeEvent(e);
        };

        //解析 header中的 breadcrumb.itemRender属性
        const itemRenderStr = header?.breadcrumb?.itemRender;
        //console.log('itemRenderStr:', itemRenderStr);
        if (itemRenderStr) {
            const renderFunc = parseToFunction(itemRenderStr);
            //console.log('renderStr parse to func, ok', renderFunc);
            header.breadcrumb.itemRender = renderFunc;
        }
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <PageContainer
        className={reactClassName}
        style={reactStyle}
        header={header}
        // @ts-ignore
        footer={footer}
        tabList={tabList}
        tabActiveKey={tabActiveKey}
        tabBarExtraContent={tabBarExtraContent}
        ghost={ghost}
        fixedHeader={fixedHeader}
        affixProps={affixProps}
        waterMarkProps={waterMarkProps}
        tabProps={tabProps}
        // reactNode
        content={content}
        extraContent={extraContent}
        // event
        onTabChange={onTabChange}>
        {contentWrapper}
        </PageContainer>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-page-container', AntdPageContainerElement);
