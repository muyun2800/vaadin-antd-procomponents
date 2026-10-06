
package com.muyun.vaadin.antd.procomponents.descriptions.props;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.vaadin.flow.component.Component;

import cn.hutool.core.util.RandomUtil;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProDescriptions 列配置。
 * <p>
 * 对应 Ant Design Pro Components ProDescriptions 的 {@code columns} 数组项， 用于声明数据列的标题、数据索引、值类型、渲染方式、枚举映射等属性。
 * <p>
 * 通过 Lombok 的 {@code @Data} 与 {@code @Accessors(chain = true)} 提供链式 setter， 序列化时忽略值为 null 的字段。
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ProDescriptionsColumn {

    /**
     * 列标题。
     */
    private String title;

    /**
     * 列唯一标识。
     */
    private String key;

    /**
     * 数据索引，对应数据源中的字段名。
     */
    private String dataIndex;

    /**
     * 值类型，如 {@code text}、{@code select}、{@code date} 等，决定值的渲染方式。
     */
    private String valueType;

    /**
     * 自定义渲染函数的 JS 字符串。
     */
    private String render;

    /**
     * 渲染组件的包裹元素 ID，用于挂载自定义渲染组件。
     */
    private String renderWrapperId;

    /**
     * 自定义渲染组件，由 ProDescriptions 挂载到 renderWrapper 内容元素，不参与 JSON 序列化。
     */
    @JsonIgnore
    private Component renderComponent;

    /**
     * 值枚举映射，key 为原始值，value 为对应的显示配置。
     */
    private Map<String, ValueEnumType> valueEnum;

    /**
     * 是否隐藏该列。
     */
    private boolean hide;

    /**
     * 是否为纯文本模式（不使用 valueType 渲染）。
     */
    private boolean plain;

    /**
     * 是否可复制。
     */
    private boolean copyable;

    /**
     * 是否显示省略号。
     */
    private boolean ellipsis;

    /**
     * 编辑模式，可选值：{@code edit}、{@code read}。
     */
    private String mode;

    /**
     * 子内容。
     */
    private String children;

    /**
     * 排序权重。
     */
    private Integer order;

    /**
     * 列索引。
     */
    private Integer index;

    /**
     * 设置自定义渲染组件。
     * <p>
     * 会生成唯一的 {@code renderWrapperId}，由 ProDescriptions 将组件挂载到内容元素。
     *
     * @param renderComponent 渲染组件
     * @return 当前列实例，支持链式调用
     */
    public ProDescriptionsColumn setRenderComponent(Component renderComponent) {
        this.renderWrapperId = RandomUtil.randomNumbers(10);
        this.renderComponent = renderComponent;
        return this;
    }

}
