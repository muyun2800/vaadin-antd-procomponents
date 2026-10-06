
package com.muyun.vaadin.antd.procomponents.table.render;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

import cn.hutool.core.lang.Console;
import cn.hutool.core.lang.Dict;
import cn.hutool.extra.template.Template;
import cn.hutool.extra.template.TemplateConfig;
import cn.hutool.extra.template.TemplateEngine;
import cn.hutool.extra.template.TemplateUtil;
import elemental.json.JsonObject;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * ProTable 工具栏渲染器。
 * <p>
 * 用于构建 ProTable 工具栏区域的自定义内容。支持添加 JSX 模板项和客户端回调函数， 最终通过 {@link #renderToJs()} 方法渲染为可在前端执行的 JavaScript 代码。
 * </p>
 * <p>
 * 使用示例：
 * </p>
 * 
 * <pre>
 * {@code
 * ToolBarRender render = new ToolBarRender()
 *     .addJsxItem("<a onClick=${handleEdit}>编辑</a>")
 *     .addFunction("handleEdit", (action, rows) -> { ... });
 * }
 * </pre>
 *
 * @see com.muyun.vaadin.antd.procomponents.table.ProTable
 * @see <a href="https://procomponents.ant.design/components/table">ProTable 官方文档</a>
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ToolBarRender {
    /** Beetl 模板引擎，用于渲染 JSX 模板 */
    TemplateEngine engine = TemplateUtil.createEngine(new TemplateConfig());
    /** JSX 模板项列表 */
    List<String> itemList = new ArrayList<>();
    /** 客户端回调函数映射，key 为函数名，value 为回调实现 */
    Map<String, ClientCallback> clientCallbackMap = new HashMap<>();

    /**
     * 添加一个 JSX 模板项到工具栏。
     *
     * @param jsx JSX 模板字符串
     * @return 当前实例，支持链式调用
     */
    public ToolBarRender addJsxItem(String jsx) {
        this.itemList.add(jsx);
        return this;
    }

    /**
     * 注册一个客户端回调函数。
     *
     * @param functionName 函数名称，在 JSX 模板中通过 {@code ${函数名}} 引用
     * @param callback 回调实现
     * @return 当前实例，支持链式调用
     */
    public ToolBarRender addFunction(String functionName, ClientCallback callback) {
        this.clientCallbackMap.put(functionName, callback);
        return this;
    }

    /**
     * 获取指定名称的客户端回调函数。
     *
     * @param functionName 函数名称
     * @return 对应的回调实现，若不存在则返回 {@code null}
     */
    public ClientCallback getClientCallback(String functionName) {
        return this.clientCallbackMap.get(functionName);
    }

    /**
     * 将工具栏内容渲染为 JavaScript 代码字符串。
     * <p>
     * 生成的代码为一个箭头函数，返回包含所有 JSX 模板项的数组。 模板中的回调函数引用将被替换为实际的客户端调用代码。
     * </p>
     *
     * @return 渲染后的 JavaScript 代码字符串
     */
    public String renderToJs() {
        Dict dict = Dict.create();
        for (String functionName : this.clientCallbackMap.keySet()) {
            dict.set(functionName,
                "{() => {selfElement.$server.onToolBarRenderCallback('" + functionName + "', action, rows);}}");
        }
        StringBuilder jsBuilder = new StringBuilder();
        jsBuilder.append("(action: any, rows: any) => [\n");
        for (String item : this.itemList) {
            Template template = this.engine.getTemplate(item);
            String jsxResult = template.render(dict);
            jsBuilder.append(jsxResult);
            jsBuilder.append(",");
        }
        jsBuilder.append("]");
        return jsBuilder.toString();
    }

    public static void main(String[] mainAargs) {
        ToolBarRender reactRender = new ToolBarRender()
            .addJsxItem("<a  onClick=${handleEdit}>\n编辑\n</a>\n")
            .addFunction("handleEdit", (action, rows) -> Console.log("action: " + action + ", rows: " + rows))
            .addJsxItem("<a   onClick=\"${handleDelete}\">\n删除\n</a>\n")
            .addFunction("handleDelete", (action, rows) -> Console.log("action: " + action + ", rows: " + rows));
        Console.log(reactRender.renderToJs());
    }

    /**
     * 客户端回调函数接口。
     * <p>
     * 用于处理工具栏中按钮的点击事件，接收 action 和 rows 两个 JSON 对象参数。
     * </p>
     */
    @FunctionalInterface
    public interface ClientCallback {
        /**
         * 执行回调处理。
         *
         * @param var1 action 操作的 JSON 对象
         * @param var2 rows 选中行数据的 JSON 对象
         */
        void call(JsonObject var1, JsonObject var2);
    }
}
