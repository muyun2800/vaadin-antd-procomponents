
package com.muyun.vaadin.antd.procomponents.schemaform;

import java.util.List;

import com.muyun.vaadin.antd.common.BaseAntdComponent;
import com.muyun.vaadin.antd.procomponents.schemaform.event.BetaSchemaFormFinishEvent;
import com.muyun.vaadin.antd.procomponents.schemaform.event.BetaSchemaFormResetEvent;
import com.muyun.vaadin.antd.procomponents.schemaform.props.FormSchema;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;

/**
 * BetaSchemaForm - Schema 表单组件。
 * <p>
 * 通过 JSON Schema 定义来动态生成表单，支持普通表单和分步表单两种布局模式。 表单结构由 {@link FormSchema} 列表驱动，每个 Schema 描述一个表单项的类型、校验规则、渲染方式等。
 * </p>
 *
 * @see FormSchema
 * @see <a href="https://procomponents.ant.design/components/schema-form">SchemaForm 官方文档</a>
 */
@JsModule(value = "./antd/procomponents/schemaform/beta-schema-form.tsx")
@Tag(value = "antd-beta-schema-form")
public class BetaSchemaForm extends BaseAntdComponent<BetaSchemaForm> {

    /**
     * 获取表单布局模式。
     *
     * @return 布局模式（ProFormLayoutType）
     */
    public String getLayoutType() {
        return this.getState("layoutType", String.class);
    }

    /**
     * 设置表单布局模式。
     *
     * @param layoutType 布局模式，如 "Form"、"ModalForm"、"StepsForm" 等
     * @return 当前实例
     */
    public BetaSchemaForm setLayoutType(String layoutType) {
        this.setState("layoutType", layoutType);
        return this;
    }

    /**
     * 获取分步表单配置（JSON 字符串）。 仅在 layoutType 为 steps 时有效。
     *
     * @return 分步表单配置
     */
    public String getSteps() {
        return this.getState("steps", String.class);
    }

    /**
     * 设置分步表单配置。 仅在 layoutType 为 steps 时有效，需要 columns 为数组形式。
     *
     * @param steps 分步表单配置（StepFormProps 数组的 JSON 字符串）
     * @return 当前实例
     */
    public BetaSchemaForm setSteps(String steps) {
        this.setState("steps", steps);
        return this;
    }

    /**
     * 获取表单列定义（JSON 字符串）。
     *
     * @return 表单列定义
     */
    public String getColumns() {
        return this.getState("columns", String.class);
    }

    /**
     * 设置表单列定义。
     * <p>
     * 普通表单使用单个 {@link FormSchema} 对象； 分步表单需使用 {@link FormSchema} 列表，每个元素对应一个步骤。
     * </p>
     *
     * @param columns 表单 Schema 定义列表
     * @return 当前实例
     */
    public BetaSchemaForm setColumns(List<FormSchema> columns) {
        this.setState("columns", columns);
        return this;
    }

    /**
     * 获取是否细粒度控制表单项重新渲染。
     *
     * @return 是否启用自动更新
     */
    public Boolean getShouldUpdate() {
        return this.getState("shouldUpdate", Boolean.class);
    }

    /**
     * 设置是否细粒度控制表单项重新渲染。
     * <p>
     * 为 {@code true} 时自动重新渲染表单项； 为 {@code false} 时不更新表单项，但可通过 dependencies 触发更新。
     * </p>
     *
     * @param shouldUpdate 是否启用自动更新
     * @return 当前实例
     */
    public BetaSchemaForm setShouldUpdate(Boolean shouldUpdate) {
        this.setState("shouldUpdate", shouldUpdate);
        return this;
    }

    /**
     * 添加表单提交事件监听器。 提交表单且数据验证成功后触发。
     *
     * @param listener 提交事件监听器
     * @return 当前实例
     */
    public BetaSchemaForm addFinishListener(ComponentEventListener<BetaSchemaFormFinishEvent> listener) {
        super.addListener(BetaSchemaFormFinishEvent.class, listener);
        return this;
    }

    /**
     * 添加表单重置事件监听器。 点击重置按钮时触发。
     *
     * @param listener 重置事件监听器
     * @return 当前实例
     */
    public BetaSchemaForm addResetListener(ComponentEventListener<BetaSchemaFormResetEvent> listener) {
        super.addListener(BetaSchemaFormResetEvent.class, listener);
        return this;
    }
}
