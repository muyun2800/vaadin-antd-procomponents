
package com.muyun.vaadin.antd.procomponents.layout.props;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 布局背景图片配置 POJO。
 *
 * @see ProLayout
 */
@Data
@Accessors(chain = true)
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class BgLayoutImg {
    /** 图片 URL */
    String src;
    /** 宽度 */
    String width;
    /** 高度 */
    String height;
    /** 左边距 */
    Number left;
    /** 上边距 */
    Number top;
    /** 下边距 */
    Number bottom;
    /** 右边距 */
    Number right;

}
