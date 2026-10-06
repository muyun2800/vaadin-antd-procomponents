import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { ProForm } from '@ant-design/pro-components';
import { ConfigProvider, RowProps } from 'antd';
import { useThemeStore } from '../common/store/theme-store';

class AntdProFormElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [title, setTitle] = hooks.useState<any>('title');
        const [submitter, setSubmitter] = hooks.useState<any>('submitter');
        const [syncToUrl, setSyncToUrl] = hooks.useState<any>('syncToUrl');
        const [syncToInitialValues, setSyncToInitialValues] = hooks.useState<any>('syncToInitialValues');
        const [dateFormatter, setDateFormatter] = hooks.useState<any>('dateFormatter');
        const [omitNil, setOmitNil] = hooks.useState<boolean>('omitNil');
        const [params, setParams] = hooks.useState<any>('params');
        const [request, setRequest] = hooks.useState<any>('request');
        const [isKeyPressSubmit, setIsKeyPressSubmit] = hooks.useState<boolean>('isKeyPressSubmit');
        const [formRef, setFormRef] = hooks.useState<any>('formRef');
        const [autoFocusFirstInput, setAutoFocusFirstInput] = hooks.useState<boolean>('autoFocusFirstInput');
        const [grid, setGrid] = hooks.useState<boolean>('grid');
        const [rowProps, setRowProps] = hooks.useState<RowProps>('rowProps');
        // const [ (...), set(...)] = hooks.useState<string>('(...)');
        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // event
        const fireFinishEvent = hooks.useCustomEvent<unknown>('proFormFinish');
        const onFinish = (formData: unknown) => {
            fireFinishEvent(formData);
        };
        const fireResetEvent = hooks.useCustomEvent<unknown>('proFormReset');
        const onReset = () => {
            fireResetEvent({});
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <ProForm
        className={reactClassName}
        style={reactStyle}
        title={title}
        submitter={submitter}
        syncToUrl={syncToUrl}
        syncToInitialValues={syncToInitialValues}
        dateFormatter={dateFormatter}
        omitNil={omitNil}
        params={params}
        request={request}
        isKeyPressSubmit={isKeyPressSubmit}
        formRef={formRef}
        autoFocusFirstInput={autoFocusFirstInput}
        grid={grid}
        rowProps={rowProps}
        //  (...) = { (...) }
        // reactNode
        // event
        onFinish={onFinish}
        onReset={onReset}>
        {contentWrapper}
        </ProForm>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-pro-form', AntdProFormElement);
