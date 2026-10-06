
package com.muyun.vaadin.antd.procomponents.card.event;

import com.muyun.vaadin.antd.procomponents.card.ProCard;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * ProCard 卡片折叠/展开事件。
 * <p>
 * 对应 Ant Design Pro Components ProCard 的 {@code onCollapse} 回调， 当用户点击卡片折叠图标触发收起或展开操作时派发该事件。
 * <p>
 * 注意：当 {@code collapsed} 以受控方式使用时，该事件不会触发。
 *
 * @see ProCard#addCollapseListener(com.vaadin.flow.component.ComponentEventListener)
 */
@DomEvent(value = "proCardCollapse")
@Getter
@ToString
public class ProCardCollapseEvent extends ComponentEvent<ProCard> {

    /**
     * 构造 ProCard 折叠/展开事件。
     *
     * @param source 触发事件的 ProCard 组件
     * @param fromClient {@code true} 表示事件由客户端（浏览器）触发
     */
    public ProCardCollapseEvent(ProCard source, boolean fromClient) {
        super(source, fromClient);
    }

}
