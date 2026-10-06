
package com.muyun.vaadin.antd.procomponents.common.render;

import cn.hutool.core.lang.Dict;
import cn.hutool.core.lang.func.Func1;
import cn.hutool.core.lang.func.LambdaUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.extra.template.Template;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 标签（Tag）渲染器。
 * <p>
 * 继承 {@link ReactRender}，根据列配置中的 {@code valueEnum} 将单元格的值 渲染为带颜色的 Ant Design Tag 标签。常用于 ProTable 中展示状态、类型等枚举值。
 * <p>
 * 渲染逻辑：根据 {@code columnDataIndex} 找到对应列，读取其 {@code valueEnum}， 再根据当前行的字段值查找对应的枚举项，最终渲染为
 * {@code <antd.Tag color={valueEnumItem.color}>{valueEnumItem.text}</antd.Tag>}。
 *
 * @param <R> 行数据类型
 */
@Data
@Accessors(chain = true)
public class TagRender<R> extends ReactRender<R> {
    /**
     * 列的数据索引（dataIndex），用于定位目标列及其 valueEnum 配置。
     */
    private String columnDataIndex;

    /**
     * 构造标签渲染器。
     *
     * @param columnDataIndex 列的数据索引
     */
    public TagRender(String columnDataIndex) {
        this.columnDataIndex = columnDataIndex;
    }

    /**
     * 通过 Lambda 方法引用构造标签渲染器，自动解析字段名作为 dataIndex。
     * <p>
     * 例如：{@code new TagRender<>(User::getStatus)} 会解析为 {@code "status"}。
     *
     * @param columnDataIndexGetter 字段的 getter 方法引用
     */
    public TagRender(Func1<R, ?> columnDataIndexGetter) {
        this.columnDataIndex = LambdaUtil.getFieldName(columnDataIndexGetter);
    }

    /**
     * 生成标签渲染的 JS 函数。
     * <p>
     * 当列或 valueEnum 不存在时，会返回提示文本而非报错。
     *
     * @return JS 渲染函数字符串
     */
    @Override
    public String renderToJs() {
        Dict dict = Dict.create();
        dict.set("key", "key_" + RandomUtil.randomString(5));
        dict.set("columnDataIndex", this.columnDataIndex);
        String script =
            "(text, record, index, action) => {\n    const column = selfElement.columns.find(col => col.dataIndex == '${columnDataIndex}');\n    if(!column){\n       return <a>column is null or undefined</a>\n    }\n    //console.log(\"column:\", column);\n    const valueEnum = column.valueEnum;\n    if(!valueEnum){\n       return <a>valueEnum is null or undefined</a>\n    }\n    //console.log(\"valueEnum:\", valueEnum);\n    const valueEnumItem = valueEnum[record[\"${columnDataIndex}\"]];\n    if(!valueEnumItem){\n       return <a>valueEnumItem is null or undefined</a>\n    }\n    return <antd.Tag color={valueEnumItem.color} key=\"${key}\">{valueEnumItem.text}</antd.Tag>\n}\n";
        Template template = this.engine.getTemplate(script);
        return template.render(dict);
    }

}
