
package com.muyun.vaadin.antd.procomponents.common.render;

import com.muyun.vaadin.antd.procomponents.table.data.ClientCallback;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.RandomUtil;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 锚点组渲染器。
 * <p>
 * 继承 {@link ReactRender}，用于在同一单元格中渲染多个操作锚点（链接）， 支持添加普通链接和带二次确认的删除链接。常用于 ProTable 列中渲染一组行操作。
 *
 * @param <R> 行数据类型
 */
@Data
@Accessors(chain = true)
public class AnchorGroupRender<R> extends ReactRender<R> {

    /**
     * 添加一个普通操作链接。
     *
     * @param text 链接显示文本
     * @param callback 点击时触发的服务端回调
     * @return 当前渲染器实例，支持链式调用
     */
    public AnchorGroupRender<R> add(String text, ClientCallback<R> callback) {
        String functionName = "handleClick_" + RandomUtil.randomString(5);
        this.addJsxItem("<a key=\"${key}\" onClick=${" + functionName + "}> \n" + text + "\n</a> ");
        this.addFunction(functionName, callback);
        return this;
    }

    /**
     * 添加一个带二次确认弹窗的删除链接。
     * <p>
     * 使用 Ant Design 的 Popconfirm 组件，点击"是"后触发回调。
     *
     * @param callback 确认删除时触发的服务端回调
     * @param deleteTextColor 删除链接文字颜色（CSS 颜色值）
     * @return 当前渲染器实例，支持链式调用
     */
    public AnchorGroupRender<R> addDeleteAnchor(ClientCallback<R> callback, String deleteTextColor) {
        String jsx = CharSequenceUtil.format("""
                   <antd.Popconfirm
                      key="delete"
                      title="确定要删除吗？"
                      okText="是"
                      cancelText="否"
                      onConfirm=${handleDelete} >
                          <a style={{color:'{}'}}>删除</a>
                    </antd.Popconfirm>
            """, deleteTextColor);
        this.addJsxItem(jsx);
        this.addFunction("handleDelete", callback);
        return this;
    }

    /**
     * 添加一个带二次确认弹窗的删除链接，使用默认红色（{@code #ff4d4f}）。
     *
     * @param callback 确认删除时触发的服务端回调
     * @return 当前渲染器实例，支持链式调用
     */
    public AnchorGroupRender<R> addDeleteAnchor(ClientCallback<R> callback) {
        this.addDeleteAnchor(callback, "#ff4d4f");
        return this;
    }

}
