
package com.muyun.vaadin.antd.procomponents.descriptions.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProDescriptions 可编辑配置。
 * <p>
 * 对应 Ant Design Pro Components ProDescriptions 的 {@code editable} 配置项， 用于声明可编辑模式下的表单、保存/删除/取消按钮的文案与回调等。
 * <p>
 * 通过 Lombok 的 {@code @Data} 与 {@code @Accessors(chain = true)} 提供链式 setter， 序列化时忽略值为 null 的字段。
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class EditableConfig {

    /**
     * 表单实例，通常传入 antd Form 的 form 实例。
     */
    private String form;

    /**
     * 表单属性配置。
     */
    private String formProps;

    /**
     * 当前可编辑的行 key 集合。
     */
    private String editableKeys;

    /**
     * 编辑值变化时的回调。
     */
    private String onChange;

    /**
     * 保存时的回调。
     */
    private String onSave;

    /**
     * 保存按钮文案，默认为"保存"。
     */
    private String saveText;

    /**
     * 删除时的回调。
     */
    private String onDelete;

    /**
     * 删除按钮文案，默认为"删除"。
     */
    private String deleteText;

    /**
     * 取消编辑时的回调。
     */
    private String onCancel;

    /**
     * 取消按钮文案，默认为"取消"。
     */
    private String cancelText;

    /**
     * 自定义操作列渲染函数。
     */
    private String actionRender;

    /**
     * 删除时的二次确认提示文案。
     */
    private String deletePopconfirmMessage;

    /**
     * 只能编辑一行时的提示文案。
     */
    private String onlyOneLineEditorAlertMessage;

    /**
     * 只能新增一行时的提示文案。
     */
    private String onlyAddOneLineAlertMessage;

}
