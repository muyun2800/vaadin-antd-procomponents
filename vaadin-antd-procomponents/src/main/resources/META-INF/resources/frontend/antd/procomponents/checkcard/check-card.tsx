import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import { CheckCard } from '@ant-design/pro-components';

import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';

class AntdCheckCardElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [checked, setChecked] = hooks.useState<boolean>('checked');
        const [bordered, setBordered] = hooks.useState<boolean>('bordered');
        const [value, setValue] = hooks.useState<string>('value');
        const [defaultChecked, setDefaultChecked] = hooks.useState<boolean>('defaultChecked');
        const [disabled, setDisabled] = hooks.useState<boolean>('disabled');
        const [size, setSize] = hooks.useState<any>('size');
        const [loading, setLoading] = hooks.useState<boolean>('loading');
        const [title, setTitle] = hooks.useState<string>('title');
        const [avatar, setAvatar] = hooks.useState<string>('avatar');
        const [extra, setExtra] = hooks.useState<string>('extra');

        const [key, setKey] = hooks.useState<string>('key');

        // description
        const [hasDescription, setHasDescription] = hooks.useState<boolean>('hasDescription');
        const description = hasDescription == true ? hooks.useContent('descriptionWrapper') : null;
        // cover
        const [hasCover, setHasCover] = hooks.useState<boolean>('hasCover');
        const cover = hasCover == true ? hooks.useContent('coverWrapper') : null;

        // event
        const fireChangeEvent = hooks.useCustomEvent<unknown>('checkCardChange');
        const onChange = (checked: boolean) => {
            fireChangeEvent(checked);
        };
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider theme={globalTheme}>
        <CheckCard
        className={reactClassName}
        style={reactStyle}
        key={key}
        checked={checked}
        bordered={bordered}
        value={value}
        defaultChecked={defaultChecked}
        disabled={disabled}
        size={size}
        loading={loading}
        title={title}
        avatar={avatar}
        extra={extra}
        // reactNode
        description={description}
        cover={cover}
        // event
        onChange={onChange}></CheckCard>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-check-card', AntdCheckCardElement);
