
package com.muyun.vaadin.antd.procomponents.common;

import com.vaadin.flow.component.dependency.NpmPackage;
import com.vaadin.flow.component.react.ReactAdapterComponent;

/**
 * NPM 依赖配置类。
 * <p>
 * 通过 {@link NpmPackage.Container} 声明 vaadin-antd-procomponents 所需的前端依赖及其版本， Vaadin 会在构建时自动安装这些 npm 包。继承
 * {@link ReactAdapterComponent} 以获得 React 适配能力。
 * <p>
 * 当前依赖包括：
 * <ul>
 * <li>{@code @ant-design/pro-components} - Ant Design Pro 组件库</li>
 * <li>{@code antd} - Ant Design 基础组件库</li>
 * <li>{@code @ant-design/icons} - Ant Design 图标库</li>
 * <li>{@code antd-style} - Ant Design 样式方案</li>
 * <li>{@code lodash-es} - 工具函数库</li>
 * <li>{@code zustand} - 轻量级状态管理</li>
 * <li>{@code sucrase} - JSX/TS 转译工具</li>
 * </ul>
 */
@NpmPackage.Container(
    value = {
        @NpmPackage(value = "@ant-design/pro-components", version = "2.8.7"),
        @NpmPackage(value = "sucrase", version = "3.35.1"),
        @NpmPackage(value = "antd", version = "5.24.8"),
        @NpmPackage(value = "@ant-design/icons", version = "5.6.1"),
        @NpmPackage(value = "antd-style", version = "3.7.1"),
        @NpmPackage(value = "lodash-es", version = "4.17.23"),
        @NpmPackage(value = "zustand", version = "5.0.15")})
public class NpmConfig extends ReactAdapterComponent {}
