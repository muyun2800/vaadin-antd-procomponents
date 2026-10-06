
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
 * ProDescriptions 描述项配置。
 * <p>
 * 对应 Ant Design Pro Components ProDescriptions 的 {@code items} 数组项， 用于声明单个描述项的标签、值类型、枚举映射、可编辑等属性。
 * <p>
 * 通过 Lombok 的 {@code @Data} 与 {@code @Accessors(chain = true)} 提供链式 setter， 序列化时忽略值为 null 的字段。
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ProDescriptionsItem {

    /**
     * 描述项标签。
     */
    private String label;

    /**
     * 标签提示信息。
     */
    private String tooltip;

    /**
     * 是否显示省略号。
     */
    private Boolean ellipsis;

    /**
     * 是否可复制。
     */
    private Boolean copyable;

    /**
     * 占用的列数。
     */
    private Integer span;

    /**
     * 值类型，如 {@code text}、{@code select}、{@code date} 等，决定值的渲染方式。
     */
    private String valueType;

    /**
     * 值枚举映射，key 为原始值，value 为对应的显示配置（文本、颜色、状态等）。
     */
    private Map<String, ValueEnumType> valueEnum;

    /**
     * 数据索引，对应数据源中的字段名。
     */
    private String dataIndex;

    /**
     * 自定义渲染文本。
     */
    private String renderText;

    /**
     * 是否可编辑。
     */
    private Boolean editable;

    /**
     * 子内容，通常为描述项的值。
     */
    private Object children;

    /**
     * 值组件的包裹元素 ID，用于挂载自定义值组件，不参与 JSON 序列化。
     */
    private String valueWrapperId;
    /**
     * 自定义值组件，由 ProDescriptions 挂载到 valueWrapper 内容元素，不参与 JSON 序列化。
     */
    @JsonIgnore
    private Component valueComponent;

    /**
     * 设置描述项的值。
     *
     * @param value 值
     * @return 当前选项实例，支持链式调用
     */
    public ProDescriptionsItem setValue(Object value) {
        this.children = value;
        return this;
    }

    /**
     * 设置自定义值组件。
     * <p>
     * 会生成唯一的 {@code valueWrapperId}，由 ProDescriptions 将组件挂载到内容元素。
     *
     * @param valueComponent 值组件
     * @return 当前选项实例，支持链式调用
     */
    public ProDescriptionsItem setValueComponent(Component valueComponent) {
        this.valueWrapperId = RandomUtil.randomNumbers(10);
        this.valueComponent = valueComponent;
        return this;
    }

}
