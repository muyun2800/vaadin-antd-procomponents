
package com.muyun.vaadin.antd.procomponents.schemaform.event;

import com.muyun.vaadin.antd.procomponents.schemaform.BetaSchemaForm;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import elemental.json.JsonObject;
import lombok.Getter;
import lombok.ToString;

/**
 * BetaSchemaForm 表单提交事件。
 * <p>
 * 提交表单且数据验证成功后触发，携带表单数据。 对应 Ant Design Form 的 onFinish 回调。
 * </p>
 *
 * @see BetaSchemaForm
 */
@DomEvent(value = "betaSchemaFormFinish")
@Getter
@ToString
public class BetaSchemaFormFinishEvent extends ComponentEvent<BetaSchemaForm> {

    /** 表单提交数据（JSON 对象） */
    JsonObject formData;

    /**
     * 构造表单提交事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     * @param formData 表单提交数据
     */
    public BetaSchemaFormFinishEvent(BetaSchemaForm source, boolean fromClient,
        @EventData(value = "event.detail") JsonObject formData) {
        super(source, fromClient);
        this.formData = formData;
    }

}
