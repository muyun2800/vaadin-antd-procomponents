import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ProField } from '@ant-design/pro-components';
import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';

class AntdProFieldElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [text, setText] = hooks.useState<string>('text');
        const [valueType, setValueType] = hooks.useState<any>('valueType');
        const [mode, setMode] = hooks.useState<any>('mode');
        const [plain, setPlain] = hooks.useState<any>('plain');
        const [renderFormItem, setRenderFormItem] = hooks.useState<any>('renderFormItem');
        const [render, setRender] = hooks.useState<any>('render');

        // event
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <ProField
        className={reactClassName}
        style={reactStyle}
        text={text}
        valueType={valueType}
        mode={mode}
        plain={plain}
        renderFormItem={renderFormItem}
        render={render}
        // reactNode
        // event
        ></ProField>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-pro-field', AntdProFieldElement);
