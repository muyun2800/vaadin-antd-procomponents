import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { BetaSchemaForm } from '@ant-design/pro-components';

import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';

class AntdBetaSchemaFormElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [layoutType, setLayoutType] = hooks.useState<any>('layoutType');
        const [steps, setSteps] = hooks.useState<any>('steps');
        const [columns, setColumns] = hooks.useState<any>('columns');
        const [shouldUpdate, setShouldUpdate] = hooks.useState<boolean>('shouldUpdate');

        // event
        const fireFinishEvent = hooks.useCustomEvent<unknown>('betaSchemaFormFinish');
        const onFinish = (formData: unknown) => {
            fireFinishEvent(formData);
        };
        const fireResetEvent = hooks.useCustomEvent<unknown>('betaSchemaFormReset');
        const onReset = () => {
            fireResetEvent({});
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <BetaSchemaForm
        className={reactClassName}
        style={reactStyle}
        layoutType={layoutType}
        steps={steps}
        columns={columns}
        shouldUpdate={shouldUpdate}
        // reactNode
        // event
        onFinish={onFinish}
        onReset={onReset}></BetaSchemaForm>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-beta-schema-form', AntdBetaSchemaFormElement);
