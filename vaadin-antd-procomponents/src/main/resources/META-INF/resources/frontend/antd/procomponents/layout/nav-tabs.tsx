import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { Tabs, Dropdown, TabsProps, ConfigProvider } from 'antd';
import * as AllIcons from '@ant-design/icons';
import { isNil } from 'lodash-es';
import { JSX } from 'react/jsx-runtime';
import { SizeType } from 'antd/es/config-provider/SizeContext';
import { TabsType } from 'antd/es/tabs';
import { useThemeStore } from '../common/store/theme-store';

class AntdNavTabsElement extends ReactAdapterElement {
    protected override render(hooks: RenderHooks): ReactElement | null {
        const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
        const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

        const [activeKey, setActiveKey] = hooks.useState<string>('activeKey');
        const [animated, setAnimated] = hooks.useState<boolean>('animated');
        const [centered, setCentered] = hooks.useState<boolean>('centered');
        const [defaultActiveKey, setDefaultActiveKey] = hooks.useState<string>('defaultActiveKey');
        const [hideAdd, setHideAdd] = hooks.useState<boolean>('hideAdd');
        const [indicator, setIndicator] = hooks.useState<any>('indicator');
        const [items, setItems] = hooks.useState<any>('items');
        const [more, setMore] = hooks.useState<any>('more');
        const [popupClassName, setPopupClassName] = hooks.useState<string>('popupClassName');
        // const [renderTabBar, setRenderTabBar] = hooks.useState<string>('renderTabBar');
        const [size, setSize] = hooks.useState<SizeType>('size');
        const [tabBarGutter, setTabBarGutter] = hooks.useState<number>('tabBarGutter');
        const [tabBarStyle, setTabBarStyle] = hooks.useState<React.CSSProperties>('tabBarStyle');
        const [tabPosition, setTabPosition] = hooks.useState<any>('tabPosition');
        //  const [ destroyOnHidden, setDestroyOnHidden] = hooks.useState<boolean>('destroyOnHidden');
        const [type, setType] = hooks.useState<TabsType>('type');

        // addIcon
        const [hasAddIcon, setHasAddIcon] = hooks.useState<boolean>('hasAddIcon');
        const addIcon = hasAddIcon == true ? hooks.useContent('addIconWrapper') : null;
        // removeIcon
        const [hasRemoveIcon, setHasRemoveIcon] = hooks.useState<boolean>('hasRemoveIcon');
        const removeIcon = hasRemoveIcon == true ? hooks.useContent('removeIconWrapper') : null;
        // tabBarExtraContent
        const [hasTabBarExtraContent, setHasTabBarExtraContent] = hooks.useState<boolean>('hasTabBarExtraContent');
        const tabBarExtraContent = hasTabBarExtraContent == true ? hooks.useContent('tabBarExtraContentWrapper') : null;

        // event

        // const fireTabClickEvent = hooks.useCustomEvent<unknown>('tabClick');
        //const fireTabScrollEvent = hooks.useCustomEvent<unknown>('tabScroll');

        const fireChangeEvent = hooks.useCustomEvent<unknown>('tabsChange');
        const onChange = (activeKey: string) => {
            setActiveKey(activeKey);
            fireChangeEvent(activeKey);
        };
        //
        const fireRemoveEvent = hooks.useCustomEvent<unknown>('tabsRemove');
        // 页签编辑事件（add按钮点击 和 remove按钮点击）
        const onEdit = (e: any, action: string) => {
            if (action == 'remove') {
                fireRemoveEvent({ targetKey: e });
            }
        };

        // 上下文菜单-刷新-事件
        const fireContextMenuRefreshEvent = hooks.useCustomEvent<unknown>('tabsContextMenuCloseRefresh');
        // 上下文菜单-关闭-事件
        const fireContextMenuCloseEvent = hooks.useCustomEvent<unknown>('tabsContextMenuClose');
        // 上下文菜单-关闭其它-事件
        const fireContextMenuCloseOthersEvent = hooks.useCustomEvent<unknown>('tabsContextMenuCloseOthers');
        // 上下文菜单-关闭所有-事件
        const fireContextMenuCloseAllEvent = hooks.useCustomEvent<unknown>('tabsContextMenuCloseAll');

        // 自定义tabLabel组件
        // const tabLabel = function (key: string, name: string) {

        // }

        //console.log("items", items);
        // 处理item
        if (items) {
            for (let [index, tabItem] of items.entries()) {
                // @ts-ignore 根据名字返回图标
                const Icon = AllIcons[tabItem.iconName] as any;
                if (isNil(Icon) == false) {
                tabItem.icon = <Icon />;
            }
        }
    }

    //  这个是整个tabBar栏
    //  @ts-ignore
    const renderTabBar: TabsProps['renderTabBar'] = (
    props: JSX.IntrinsicAttributes,
    DefaultTabBar: JSX.IntrinsicAttributes
    ) => {
    //console.log('props', props);
    return (
    // @ts-ignore
    <DefaultTabBar {...props}>
{(node: any) => {
//console.log(node.key);
return (
<>
<Dropdown
trigger={['contextMenu']} // 右键触发
menu={{
items: [
{
label: (
<a
onClick={() => {
fireContextMenuRefreshEvent({ targetKey: node.key });
}}>
刷新
</a>
),
key: '1',
},
{
label: (
<a
onClick={() => {
fireContextMenuCloseEvent({ targetKey: node.key });
}}>
关闭
</a>
),
key: '2',
},
{
label: (
<a
onClick={() => {
fireContextMenuCloseOthersEvent({ targetKey: node.key });
}}>
关闭其它
</a>
),
key: '3',
},
{
label: (
<a
onClick={() => {
fireContextMenuCloseAllEvent({});
}}>
关闭所有
</a>
),
key: '4',
},
],
}}>
{/* 必须有一个子元素来接收右键事件 */}
{node}
</Dropdown>
</>
);
}}
</DefaultTabBar>
);
};
const globalTheme = useThemeStore((state: any) => state.theme);

return (
<ConfigProvider theme={globalTheme}>
<Tabs
className={reactClassName}
style={reactStyle}
rootClassName="my-custom-tabs"
activeKey={activeKey}
animated={animated}
centered={centered}
defaultActiveKey={defaultActiveKey}
hideAdd={hideAdd}
indicator={indicator}
items={items}
more={more}
popupClassName={popupClassName}
renderTabBar={renderTabBar}
size={size}
tabBarGutter={tabBarGutter}
tabBarStyle={tabBarStyle}
tabPosition={tabPosition}
//destroyOnHidden = { destroyOnHidden }
type={type}
// reactNode
addIcon={addIcon}
removeIcon={removeIcon}
tabBarExtraContent={tabBarExtraContent}
// event
onChange={onChange}
onEdit={onEdit}

// onTabClick={(e) => fireTabClickEvent()}
//  onTabScroll={(e) => fireTabScrollEvent()}
></Tabs>
</ConfigProvider>
);
}
}

customElements.define('antd-nav-tabs', AntdNavTabsElement);
