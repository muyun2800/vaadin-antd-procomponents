
package com.muyun.vaadin.antd.procomponents.skeleton;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * ProSkeleton 骨架屏组件，用于在数据加载过程中显示占位内容，提升用户体验。
 * <p>
 * 支持多种类型（list、result、descriptions），可配置动态效果、页面头部、统计信息、列表、操作栏等骨架屏样式。
 * </p>
 *
 * @see <a href="https://procomponents.ant.design/components/skeleton">Ant Design Pro - ProSkeleton 骨架屏</a>
 */
@JsModule(value = "./antd/procomponents/skeleton/pro-skeleton.tsx")
@Tag(value = "antd-pro-skeleton")
public class ProSkeleton
    extends BaseAntdComponent<ProSkeleton> {

    /**
     * 获取骨架屏的类型。
     *
     * @return 骨架屏类型，可选值为 'list'、'result'、'descriptions'，默认为 'list'
     */
    public String getType() {
        return this.getState("type", String.class);
    }

    /**
     * 设置骨架屏的类型。
     *
     * @param type 骨架屏类型，可选值为 'list'、'result'、'descriptions'，默认为 'list'
     * @return 当前组件实例，支持链式调用
     */
    public ProSkeleton setType(String type) {
        this.setState("type", type);
        return this;
    }

    /**
     * 获取是否显示动态效果。
     *
     * @return 是否显示动态效果，默认为 true
     */
    public Boolean getActive() {
        return this.getState("active", Boolean.class);
    }

    /**
     * 设置是否显示动态效果。
     *
     * @param active 是否显示动态效果，默认为 true
     * @return 当前组件实例，支持链式调用
     */
    public ProSkeleton setActive(Boolean active) {
        this.setState("active", active);
        return this;
    }

    /**
     * 获取是否显示页面头部（pageHeader）的骨架屏。
     *
     * @return 页面头部骨架屏配置，仅在 descriptions 和 list 类型下有效
     */
    public String getPageHeader() {
        return this.getState("pageHeader", String.class);
    }

    /**
     * 设置是否显示页面头部（pageHeader）的骨架屏。
     *
     * @param pageHeader 是否显示页面头部骨架屏，仅在 descriptions 和 list 类型下有效
     * @return 当前组件实例，支持链式调用
     */
    public ProSkeleton setPageHeader(String pageHeader) {
        this.setState("pageHeader", pageHeader);
        return this;
    }

    /**
     * 获取统计信息骨架屏的数量。
     *
     * @return 统计信息骨架屏的数量
     */
    public Double getStatistic() {
        return this.getState("statistic", Double.class);
    }

    /**
     * 设置统计信息骨架屏的数量。
     *
     * @param statistic 统计信息骨架屏的数量
     * @return 当前组件实例，支持链式调用
     */
    public ProSkeleton setStatistic(Number statistic) {
        this.setState("statistic", statistic);
        return this;
    }

    /**
     * 获取列表骨架屏的数量。
     *
     * @return 列表骨架屏的数量
     */
    public Double getList() {
        return this.getState("list", Double.class);
    }

    /**
     * 设置列表骨架屏的数量。
     *
     * @param list 列表骨架屏的数量，用于控制显示的列表项数量
     * @return 当前组件实例，支持链式调用
     */
    public ProSkeleton setList(Number list) {
        this.setState("list", list);
        return this;
    }

    /**
     * 获取是否显示列表操作栏骨架屏。
     *
     * @return 是否显示列表操作栏骨架屏
     */
    public Boolean getToolbar() {
        return this.getState("toolbar", Boolean.class);
    }

    /**
     * 设置是否显示列表操作栏骨架屏。
     *
     * @param toolbar 是否显示列表操作栏骨架屏
     * @return 当前组件实例，支持链式调用
     */
    public ProSkeleton setToolbar(Boolean toolbar) {
        this.setState("toolbar", toolbar);
        return this;
    }

    /**
     * 获取自定义 mode=update 或 edit 下的 DOM 表现。
     *
     * @return 自定义渲染表单项的配置
     */
    public String getRenderFormItem() {
        return this.getState("renderFormItem", String.class);
    }

    /**
     * 设置自定义 mode=update 或 edit 下的 DOM 表现。
     *
     * @param renderFormItem 自定义渲染表单项的配置，用于控制编辑模式下的 DOM 表现
     * @return 当前组件实例，支持链式调用
     */
    public ProSkeleton setRenderFormItem(String renderFormItem) {
        this.setState("renderFormItem", renderFormItem);
        return this;
    }

    /**
     * 获取自定义 mode=read 下的 DOM 表现。
     *
     * @return 自定义渲染的配置
     */
    public String getRender() {
        return this.getState("render", String.class);
    }

    /**
     * 设置自定义 mode=read 下的 DOM 表现。
     *
     * @param render 自定义渲染的配置，用于控制只读模式下的 DOM 表现
     * @return 当前组件实例，支持链式调用
     */
    public ProSkeleton setRender(String render) {
        this.setState("render", render);
        return this;
    }
}
