
package com.muyun.vaadin.antd.procomponents.layout.navtabs;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 导航标签项 POJO，表示标签栏中的单个标签。
 *
 * @see NavTabs
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class NavTabItem {
    /** 标签唯一标识，通常为路由路径 */
    private String key;
    /** 标签显示文本 */
    private String label;
    /** 标签内容 */
    private String children;
    /** 隐藏时是否销毁 */
    private Boolean destroyOnHidden;
    /** 是否禁用 */
    private Boolean disabled;
    /** 是否强制渲染 */
    private Boolean forceRender;
    /** 图标 */
    private String icon;
    /** 是否可关闭 */
    private Boolean closable;
    /** 自定义关闭图标 */
    private String closeIcon;

    /**
     * 无参构造
     */
    public NavTabItem() {}

    /**
     * 根据 key 和 label 构造标签项
     *
     * @param key 标签唯一标识
     * @param label 标签显示文本
     */
    public NavTabItem(String key, String label) {
        this.key = key;
        this.label = label;
    }

    /**
     * 根据 key、label 和 children 构造标签项
     *
     * @param key 标签唯一标识
     * @param label 标签显示文本
     * @param children 标签内容
     */
    public NavTabItem(String key, String label, String children) {
        this.key = key;
        this.label = label;
        this.children = children;
    }

}
