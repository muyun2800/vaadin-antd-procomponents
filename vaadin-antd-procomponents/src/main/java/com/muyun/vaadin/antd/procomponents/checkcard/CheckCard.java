
package com.muyun.vaadin.antd.procomponents.checkcard;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.procomponents.checkcard.event.CheckCardChangeEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.dom.Element;

/**
 * CheckCard 可选择卡片组件。
 * <p>
 * 基于 Ant Design Pro Components 的 CheckCard，是一张可点击选中的卡片， 常用于展示带标题、描述、头像、封面等信息的可选项。既可以单独使用，也可以作为 {@link CheckCardGroup}
 * 的子项使用。
 *
 * @see <a href="https://procomponents.ant.design/components/check-card">CheckCard 官方文档</a>
 */
@JsModule(value = "./antd/procomponents/checkcard/check-card.tsx")
@Tag(value = "antd-check-card")
public class CheckCard extends BaseAntdComponent<CheckCard> {

    /**
     * 默认构造函数。
     */
    public CheckCard() {}

    /**
     * 构造带标题、描述和值的 CheckCard。
     *
     * @param title 卡片标题
     * @param description 卡片描述文本
     * @param value 选项值
     */
    public CheckCard(String title, String description, String value) {
        this.setTitle(title);
        this.setDescriptionText(description);
        this.setValue(value);
    }

    /**
     * 获取当前是否选中（受控属性）。
     *
     * @return 当前是否选中
     */
    public Boolean getChecked() {
        return this.getState("checked", Boolean.class);
    }

    /**
     * 设置当前是否选中，为受控属性。
     *
     * @param checked 是否选中
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setChecked(Boolean checked) {
        this.setState("checked", checked);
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
    public CheckCard setBordered(Boolean bordered) {
        this.setState("bordered", bordered);
        return this;
    }

    /**
     * 获取选项值。
     *
     * @return 选项值
     */
    public String getValue() {
        return this.getState("value", String.class);
    }

    /**
     * 设置选项值。
     *
     * @param value 选项值
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setValue(String value) {
        this.setState("value", value);
        return this;
    }

    /**
     * 获取初始是否选中（非受控）。
     *
     * @return 初始是否选中
     */
    public Boolean getDefaultChecked() {
        return this.getState("defaultChecked", Boolean.class);
    }

    /**
     * 设置初始是否选中，为非受控属性。
     *
     * @param defaultChecked 初始是否选中
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setDefaultChecked(Boolean defaultChecked) {
        this.setState("defaultChecked", defaultChecked);
        return this;
    }

    /**
     * 获取是否处于失效状态。
     *
     * @return 是否失效
     */
    public Boolean getDisabled() {
        return this.getState("disabled", Boolean.class);
    }

    /**
     * 设置失效状态。
     *
     * @param disabled 是否失效
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setDisabled(Boolean disabled) {
        this.setState("disabled", disabled);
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
    public CheckCard setSize(String size) {
        this.setState("size", size);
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
    public CheckCard setLoading(Boolean loading) {
        this.setState("loading", loading);
        return this;
    }

    /**
     * 获取卡片标题。
     *
     * @return 卡片标题
     */
    public String getTitle() {
        return this.getState("title", String.class);
    }

    /**
     * 设置卡片标题。
     *
     * @param title 标题
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setTitle(String title) {
        this.setState("title", title);
        return this;
    }

    /**
     * 获取选项元素的图片地址。
     *
     * @return 头像图片地址
     */
    public String getAvatar() {
        return this.getState("avatar", String.class);
    }

    /**
     * 设置选项元素的图片地址。
     *
     * @param avatar 头像图片地址
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setAvatar(String avatar) {
        this.setState("avatar", avatar);
        return this;
    }

    /**
     * 获取右上角动作区域内容。
     *
     * @return 动作区域内容
     */
    public String getExtra() {
        return this.getState("extra", String.class);
    }

    /**
     * 设置右上角动作区域内容。
     *
     * @param extra 动作区域内容
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setExtra(String extra) {
        this.setState("extra", extra);
        return this;
    }

    /**
     * 获取 React 层使用的 key 标识。
     *
     * @return key 标识
     */
    public String getKey() {
        return this.getState("key", String.class);
    }

    /**
     * 设置 React 层使用的 key 标识。
     *
     * @param key key 标识
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setKey(String key) {
        this.setState("key", key);
        return this;
    }

    /**
     * 标记卡片是否包含描述内容（内部状态）。
     *
     * @param hasDescription 是否包含描述
     * @return 当前组件实例，支持链式调用
     */
    private CheckCard setHasDescription(boolean hasDescription) {
        this.setState("hasDescription", hasDescription);
        return this;
    }

    /**
     * 获取描述组件。
     * <p>
     * 该方法不支持直接获取描述内容，调用将抛出异常。 请通过 {@link #setDescriptionText(String)} 或 {@link #setDescription(Component)} 设置描述。
     *
     * @return 无返回值，始终抛出异常
     * @throws UnsupportedOperationException 始终抛出
     */
    public String getDescription() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置描述文本。
     * <p>
     * 内部会通过 {@code descriptionWrapper} 内容元素承载文本内容。
     *
     * @param descriptionText 描述文本
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setDescriptionText(String descriptionText) {
        this.setHasDescription(true);
        Element descriptionWrapper = this.getContentElement("descriptionWrapper");
        descriptionWrapper.setText(descriptionText);
        return this;
    }

    /**
     * 设置描述为自定义组件。
     * <p>
     * 传入 {@code null} 时会清除描述内容。
     *
     * @param description 描述组件，可为 null
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setDescription(Component description) {
        Element descriptionWrapper = this.getContentElement("descriptionWrapper");
        if (description == null) {
            this.setHasDescription(false);
            descriptionWrapper.removeAllChildren();
        } else {
            this.setHasDescription(true);
            descriptionWrapper.removeAllChildren();
            descriptionWrapper.appendChild(description.getElement());
        }
        return this;
    }

    /**
     * 标记卡片是否包含封面内容（内部状态）。
     *
     * @param hasCover 是否包含封面
     * @return 当前组件实例，支持链式调用
     */
    private CheckCard setHasCover(boolean hasCover) {
        this.setState("hasCover", hasCover);
        return this;
    }

    /**
     * 获取封面组件。
     * <p>
     * 该方法不支持直接获取封面内容，调用将抛出异常。 请通过 {@link #setCoverText(String)} 或 {@link #setCover(Component)} 设置封面。
     *
     * @return 无返回值，始终抛出异常
     * @throws UnsupportedOperationException 始终抛出
     */
    public String getCover() {
        throw new UnsupportedOperationException();
    }

    /**
     * 设置封面文本。
     * <p>
     * 注意：使用封面后，title、description 和 avatar 将失效。
     *
     * @param coverText 封面文本
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setCoverText(String coverText) {
        this.setHasCover(true);
        Element coverWrapper = this.getContentElement("coverWrapper");
        coverWrapper.setText(coverText);
        return this;
    }

    /**
     * 设置封面为自定义组件。
     * <p>
     * 传入 {@code null} 时会清除封面内容。 注意：使用封面后，title、description 和 avatar 将失效。
     *
     * @param cover 封面组件，可为 null
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard setCover(Component cover) {
        Element coverWrapper = this.getContentElement("coverWrapper");
        if (cover == null) {
            this.setHasCover(false);
            coverWrapper.removeAllChildren();
        } else {
            this.setHasCover(true);
            coverWrapper.removeAllChildren();
            coverWrapper.appendChild(cover.getElement());
        }
        return this;
    }

    /**
     * 添加选中状态变化事件监听器。
     * <p>
     * 对应 CheckCard 的 {@code onChange} 回调。
     *
     * @param listener 变化事件监听器
     * @return 当前组件实例，支持链式调用
     */
    public CheckCard addChangeListener(ComponentEventListener<CheckCardChangeEvent> listener) {
        super.addListener(CheckCardChangeEvent.class, listener);
        return this;
    }
}
