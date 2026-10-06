import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement, useState } from 'react';
import { SettingDrawer } from '@ant-design/pro-components';
import { ConfigProvider } from 'antd';

import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';

class AntdSettingDrawerElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        //const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        //const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [collapse, setCollapse] = hooks.useState<boolean>('collapse');
        const [settings, setSettings] = hooks.useState<any>('settings');

        const [hideHintAlert, setHideHintAlert] = hooks.useState<boolean>('hideHintAlert');
        const [hideCopyButton, setHideCopyButton] = hooks.useState<boolean>('hideCopyButton');
        const [disableUrlParams, setDisableUrlParams] = hooks.useState<boolean>('disableUrlParams');
        const [enableDarkTheme, setEnableDarkTheme] = hooks.useState<boolean>('enableDarkTheme');
        const [colorList, setColorList] = hooks.useState<any>('colorList');

        // event
        const fireCollapseChangeEvent = hooks.useCustomEvent<unknown>('settingDrawerCollapseChange');
        const onCollapseChange = (collapse: boolean) => {
            setCollapse(collapse);
            fireCollapseChangeEvent(collapse);
        };
        const fireSettingChangeEvent = hooks.useCustomEvent<unknown>('settingDrawerSettingChange');
        const onSettingChange = (settings: any) => {
            //console.log('settings: ', settings);
            setSettings(settings);
            fireSettingChangeEvent(settings);
        };
        const globalLocale = useLocaleStore((state: any) => state.locale);
        const globalTheme = useThemeStore((state: any) => state.theme);

        return (
        <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <SettingDrawer
        // 没有 className和styles属性
        //className={reactClassName}
        //style={reactStyle}
        collapse={collapse}
        settings={settings}
        hideHintAlert={hideHintAlert}
        hideCopyButton={hideCopyButton}
        disableUrlParams={disableUrlParams}
        enableDarkTheme={enableDarkTheme}
        colorList={colorList}
        onCollapseChange={onCollapseChange}
        onSettingChange={onSettingChange}></SettingDrawer>
        </ConfigProvider>
        );
    }
}

customElements.define('antd-setting-drawer', AntdSettingDrawerElement);
