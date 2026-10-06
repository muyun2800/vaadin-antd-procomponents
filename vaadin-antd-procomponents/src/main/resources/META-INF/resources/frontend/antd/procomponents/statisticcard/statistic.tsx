import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { Statistic } from '@ant-design/pro-components';
import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';



class AntdStatisticElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [prefix, setPrefix] = hooks.useState<string>('prefix');
        const [suffix, setSuffix] = hooks.useState<string>('suffix');
        const [title, setTitle] = hooks.useState<string>('title');
        const [tip, setTip] = hooks.useState<string>('tip');
        const [value, setValue] = hooks.useState<number>('value');
        const [status, setStatus] = hooks.useState<any>('status');
        const [valueStyle, setValueStyle] = hooks.useState<any>('valueStyle');
        const [description, setDescription] = hooks.useState<any>('description');
        const [layout, setLayout] = hooks.useState<any>('layout');
        const [trend, setTrend] = hooks.useState<any>('trend');

        // icon
        const [hasIcon, setHasIcon] = hooks.useState<boolean>('hasIcon');
        const icon = hasIcon == true ? hooks.useContent('iconWrapper') : null;

        // event
        const globalTheme = useThemeStore((state: any) => state.theme);



        return (
        <ConfigProvider  theme={globalTheme}>
        <Statistic
        className={reactClassName}
        style={reactStyle}
        prefix={prefix}
        suffix={suffix}
        title={title}
        tip={tip}
        value={value}
        status={status}
        valueStyle={valueStyle}
        description={description}
        layout={layout}
        trend={trend}
        // reactNode
        icon={icon}
        // event
        ></Statistic></ConfigProvider>
        );
    }
}

customElements.define('antd-pro-statistic', AntdStatisticElement);
