import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { CheckCard } from '@ant-design/pro-components';
import { isNumber } from 'lodash-es';
import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';

class AntdCheckCardGroupElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        //console.log("group render time:", Date.now());

        const [multiple, setMultiple] = hooks.useState<boolean>('multiple');
        const [bordered, setBordered] = hooks.useState<boolean>('bordered');
        const [defaultValue, setDefaultValue] = hooks.useState<string>('defaultValue');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [options, setOptions] = hooks.useState<any>('options');
        const [value, setValue] = hooks.useState<string>('value');
        const [size, setSize] = hooks.useState<any>('size');
        // 内容包装器
        const contentWrapper = hooks.useContent('contentWrapper');

        // event
        const fireChangeEvent = hooks.useCustomEvent<unknown>('checkCardGroupChange');
        const onChange = (checkedValue: unknown) => {
            fireChangeEvent(checkedValue);
        };

        // 子项处理
        if (options != null && options != undefined) {
            // 子项事件
            const fireOptionChangeEvent = hooks.useCustomEvent<unknown>('checkCardOptionChange');
            for (let [index, option] of options.entries()) {
                // 处理 avatar
                const hasAvatar = option['hasAvatar'];
                if (hasAvatar == true) {
                    option['avatar'] = hooks.useContent('avatarWrapper');
                }
                // 添加事件处理函数
                option['onChange'] = function (checked: boolean) {
                    fireOptionChangeEvent({ index: index, checked: checked });
                };
            }
        }
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <CheckCard.Group
        multiple={multiple}
        bordered={bordered}
        defaultValue={defaultValue}
        disabled={disabled}
        loading={loading}
        options={options}
        value={value}
        size={size}
        // reactNode
        // event
        onChange={onChange}
        children={contentWrapper}></CheckCard.Group>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-check-card-group', AntdCheckCardGroupElement);
