import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import ProSkeleton from '@ant-design/pro-skeleton';
import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';

class AntdProSkeletonElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [type, setType] = hooks.useState<any>('type');
        const [active, setActive] = hooks.useState<boolean>('active');
        const [pageHeader, setPageHeader] = hooks.useState<any>('pageHeader');
        const [statistic, setStatistic] = hooks.useState<number>('statistic');
        const [list, setList] = hooks.useState<number>('list');
        const [toolbar, setToolbar] = hooks.useState<any>('toolbar');
        // const [renderFormItem, setRenderFormItem] = hooks.useState<any>('renderFormItem');
        //  const [render, setRender] = hooks.useState<string>('render');

        // event
        const globalTheme = useThemeStore((state: any) => state.theme);
        return (
        <ConfigProvider theme={globalTheme}>
        <ProSkeleton
        // 没有 className和 style属性
        // className={reactClassName}
        //style={reactStyle}
        type={type}
        active={active}
        pageHeader={pageHeader}
        statistic={statistic}
        list={list}
        toolbar={toolbar}
        //   render={render}
        // reactNode
        // event
        ></ProSkeleton>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-pro-skeleton', AntdProSkeletonElement);
