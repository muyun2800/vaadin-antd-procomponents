import { ReactAdapterElement, RenderHooks } from '../common/ReactAdapter2';
import { ReactElement } from 'react';
import React from 'react';
import { ProLayout, SettingDrawer } from '@ant-design/pro-components';
import { isNil } from 'lodash-es';
import * as AllIcons from '@ant-design/icons';
import { useLocaleStore } from '../common/store/locale-store';
import { useThemeStore } from '../common/store/theme-store';
import { ConfigProvider } from 'antd';

class AntdProLayoutElement extends ReactAdapterElement {
  protected override render(hooks: RenderHooks): ReactElement | null {
    const [reactClassName, setReactClassName] = hooks.useState<string>('reactClassName');
    const [reactStyle, setReactStyle] = hooks.useState<React.CSSProperties>('reactStyle');

    const [logo, setLogo] = hooks.useState<string>('logo');
    const [title, setTitle] = hooks.useState<string>('title2');
    const [contentStyle, setContentStyle] = hooks.useState<React.CSSProperties>('contentStyle');
    const [layout, setLayout] = hooks.useState<any>('layout');
    const [fixSiderbar, setFixSiderbar] = hooks.useState<boolean>('fixSiderbar');
    const [collapsed, setCollapsed] = hooks.useState<boolean>('collapsed', false);
    const [avatarProps, setAvatarProps] = hooks.useState<any>('avatarProps');
    const [route, setRoute] = hooks.useState<any>('route');
    const [bgLayoutImgList, setBgLayoutImgList] = hooks.useState<any>('bgLayoutImgList');
    const [siderMenuType, setSiderMenuType] = hooks.useState<any>('siderMenuType');
    //
    const [defaultOpenKeys, setDefaultOpenKeys] = hooks.useState<any>('defaultOpenKeys');

    // 内容包装器
    const contentWrapper = hooks.useContent('contentWrapper');

    // 事件
    const fireCollapseEvent = hooks.useCustomEvent<any>('proLayoutCollapse');
    const onCollapse = (collapsed: boolean) => {
      setCollapsed(collapsed);
      fireCollapseEvent({});
    };

    const menuFooterWrapper = hooks.useContent('menuFooterWrapper');
    const menuFooterRender = (props: any) => {
      //console.log("props:", props);
      const displayValue = props?.collapsed ? 'none' : 'block';
      return <div style={{ display: displayValue }}>{menuFooterWrapper}</div>;
    };

    // 头部的操作栏， 放置一些常见的操作
    const actionBarWrapper = hooks.useContent('actionBarWrapper');
    const actionsRender = (props: any) => {
      if (props.isMobile) return [];
      return [<>{actionBarWrapper}</>];
    };

    //
    const headerTitleWrapper = hooks.useContent('headerTitleWrapper');
    const headerTitleRender = (_logo: any, _title: any, props: any) => {
      // console.log("headerTitleRender props", props);
      // @ts-ignore 调用服务端方法
      this.$server.onHeaderTitleRender({ title: title, logo: logo, collapsed: collapsed });
      return <a>{headerTitleWrapper}</a>;
    };

    // 定义菜单项单击事件
    const fireMenuItemClickEvent = hooks.useCustomEvent<any>('proLayoutMenuItemClick');
    const menuItemRender = (item: any, dom: any) => (
      <div
        onClick={() => {
          //console.log("menu item:", item);
          fireMenuItemClickEvent({ path: item.path, name: item.name, isUrl: item.isUrl });
        }}>
        {dom}
      </div>
    );

    //console.log('route:', route);
    // 处理routeItem中的图标
    if (route && route.children) {
      for (let [index, routeItem] of route?.children?.entries()) {
        // 处理render函数
        processRouteItem(routeItem);
      }
    }

    const avatarWrapper = hooks.useContent('avatarWrapper');
    const avatarRender = (props: any, dom: any) => {
      //console.log('props: ', props, ', dom: ', dom);
      // @ts-ignore 调用服务端方法
      this.$server.onAvatarRender(props);
      return <>{avatarWrapper}</>;
    };

    // 给avatarProps添加render函数
    if (avatarProps) {
      avatarProps['render'] = avatarRender;
    }
    // ----------------------------------------------- SettingDrawer 相关   ---------------------------------------------------------
    const [settings, setSettings] = hooks.useState<any>('settings');
    //console.log('proLayout settings:', settings);

    // 待整合的属性
    // const [pure, setPure] = hooks.useState<boolean>('pure');
    // const [loading, setLoading] = hooks.useState<boolean>('loading');
    // const [location, setLocation] = hooks.useState<string>('location');
    // const [appList, setAppList] = hooks.useState<string>('appList');
    // const [appListRender, setAppListRender] = hooks.useState<string>('appListRender');
    // const [contentWidth, setContentWidth] = hooks.useState<string>('contentWidth');
    // const [actionRef, setActionRef] = hooks.useState<string>('actionRef');
    // const [fixedHeader, setFixedHeader] = hooks.useState<boolean>('fixedHeader');
    // const [breakpoint, setBreakpoint] = hooks.useState<string>('breakpoint');
    // const [iconfontUrl, setIconfontUrl] = hooks.useState<string>('iconfontUrl');
    // const [locale, setLocale] = hooks.useState<string>('locale');

    // const [siderWidth, setSiderWidth] = hooks.useState<number>('siderWidth');

    // const [suppressSiderWhenMenuEmpty, setSuppressSiderWhenMenuEmpty] = hooks.useState<boolean>('suppressSiderWhenMenuEmpty');
    // const [defaultCollapsed, setDefaultCollapsed] = hooks.useState<boolean>('defaultCollapsed');
    // const [headerRender, setHeaderRender] = hooks.useState<string>('headerRender');
    // const [headerContentRender, setHeaderContentRender] = hooks.useState<string>('headerContentRender');
    // const [collapsedButtonRender, setCollapsedButtonRender] = hooks.useState<boolean>('collapsedButtonRender');
    // const [footerRender, setFooterRender] = hooks.useState<string>('footerRender');
    // const [pageTitleRender, setPageTitleRender] = hooks.useState<string>('pageTitleRender');
    // const [menuExtraRender, setMenuExtraRender] = hooks.useState<string>('menuExtraRender');
    // const [menu, setMenu] = hooks.useState<string>('menu');
    // const [menuProps, setMenuProps] = hooks.useState<string>('menuProps');
    // const [menuRender, setMenuRender] = hooks.useState<string>('menuRender');
    // const [postMenuData, setPostMenuData] = hooks.useState<string>('postMenuData');
    // const [subMenuItemRender, setSubMenuItemRender] = hooks.useState<string>('subMenuItemRender');
    // const [menuDataRender, setMenuDataRender] = hooks.useState<string>('menuDataRender');
    // const [breadcrumbRender, setBreadcrumbRender] = hooks.useState<string>('breadcrumbRender');
    // const [breadcrumbProps, setBreadcrumbProps] = hooks.useState<string>('breadcrumbProps');
    // const [disableMobile, setDisableMobile] = hooks.useState<boolean>('disableMobile');
    // const [waterMarkProps, setWaterMarkProps] = hooks.useState<string>('waterMarkProps');
    // const [token, setToken] = hooks.useState<any>('token');
    // event
    // const fireMenuHeaderClickEvent = hooks.useCustomEvent<any>('proLayoutMenuHeaderClick');
    // const onMenuHeaderClick = (e: any) => {
    //   fireMenuHeaderClickEvent();
    // };
    // const fireTopMixMenuHeaderClickEvent = hooks.useCustomEvent<any>('proLayoutTopMixMenuHeaderClick');
    // const onTopMixMenuHeaderClick = (e: any) => {
    //   fireTopMixMenuHeaderClickEvent();
    // };
    //     const firePageChangeEvent = hooks.useCustomEvent<any>('proLayoutPageChange');
    // const onPageChange = (e: any) => {
    //   firePageChangeEvent();
    // };
    // // ErrorBoundary
    // const [hasErrorBoundary, setHasErrorBoundary] = hooks.useState<boolean>('hasErrorBoundary');
    // const ErrorBoundary = (hasErrorBoundary == true ? hooks.useContent('ErrorBoundaryWrapper') : null);
    // // links
    // const [hasLinks, setHasLinks] = hooks.useState<boolean>('hasLinks');
    // const links = (hasLinks == true ? hooks.useContent('linksWrapper') : null);

    const globalLocale = useLocaleStore((state: any) => state.locale);
    const globalTheme = useThemeStore((state: any) => state.theme);

    return (
      <ConfigProvider locale={globalLocale} theme={globalTheme}>
        <ProLayout
          className={reactClassName}
          style={reactStyle}
          title={title}
          logo={logo}
          route={route}
          layout={layout}
          fixSiderbar={fixSiderbar}
          siderMenuType={siderMenuType}
          collapsed={collapsed}
          contentStyle={contentStyle}
          avatarProps={avatarProps}
          actionsRender={actionsRender}
          headerTitleRender={headerTitleRender}
          menuFooterRender={menuFooterRender}
          menuItemRender={menuItemRender}
          bgLayoutImgList={bgLayoutImgList}
          defaultOpenKeys={defaultOpenKeys}
          // event
          onCollapse={onCollapse}
          // 待整合的属性
          // contentWidth={contentWidth}
          // siderWidth={siderWidth}
          // actionRef={actionRef}
          // fixedHeader={fixedHeader}
          // breakpoint={breakpoint}
          // iconfontUrl={iconfontUrl}
          // locale={locale}
          // suppressSiderWhenMenuEmpty={suppressSiderWhenMenuEmpty}
          // defaultCollapsed={defaultCollapsed}
          // headerRender={headerRender}
          // headerContentRender={headerContentRender}
          // collapsedButtonRender={collapsedButtonRender}
          // footerRender={footerRender}
          // pageTitleRender={pageTitleRender}
          // menu={menu}
          // menuRender={menuRender}
          // menuProps={menuProps}
          // menuExtraRender={menuExtraRender}
          // menuHeaderRender={menuHeaderRender}
          // subMenuItemRender={subMenuItemRender}
          // menuDataRender={menuDataRender}
          // postMenuData={postMenuData}
          // breadcrumbRender={breadcrumbRender}
          // breadcrumbProps={breadcrumbProps}
          // disableMobile={disableMobile}
          // waterMarkProps={waterMarkProps}
          // token={token}
          // onPageChange={onPageChange}
          // pure={pure}
          // loading={loading}
          // location={location}
          // appList={appList}
          // appListRender={appListRender}
          // ErrorBoundary={ErrorBoundary}
          // links={links}
          // onMenuHeaderClick={onMenuHeaderClick}
          // onTopMixMenuHeaderClick={onTopMixMenuHeaderClick}
          // 这个要跟 SettingDrawer联动
          {...settings}>
          {contentWrapper}

          {/* //<div style={{ display: settingDrawerEnabled ? 'block' : 'none' }}> */}
          {/* <div>
          <SettingDrawer
            settings={settings}
            onSettingChange={(newSettings) => {
              setSettings(newSettings);
            }}
            disableUrlParams
          />
        </div> */}
        </ProLayout>
      </ConfigProvider>
    );
  }
}

/**
 *
 * @param routeItem
 */
function processRouteItem(routeItem: any) {
  // @ts-ignore
  const Icon = AllIcons[routeItem.icon] as any;
  if (isNil(Icon) == false) {
    routeItem.icon = <Icon />;
  }
  if (routeItem.children && routeItem.children.length) {
    routeItem.children.forEach((child: any) => processRouteItem(child));
  }
}

customElements.define('antd-pro-layout', AntdProLayoutElement);
