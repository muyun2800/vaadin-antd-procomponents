
package com.muyun.vaadin.antd.procomponents.checkcard.event;

import com.muyun.vaadin.antd.procomponents.checkcard.CheckCard;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import lombok.Getter;
import lombok.ToString;

/**
 * CheckCard 选中状态变化事件。
 * <p>
 * 对应 Ant Design Pro Components CheckCard 的 {@code onChange} 回调， 当单个 CheckCard 的选中状态发生变化时派发。
 *
 * @see CheckCard#addChangeListener(com.vaadin.flow.component.ComponentEventListener)
 */
@DomEvent(value = "checkCardChange")
@Getter
@ToString
public class CheckCardChangeEvent extends ComponentEvent<CheckCard> {
    /**
     * 当前选中状态。
     */
    Boolean checked;

    /**
     * 构造 CheckCard 变化事件。
     *
     * @param source 触发事件的 CheckCard 组件
     * @param fromClient {@code true} 表示事件由客户端（浏览器）触发
     * @param checked 变化后的选中状态
     */
    public CheckCardChangeEvent(CheckCard source, boolean fromClient,
        @EventData(value = "event.detail") Boolean checked) {
        super(source, fromClient);
        this.checked = checked;
    }

}
