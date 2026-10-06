
package com.muyun.vaadin.antd.procomponents.checkcard;

import java.util.List;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.common.HasChildren;
import com.muyun.vaadin.antd.procomponents.checkcard.event.CheckCardGroupChangeEvent;
import com.muyun.vaadin.antd.procomponents.checkcard.event.CheckCardOptionChangeEvent;
import com.muyun.vaadin.antd.procomponents.checkcard.props.CheckCardGroupOption;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

import cn.hutool.core.lang.func.VoidFunc1;

/**
 * CheckCardGroup 可选择卡片组组件。
 * <p>
 * 基于 Ant Design Pro Components 的 CheckCardGroup，用于管理一组 {@link CheckCard}， 支持单选/多选、整体失效、加载占位、通过 options 配置可选项等能力。
 *
 * @see <a href="https://procomponents.ant.design/components/check-card">CheckCard 官方文档</a>
 */
@JsModule(value = "./antd/procomponents/checkcard/check-card-group.tsx")
@Tag(value = "antd-check-card-group")
public class CheckCardGroup extends BaseAntdComponent<CheckCardGroup> implements HasChildren<CheckCardGroup> {
    /**
     * 当前配置的可选项列表，用于分发各选项的 onChange 回调。
     */
    private transient List<CheckCardGroupOption> options;

    /**
     * 默认构造函数。
     * <p>
     * 默认关闭多选模式，并注册选项变化事件监听器， 用于将子选项的选中状态回调分发给对应 {@link CheckCardGroupOption} 的 onChange。
     */
    public CheckCardGroup() {
        this.setMultiple(false);
        super.addListener(CheckCardOptionChangeEvent.class, event -> {
            for (int i = 0; i < this.options.size(); ++i) {
                if (i != event.getIndex())
                    continue;
                VoidFunc1<Boolean> callback = this.options.get(i).getOnChange();
                try {
                    if (callback == null)
                        continue;
                    callback.call(event.getChecked());
                    continue;
                } catch (Exception exp) {
                    exp.printStackTrace();
                }
            }
        });
    }

    /**
     * 获取是否多选。
     *
     * @return 是否多选
     */
    public Boolean getMultiple() {
        return this.getState("multiple", Boolean.class);
    }

    /**
     * 设置是否多选。
     *
     * @param multiple 是否多选
     * @return 当前组件实例，支持链式调用
     */
    public CheckCardGroup setMultiple(Boolean multiple) {
        this.setState("multiple", multiple);
        return this;
    }

    /**
     * 获取是否显示边框。
     *
     * @return 是否显示边框，默认 true
     */
    public Boolean getBordered() {
        return this.getState("bordered", Boolean.class);
    }

    /**
     * 设置是否显示边框。
     *
     * @param bordered 是否显示边框
     * @return 当前组件实例，支持链式调用
     */
    public CheckCardGroup setBordered(Boolean bordered) {
        this.setState("bordered", bordered);
        return this;
    }

    /**
     * 获取默认选中的选项值。
     *
     * @return 默认选中的值
     */
    public String getDefaultValue() {
        return this.getState("defaultValue", String.class);
    }

    /**
     * 设置默认选中的选项值。
     *
     * @param defaultValue 默认选中的值
     * @return 当前组件实例，支持链式调用
     */
    public CheckCardGroup setDefaultValue(String defaultValue) {
        this.setState("defaultValue", defaultValue);
        return this;
    }

    /**
     * 获取整组是否失效。
     *
     * @return 是否整组失效
     */
    public Boolean getDisabled() {
        return this.getState("disabled", Boolean.class);
    }

    /**
     * 设置整组失效。
     *
     * @param disabled 是否整组失效
     * @return 当前组件实例，支持链式调用
     */
    public CheckCardGroup setDisabled(Boolean disabled) {
        this.setState("disabled", disabled);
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
    public CheckCardGroup setLoading(Boolean loading) {
        this.setState("loading", loading);
        return this;
    }

    /**
     * 获取可选项配置。
     * <p>
     * 注意：返回值类型与属性实际类型不一致，建议使用 {@link #setOptions(List)} 配置可选项。
     *
     * @return 可选项配置
     */
    public Boolean getOptions() {
        return this.getState("options", Boolean.class);
    }

    /**
     * 设置可选项列表。
     * <p>
     * 对于配置了头像组件（{@code avatarComponent}）的选项， 会将其挂载到 {@code avatarWrapper} 内容元素中。
     *
     * @param options 可选项列表
     * @return 当前组件实例，支持链式调用
     */
    public CheckCardGroup setOptions(List<CheckCardGroupOption> options) {
        for (CheckCardGroupOption option : options) {
            if (option.getAvatarComponent() == null)
                continue;
            Element avatarWrapper = this.getContentElement("avatarWrapper");
            avatarWrapper.removeAllChildren();
            avatarWrapper.appendChild(option.getAvatarComponent().getElement());
        }
        this.setState("options", options);
        this.options = options;
        return this;
    }

    /**
     * 设置可选项（可变参数形式）。
     *
     * @param options 可选项
     * @return 当前组件实例，支持链式调用
     */
    public CheckCardGroup setOptions(CheckCardGroupOption... options) {
        return this.setOptions(List.of(options));
    }

    /**
     * 获取当前选中的选项值（受控属性）。
     *
     * @return 当前选中的值
     */
    public String getValue() {
        return this.getState("value", String.class);
    }

    /**
     * 设置当前选中的选项值，为受控属性。
     *
     * @param value 选中的值
     * @return 当前组件实例，支持链式调用
     */
    public CheckCardGroup setValue(String value) {
        this.setState("value", value);
        return this;
    }

    /**
     * 获取选择框大小。
     *
     * @return 卡片尺寸，可选值：{@code default}、{@code small}、{@code large}
     */
    public String getSize() {
        return this.getState("size", String.class);
    }

    /**
     * 设置选择框大小。
     *
     * @param size 卡片尺寸，可选值：{@code default}、{@code small}、{@code large}
     * @return 当前组件实例，支持链式调用
     */
    public CheckCardGroup setSize(String size) {
        this.setState("size", size);
        return this;
    }

    /**
     * 添加选中值变化事件监听器。
     * <p>
     * 对应 CheckCardGroup 的 {@code onChange} 回调，回调参数为选中的值。
     *
     * @param listener 变化事件监听器
     * @return 当前组件实例，支持链式调用
     */
    public CheckCardGroup addChangeListener(ComponentEventListener<CheckCardGroupChangeEvent> listener) {
        super.addListener(CheckCardGroupChangeEvent.class, listener);
        return this;
    }
}
