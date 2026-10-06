
package com.muyun.vaadin.antd.procomponents.form;

import com.muyun.vaadin.antd.form.Form;
import com.muyun.vaadin.antd.image.Image;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;

/**
 * 登录表单容器组件。
 * <p>
 * 基于 Ant Design Pro Components 的 LoginForm，提供带 Logo、标题、副标题和操作区的登录页布局， 内部包含一个 {@link Form} 用于承载登录字段。
 */
@Tag(value = "antd-pro-login-form")
@CssImport(value = "./antd/procomponents/form/login-form.css")
public class LoginForm extends Component {
    /** 副标题容器 */
    Div descDiv;
    /** 标题文本 */
    Span titleSpan;
    /** Logo 容器 */
    Span logoSpan;
    /** 操作区容器（如忘记密码、其他登录方式） */
    Div actionsDiv;
    /** 内部表单 */
    Form form;

    /**
     * 默认构造函数，初始化登录表单布局。
     */
    public LoginForm() {
        this.addClassName("ant-pro-form-login-container");
        Div topDiv = this.createTopDiv();
        Div mainDiv = this.createMainDiv();
        this.getElement().appendChild(topDiv.getElement(), mainDiv.getElement());
    }

    /**
     * 设置登录表单标题。
     *
     * @param title 标题文本
     * @return 当前组件实例，支持链式调用
     */
    public LoginForm setTitle(String title) {
        this.titleSpan.setText(title);
        return this;
    }

    /**
     * 设置登录表单副标题（描述）。
     *
     * @param subTitle 副标题文本
     * @return 当前组件实例，支持链式调用
     */
    public LoginForm setSubTitle(String subTitle) {
        this.descDiv.setText(subTitle);
        return this;
    }

    /**
     * 设置 Logo 图片。
     *
     * @param image Logo 图片组件
     * @return 当前组件实例，支持链式调用
     */
    public LoginForm setImage(Image image) {
        this.logoSpan.removeAll();
        this.logoSpan.add(image);
        return this;
    }

    /**
     * 设置操作区组件（如忘记密码链接、其他登录方式按钮等）。
     *
     * @param actionComponent 操作区组件
     * @return 当前组件实例，支持链式调用
     */
    public LoginForm setActions(Component... actionComponent) {
        this.actionsDiv.add(actionComponent);
        return this;
    }

    /**
     * 向内部表单添加字段组件。
     *
     * @param component 表单字段组件
     * @return 当前组件实例，支持链式调用
     */
    public LoginForm add(Component... component) {
        this.form.add(component);
        return this;
    }

    /**
     * 创建表单主体区域（包含表单和操作区）。
     *
     * @return 主体区域 Div
     */
    Div createMainDiv() {
        Div mainDiv = new Div();
        mainDiv.addClassName("ant-pro-form-login-main");
        this.form = new Form();
        this.form.setAutoComplete("off");
        mainDiv.add(this.form);
        this.actionsDiv = new Div();
        this.actionsDiv.addClassName("ant-pro-form-login-main-other");
        mainDiv.add(this.actionsDiv);
        return mainDiv;
    }

    /**
     * 创建顶部区域（包含 Logo、标题和副标题）。
     *
     * @return 顶部区域 Div
     */
    Div createTopDiv() {
        Div topDiv = new Div();
        topDiv.addClassName("ant-pro-form-login-top");
        Div headerDiv = new Div();
        headerDiv.addClassName("ant-pro-form-login-header");
        this.logoSpan = new Span();
        this.logoSpan.addClassName("ant-pro-form-login-logo");
        this.titleSpan = new Span();
        this.titleSpan.addClassName("ant-pro-form-login-title");
        headerDiv.add(this.logoSpan, this.titleSpan);
        this.descDiv = new Div();
        this.descDiv.addClassName("ant-pro-form-login-desc");
        topDiv.add(headerDiv, this.descDiv);
        return topDiv;
    }
}
