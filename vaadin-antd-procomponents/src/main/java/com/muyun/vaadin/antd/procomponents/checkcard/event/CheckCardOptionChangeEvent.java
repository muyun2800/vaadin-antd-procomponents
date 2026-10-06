
package com.muyun.vaadin.antd.procomponents.checkcard.event;

import com.muyun.vaadin.antd.procomponents.checkcard.CheckCard;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;
import com.vaadin.flow.component.EventData;

import lombok.Getter;
import lombok.ToString;

/**
 * CheckCardGroup 中单个可选项的选中变化事件。
 * <p>
 * 该事件在组内某个选项的选中状态变化时由前端派发， CheckCardGroup 内部会监听该事件并将回调分发给对应
 * {@link com.muyun.vaadin.antd.procomponents.checkcard.props.CheckCardGroupOption} 的 onChange。
 */
@DomEvent(value = "checkCardOptionChange")
@Getter
@ToString
public class CheckCardOptionChangeEvent extends ComponentEvent<CheckCard> {
    /**
     * 发生变化的选项在 options 列表中的索引。
     */
    Integer index;
    /**
     * 变化后的选中状态。
     */
    Boolean checked;

    /**
     * 构造选项变化事件。
     *
     * @param source 触发事件的 CheckCard 组件
     * @param fromClient {@code true} 表示事件由客户端（浏览器）触发
     * @param index 变化选项的索引
     * @param checked 变化后的选中状态
     */
    public CheckCardOptionChangeEvent(CheckCard source, boolean fromClient,
        @EventData(value = "event.detail.index") Integer index,
        @EventData(value = "event.detail.checked") Boolean checked) {
        super(source, fromClient);
        this.index = index;
        this.checked = checked;
    }

}
