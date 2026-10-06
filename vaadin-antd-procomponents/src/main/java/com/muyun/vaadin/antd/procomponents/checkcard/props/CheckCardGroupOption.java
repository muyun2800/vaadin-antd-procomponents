
package com.muyun.vaadin.antd.procomponents.checkcard.props;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.vaadin.flow.component.Component;

import cn.hutool.core.lang.func.VoidFunc1;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * CheckCardGroup 的可选项配置。
 * <p>
 * 对应 Ant Design Pro Components CheckCardGroup 的 {@code options} 数组项， 用于声明单个可选卡片的标题、值、描述、头像、封面、失效状态以及选中变化回调。
 * <p>
 * 通过 Lombok 的 {@code @Data} 与 {@code @Accessors(chain = true)} 提供链式 setter， 序列化时忽略值为 null 的字段。
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class CheckCardGroupOption {
    /**
     * 卡片标题。
     */
    String title;
    /**
     * 选项值，作为选中标识。
     */
    String value;
    /**
     * 卡片描述。
     */
    String description;
    /**
     * 卡片尺寸，可选值：{@code default}、{@code small}、{@code large}。
     */
    String size;
    /**
     * 是否包含头像组件（内部状态，序列化时用于控制 avatar 渲染）。
     */
    private Boolean hasAvatar;
    /**
     * 头像组件，不参与 JSON 序列化，由 CheckCardGroup 挂载到内容元素。
     */
    @JsonIgnore
    public Component avatarComponent;

    /**
     * 卡片封面。注意：使用封面后 title、description 和 avatar 将失效。
     */
    String cover;

    /**
     * 是否失效。
     */
    Boolean disabled;

    /**
     * 选中变化回调，入参为当前选中状态，不参与 JSON 序列化。
     */
    @JsonIgnore
    VoidFunc1<Boolean> onChange;

    /**
     * 默认构造函数。
     */
    public CheckCardGroupOption() {}

    /**
     * 构造带标题、描述和值的选项。
     *
     * @param title 卡片标题
     * @param description 卡片描述
     * @param value 选项值
     */
    public CheckCardGroupOption(String title, String description, String value) {
        this.setTitle(title);
        this.setDescription(description);
        this.setValue(value);
    }

    /**
     * 设置头像为自定义组件。
     * <p>
     * 会同步标记 {@code hasAvatar} 为 true，由 CheckCardGroup 将组件挂载到内容元素。
     *
     * @param component 头像组件
     * @return 当前选项实例，支持链式调用
     */
    public CheckCardGroupOption setAvatar(Component component) {
        this.hasAvatar = true;
        this.avatarComponent = component;
        return this;
    }

}
