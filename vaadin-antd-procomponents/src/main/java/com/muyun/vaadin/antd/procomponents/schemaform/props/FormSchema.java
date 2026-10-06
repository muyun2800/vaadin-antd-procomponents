
package com.muyun.vaadin.antd.procomponents.schemaform.props;

import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * FormSchema - 表单 Schema 定义 POJO。
 * <p>
 * 描述单个表单项的完整配置，包括字段映射、值类型、标题、校验规则、渲染方式等。 用于 {@link com.muyun.vaadin.antd.procomponents.schemaform.BetaSchemaForm} 的
 * columns 属性。
 * </p>
 *
 * @see com.muyun.vaadin.antd.procomponents.schemaform.BetaSchemaForm
 * @see <a href="https://procomponents.ant.design/components/schema-form">SchemaForm 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class FormSchema {

    /** 确定此列的唯一值，一般用于 dataIndex 重复的情况 */
    private String key;

    /** 与实体映射的 key，数组会被转化 [a,b] => Entity.a.b */
    private String dataIndex;

    /** 数据的渲染方式，可通过 valueType 指定不同的渲染组件 */
    private String valueType;

    /** 标题内容，在 Form 中作为 label */
    private String title;

    /** 列宽度 */
    private String width;

    /** 标题旁边的提示信息，鼠标悬浮后展示 */
    private String tooltip;

    /** 值枚举配置（JSON 字符串），支持 object 和 Map，Map 支持其他基础类型作为 key */
    private String valueEnum;

    /** 传给渲染组件的 props（JSON 字符串） */
    private String fieldProps;

    /** 传递给 Form.Item 的配置 */
    private FormItemProps formItemProps;

    /** 设置到 ProField 上面的 props（JSON 字符串），内部属性 */
    private String proFieldProps;

    /** 修改数据后的值会被 valueType 定义的渲染组件消费 */
    private Integer renderText;

    /** 自定义只读模式的 DOM，仅管理只读模式，编辑模式需使用 renderFormItem */
    private String render;

    /** 自定义编辑模式，返回 ReactNode，会自动包裹 value 和 onChange */
    private String renderFormItem;

    /** 从远程请求网络数据，一般用于选择类组件 */
    private String request;

    /** 额外传递给 request 的参数，变化会引起 request 重新请求数据 */
    private String params;

    /** 所依赖的 values 变化后触发 renderFormItem、fieldProps、formItemProps 重新执行 */
    private Integer dependencies;

    /** 在 Descriptions 中隐藏 */
    private Boolean hideInDescriptions;

    /** 在 Form 中隐藏 */
    private Boolean hideInForm;

    /** 在 Table 中隐藏 */
    private Boolean hideInTable;

    /** 在 Table 的查询表格中隐藏 */
    private Boolean hideInSearch;

    /** 嵌套子项，valueType 为 dependency 时使用函数形式 */
    private List<FormSchema> columns;

    /** 栅格列属性，在开启 grid 模式时传递给 Col */
    private ColProps colProps;

    /** 栅格行属性，开启栅格化模式时传递给 Row（JSON 字符串） */
    private String rowProps;

    /** 初始值 */
    private String initialValue;

    /**
     * Form.Item 配置属性。 用于传递表单校验规则等 Form.Item 级别的配置。
     */
    @Data
    @Accessors(chain = true)
    @JsonInclude(value = JsonInclude.Include.NON_NULL)
    public static class FormItemProps {

        /** 表单项校验规则列表 */
        private List<Rule> rules;

        /**
         * 设置校验规则（可变参数形式）。
         *
         * @param rules 校验规则
         * @return 当前实例
         */
        public FormItemProps setRules(Rule... rules) {
            return this.setRules(Arrays.stream(rules).toList());
        }

        /**
         * 设置校验规则（List 形式）。
         *
         * @param rules 校验规则列表
         * @return 当前实例
         */
        public FormItemProps setRules(List<Rule> rules) {
            this.rules = rules;
            return this;
        }

    }

    /**
     * 栅格列属性 POJO。 在开启 grid 模式时传递给 Ant Design 的 Col 组件。
     */
    @Data
    @Accessors(chain = true)
    @JsonInclude(value = JsonInclude.Include.NON_NULL)
    public static class ColProps {

        /** 超小屏幕响应式列宽 */
        Integer xs;

        /** 中等屏幕响应式列宽 */
        Integer md;
    }

    /**
     * 表单校验规则 POJO。 定义单个校验规则，包含错误提示消息和是否必填。
     */
    @Data
    @Accessors(chain = true)
    @JsonInclude(value = JsonInclude.Include.NON_NULL)
    public static class Rule {

        /** 校验失败的错误提示消息 */
        String message;

        /** 是否为必填 */
        Boolean required;

        /** 创建空规则 */
        public Rule() {}

        /**
         * 创建校验规则。
         *
         * @param message 校验失败提示消息
         * @param required 是否必填
         */
        public Rule(String message, Boolean required) {
            this.message = message;
            this.required = required;
        }

    }
}
