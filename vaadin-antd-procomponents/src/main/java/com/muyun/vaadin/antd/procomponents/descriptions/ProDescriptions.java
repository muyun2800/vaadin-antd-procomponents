
package com.muyun.vaadin.antd.procomponents.descriptions;

import java.util.List;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.procomponents.descriptions.event.ProDescriptionsRequestErrorEvent;
import com.muyun.vaadin.antd.procomponents.descriptions.props.ProDescriptionsColumn;
import com.muyun.vaadin.antd.procomponents.descriptions.props.ProDescriptionsItem;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

/**
 * ProDescriptions 高级描述列表组件。
 * <p>
 * 基于 Ant Design Pro Components 的 ProDescriptions，在 antd Descriptions 的基础上进行了扩展， 支持请求数据、列配置、值类型渲染、可编辑等高级能力，常用于详情页的信息展示。
 *
 * @see <a href="https://procomponents.ant.design/components/descriptions">ProDescriptions 官方文档</a>
 */
@JsModule(value = "./antd/procomponents/descriptions/pro-descriptions.tsx")
@Tag(value = "antd-pro-descriptions")
public class ProDescriptions extends BaseAntdComponent<ProDescriptions> {

    /**
     * 获取标题提示信息。
     *
     * @return 提示信息文本
     */
    public String getTooltip() {
        return this.getState("tooltip", String.class);
    }

    /**
     * 设置标题提示信息。
     *
     * @param tooltip 提示信息文本
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setTooltip(String tooltip) {
        this.setState("tooltip", tooltip);
        return this;
    }

    /**
     * 获取是否处于加载状态。
     *
     * @return 是否加载中
     */
    public Boolean getLoading() {
        return this.getState("loading", Boolean.class);
    }

    /**
     * 设置加载中状态，展示 loading 占位。
     *
     * @param loading 是否加载中
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setLoading(Boolean loading) {
        this.setState("loading", loading);
        return this;
    }

    /**
     * 获取右上角自定义区域内容。
     *
     * @return 右上角自定义区域
     */
    public String getExtra() {
        return this.getState("extra", String.class);
    }

    /**
     * 设置右上角自定义区域内容。
     *
     * @param extra 右上角自定义区域
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setExtra(String extra) {
        this.setState("extra", extra);
        return this;
    }

    /**
     * 获取是否有边框。
     *
     * @return 是否有边框
     */
    public Boolean getBordered() {
        return this.getState("bordered", Boolean.class);
    }

    /**
     * 设置是否有边框。
     *
     * @param bordered 是否有边框
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setBordered(Boolean bordered) {
        this.setState("bordered", bordered);
        return this;
    }

    /**
     * 获取一行的列数。
     *
     * @return 列数
     */
    public Integer getColumn() {
        return this.getState("column", Integer.class);
    }

    /**
     * 设置一行的列数。
     *
     * @param column 列数
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setColumnCount(Integer column) {
        this.setState("column", column);
        return this;
    }

    /**
     * 获取列表尺寸。
     *
     * @return 尺寸，可选值：{@code default}、{@code middle}、{@code small}
     */
    public String getSize() {
        return this.getState("size", String.class);
    }

    /**
     * 设置列表尺寸。
     *
     * @param size 尺寸，可选值：{@code default}、{@code middle}、{@code small}
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setSize(String size) {
        this.setState("size", size);
        return this;
    }

    /**
     * 获取布局方式。
     *
     * @return 布局方式，可选值：{@code horizontal}、{@code vertical}
     */
    public String getLayout() {
        return this.getState("layout", String.class);
    }

    /**
     * 设置布局方式。
     *
     * @param layout 布局方式，可选值：{@code horizontal}、{@code vertical}
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setLayout(String layout) {
        this.setState("layout", layout);
        return this;
    }

    /**
     * 获取是否显示冒号。
     *
     * @return 是否显示冒号
     */
    public Boolean getColon() {
        return this.getState("colon", Boolean.class);
    }

    /**
     * 设置是否显示冒号。
     *
     * @param colon 是否显示冒号
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setColon(Boolean colon) {
        this.setState("colon", colon);
        return this;
    }

    /**
     * 获取可编辑配置。
     *
     * @return 可编辑配置
     */
    public String getEditable() {
        return this.getState("editable", String.class);
    }

    /**
     * 设置可编辑配置。
     *
     * @param editable 可编辑配置
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setEditable(String editable) {
        this.setState("editable", editable);
        return this;
    }

    /**
     * 设置数据源。
     *
     * @param dataSource 数据源对象
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setDataSource(Object dataSource) {
        this.setState("dataSource", dataSource);
        return this;
    }

    /**
     * 获取列配置。
     *
     * @return 列配置
     */
    public String getColumns() {
        return this.getState("columns", String.class);
    }

    /**
     * 设置列配置。
     * <p>
     * 对于配置了自定义渲染组件（{@code renderComponent}）的列， 会将其挂载到对应的 {@code renderWrapper} 内容元素中。
     *
     * @param columns 列配置列表
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setColumns(List<ProDescriptionsColumn> columns) {
        this.setState("columns", columns);
        for (ProDescriptionsColumn column : columns) {
            if (column.getRenderComponent() == null)
                continue;
            Element renderWrapper = this.getContentElement("renderWrapper-" + column.getRenderWrapperId());
            renderWrapper.removeAllChildren();
            renderWrapper.appendChild(column.getRenderComponent().getElement());
        }
        return this;
    }

    /**
     * 设置描述项配置（List 形式）。
     * <p>
     * 对于配置了自定义值组件（{@code valueComponent}）的项， 会将其挂载到对应的 {@code valueWrapper} 内容元素中。
     *
     * @param items 描述项列表
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setItems(List<ProDescriptionsItem> items) {
        this.setState("items", items);
        for (ProDescriptionsItem item : items) {
            if (item.getValueWrapperId() == null)
                continue;
            Element valueWrapper = this.getContentElement("valueWrapper-" + item.getValueWrapperId());
            valueWrapper.removeAllChildren();
            valueWrapper.appendChild(item.getValueComponent().getElement());
        }
        return this;
    }

    /**
     * 设置描述项配置（可变参数形式）。
     *
     * @param items 描述项
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setItems(ProDescriptionsItem... items) {
        return this.setItems(List.of(items));
    }

    /**
     * 标记是否包含标题内容（内部状态）。
     *
     * @param hasTitle 是否包含标题
     * @return 当前组件实例，支持链式调用
     */
    private ProDescriptions setHasTitle(boolean hasTitle) {
        this.setState("hasTitle", hasTitle);
        return this;
    }

    /**
     * 获取标题。
     * <p>
     * 该方法不支持直接获取标题，调用将抛出异常。 请通过 {@link #setTitle(String)} 或 {@link #setTitleComponent(Component)} 设置标题。
     *
     * @return 无返回值，始终抛出异常
     * @throws UnsupportedOperationException 始终抛出
     */
    public String getTitle() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置标题文本。
     *
     * @param title 标题文本
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setTitle(String title) {
        this.setHasTitle(true);
        Element titleWrapper = this.getContentElement("titleWrapper");
        titleWrapper.setText(title);
        return this;
    }

    /**
     * 设置标题为自定义组件。
     * <p>
     * 传入 {@code null} 时会清除标题内容。
     *
     * @param titleComponent 标题组件，可为 null
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions setTitleComponent(Component titleComponent) {
        Element titleWrapper = this.getContentElement("titleWrapper");
        if (titleComponent == null) {
            this.setHasTitle(false);
            titleWrapper.removeAllChildren();
        } else {
            this.setHasTitle(true);
            titleWrapper.removeAllChildren();
            titleWrapper.appendChild(titleComponent.getElement());
        }
        return this;
    }

    /**
     * 添加请求错误事件监听器。
     * <p>
     * 当 ProDescriptions 发起的数据请求发生错误时派发该事件。
     *
     * @param listener 请求错误事件监听器
     * @return 当前组件实例，支持链式调用
     */
    public ProDescriptions addRequestErrorListener(ComponentEventListener<ProDescriptionsRequestErrorEvent> listener) {
        super.addListener(ProDescriptionsRequestErrorEvent.class, listener);
        return this;
    }
}
