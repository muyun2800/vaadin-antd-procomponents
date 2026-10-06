
package com.muyun.vaadin.antd.procomponents.schemaform.event;

import com.muyun.vaadin.antd.procomponents.schemaform.BetaSchemaForm;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * BetaSchemaForm 表单重置事件。
 * <p>
 * 点击重置按钮时触发。
 * </p>
 *
 * @see BetaSchemaForm
 */
@DomEvent(value = "betaSchemaFormReset")
@Getter
@ToString
public class BetaSchemaFormResetEvent extends ComponentEvent<BetaSchemaForm> {

    /**
     * 构造表单重置事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     */
    public BetaSchemaFormResetEvent(BetaSchemaForm source, boolean fromClient) {
        super(source, fromClient);
    }

}
