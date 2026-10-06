
package com.muyun.vaadin.antd.procomponents.checkcard.event;

import com.muyun.vaadin.antd.procomponents.checkcard.CheckCard;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import lombok.Getter;
import lombok.ToString;

/**
 * CheckCardGroup 选中值变化事件。
 * <p>
 * 对应 Ant Design Pro Components CheckCardGroup 的 {@code onChange} 回调， 当组内选中值发生变化时派发，携带当前选中的值。
 *
 * @see com.muyun.vaadin.antd.procomponents.checkcard.CheckCardGroup#addChangeListener(com.vaadin.flow.component.ComponentEventListener)
 */
@DomEvent(value = "checkCardGroupChange")
@Getter
@ToString
public class CheckCardGroupChangeEvent extends ComponentEvent<CheckCard> {
    /**
     * 当前选中的值。
     */
    String checkedValue;

    /**
     * 构造 CheckCardGroup 变化事件。
     *
     * @param source 触发事件的 CheckCard 组件
     * @param fromClient {@code true} 表示事件由客户端（浏览器）触发
     * @param checkedValue 变化后选中的值
     */
    public CheckCardGroupChangeEvent(CheckCard source, boolean fromClient,
        @EventData(value = "event.detail") String checkedValue) {
        super(source, fromClient);
        this.checkedValue = checkedValue;
    }

}
