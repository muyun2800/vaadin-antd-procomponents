
package com.muyun.vaadin.antd.procomponents.descriptions.event;

import com.muyun.vaadin.antd.procomponents.descriptions.ProDescriptions;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProDescriptions 请求错误事件。
 * <p>
 * 当 ProDescriptions 发起的数据请求（如通过 request 获取数据源）发生错误时派发该事件， 便于在服务端进行错误处理或提示。
 *
 * @see ProDescriptions#addRequestErrorListener(com.vaadin.flow.component.ComponentEventListener)
 */
@DomEvent(value = "proDescriptionsRequestError")
@Getter
@ToString
public class ProDescriptionsRequestErrorEvent extends ComponentEvent<ProDescriptions> {

    /**
     * 构造请求错误事件。
     *
     * @param source 触发事件的 ProDescriptions 组件
     * @param fromClient {@code true} 表示事件由客户端（浏览器）触发
     */
    public ProDescriptionsRequestErrorEvent(ProDescriptions source, boolean fromClient) {
        super(source, fromClient);
    }

}
