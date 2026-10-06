
package com.muyun.vaadin.antd.procomponents.common.render;

import com.muyun.vaadin.antd.procomponents.table.data.ClientCallback;

/**
 * 单个锚点（链接）渲染器。
 * <p>
 * 继承 {@link ReactRender}，生成一个可点击的 {@code <a>} 标签， 点击时触发指定的服务端回调。常用于 ProTable 列中渲染单个操作链接（如"编辑"、"查看"）。
 *
 * @param <R> 行数据类型
 */
public class AnchorRender<R> extends ReactRender<R> {

    /**
     * 构造带文本与点击回调的锚点渲染器。
     *
     * @param text 锚点显示文本
     * @param callback 点击时触发的服务端回调
     */
    public AnchorRender(String text, ClientCallback<R> callback) {
        this.addJsxItem("<a key=\"${key}\" onClick=${handleClick}> \n" + text + "\n</a> ");
        this.addFunction("handleClick", callback);
    }

}
