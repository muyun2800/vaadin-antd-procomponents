
package com.muyun.vaadin.antd.procomponents.common.render;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.muyun.vaadin.antd.procomponents.table.data.ClientCallback;

import cn.hutool.core.lang.Console;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.extra.template.Template;
import cn.hutool.extra.template.TemplateConfig;
import cn.hutool.extra.template.TemplateEngine;
import cn.hutool.extra.template.TemplateUtil;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * React 渲染器基类。
 * <p>
 * 用于在 Vaadin 服务端构建 React JSX 渲染函数（如 ProTable 列的 render 函数）， 通过 Hutool 模板引擎将 JSX 片段与客户端回调函数名拼装为可执行的 JavaScript 字符串，
 * 最终传递给前端 React 组件执行。
 * <p>
 * 核心机制：
 * <ul>
 * <li>{@code itemList} 存放待渲染的 JSX 片段列表</li>
 * <li>{@code clientCallbackMap} 存放函数名与服务端回调的映射</li>
 * <li>{@link #renderToJs()} 将 JSX 片段与回调函数拼装，生成最终的 JS 渲染函数</li>
 * </ul>
 * 前端通过 {@code selfElement.$server.onReactRender(renderId, functionName, record)} 回调服务端。
 *
 * @param <R> 行数据类型，与回调函数的入参类型一致
 */
@Data
@Accessors(chain = true)
public class ReactRender<R> {
    /**
     * Hutool 模板引擎，用于渲染 JSX 模板字符串。
     */
    TemplateEngine engine = TemplateUtil.createEngine(new TemplateConfig());
    /**
     * JSX 片段列表，最终会按顺序拼接到渲染函数的返回数组中。
     */
    List<String> itemList = new ArrayList<>();
    /**
     * 客户端回调函数映射，key 为函数名，value 为服务端回调。
     */
    Map<String, ClientCallback<R>> clientCallbackMap = new HashMap<>();
    /**
     * 渲染器唯一标识，用于前端回调时区分不同的渲染实例。
     */
    String renderId = "render_" + RandomUtil.randomString(5);

    /**
     * 添加一个 JSX 渲染片段。
     *
     * @param jsx JSX 模板字符串，支持 {@code ${key}}、{@code ${functionName}} 等占位符
     * @return 当前渲染器实例，支持链式调用
     */
    public ReactRender<R> addJsxItem(String jsx) {
        this.itemList.add(jsx);
        return this;
    }

    /**
     * 注册一个客户端回调函数。
     * <p>
     * 前端触发该函数时，会通过 {@code $server.onReactRender} 调用服务端对应的 {@link ClientCallback}。
     *
     * @param functionName 函数名，需与 JSX 中 {@code ${functionName}} 占位符一致
     * @param callback 服务端回调
     * @return 当前渲染器实例，支持链式调用
     */
    public ReactRender<R> addFunction(String functionName, ClientCallback<R> callback) {
        this.clientCallbackMap.put(functionName, callback);
        return this;
    }

    /**
     * 根据函数名获取对应的服务端回调。
     *
     * @param functionName 函数名
     * @return 服务端回调，不存在时返回 null
     */
    public ClientCallback<R> getClientCallback(String functionName) {
        return this.clientCallbackMap.get(functionName);
    }

    /**
     * 将 JSX 片段与回调函数拼装为最终的 JavaScript 渲染函数字符串。
     * <p>
     * 生成的函数签名为 {@code (text, record, index, action) => [...]}， 每个回调函数会被替换为 {@code {() =>
     * selfElement.$server.onReactRender(renderId, functionName, record)}}。
     *
     * @return 可被前端 React 组件执行的 JS 渲染函数字符串
     */
    public String renderToJs() {
        Dict dict = Dict.create();
        for (String functionName : this.clientCallbackMap.keySet()) {
            dict.set(functionName, ("{() => {selfElement.$server.onReactRender('" + this.renderId + "','" + functionName
                + "', record);}}"));
        }
        StringBuilder jsBuilder = new StringBuilder();
        jsBuilder.append("(text, record, index, action) => [\n");
        for (String item : this.itemList) {
            Template template = this.engine.getTemplate(item);
            dict.set("key", ("key_" + RandomUtil.randomString(5)));
            String jsxResult = template.render(dict);
            jsBuilder.append(jsxResult);
            jsBuilder.append(",");
        }
        jsBuilder.append("]");
        return jsBuilder.toString();
    }

    /**
     * 调试入口，演示如何构建一个带"编辑"和"删除"操作的渲染器。
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        ReactRender<String> reactRender = new ReactRender<String>()
            .addJsxItem("<a key=\"${key}\" onClick=${handleEdit}>\n编辑\n</a>\n")
            .addFunction("handleEdit", dataItem -> Console.log(("dataItem: " + dataItem)))
            .addJsxItem("<a key=\"${key}\" onClick=\"${handleDelete}\">\n删除\n</a>\n")
            .addFunction("handleDelete", dataItem -> Console.log(("dataItem: " + dataItem)));
        Console.log(reactRender.renderToJs());
    }

}
