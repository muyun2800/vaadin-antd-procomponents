import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { StatisticCard } from '@ant-design/pro-components';
const { Statistic } = StatisticCard;
import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';

class AntdStatisticCardElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [title, setTitle] = hooks.useState<string>('title');
        const [extra, setExtra] = hooks.useState<string>('extra');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [bordered, setBordered] = hooks.useState<boolean>('bordered');

        const [chartPlacement, setChartPlacement] = hooks.useState<any>('chartPlacement');
        // 内容包装器
        // const contentWrapper = hooks.useContent('contentWrapper');

        // chart
        const [hasChart, setHasChart] = hooks.useState<boolean>('hasChart');
        const chart = hasChart == true ? hooks.useContent('chartWrapper') : null;
        // footer
        const [hasFooter, setHasFooter] = hooks.useState<boolean>('hasFooter');
        const footer = hasFooter == true ? hooks.useContent('footerWrapper') : null;

        const [statistic, setStatistic] = hooks.useState<any>('statistic');
        //const statisticWrapper = hooks.useContent('statisticWrapper');
        //console.log('statistic', statistic);
        if (statistic != null || statistic != undefined) {
            //console.log('statistic.title', statistic.title);
            if (statistic.hasDescription == true) {
                // 创建wrapper
                const descriptionWrapper = hooks.useContent('descriptionWrapper');
                statistic.description = descriptionWrapper;
            }
        }
        // event
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <StatisticCard
        className={reactClassName}
        style={reactStyle}
        title={title}
        extra={extra}
        loading={loading}
        bordered={bordered}
        statistic={statistic}
        chartPlacement={chartPlacement}
        // reactNode
        chart={chart}
        footer={footer}

        // event
        ></StatisticCard>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-pro-statistic-card', AntdStatisticCardElement);
