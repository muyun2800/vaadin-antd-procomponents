
package com.muyun.vaadin.antd.procomponents.pagecontainer.event;

import com.muyun.vaadin.antd.procomponents.pagecontainer.PageContainer;
import com.vaadin.flow.component.ComponentEvent;
import com.vaadin.flow.component.DomEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * PageContainer 标签页切换事件。
 * <p>
 * 当用户切换 PageContainer 中的标签页时触发。
 * </p>
 *
 * @see PageContainer
 */
@DomEvent(value = "pageContainerTabChange")
@Getter
@ToString
public class PageContainerTabChangeEvent extends ComponentEvent<PageContainer> {

    /**
     * 构造标签页切换事件。
     *
     * @param source 事件源组件
     * @param fromClient 是否来自客户端
     */
    public PageContainerTabChangeEvent(PageContainer source, boolean fromClient) {
        super(source, fromClient);
    }

}
