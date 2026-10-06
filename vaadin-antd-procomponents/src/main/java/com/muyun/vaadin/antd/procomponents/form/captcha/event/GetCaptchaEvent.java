
package com.muyun.vaadin.antd.procomponents.form.captcha.event;

import com.muyun.vaadin.antd.procomponents.form.captcha.ProFormCaptcha;
import com.vaadin.flow.component.ComponentEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * 获取验证码事件。
 * <p>
 * 用户点击 {@link ProFormCaptcha} 的"获取验证码"按钮时触发， 可在此回调中向服务端请求发送验证码短信/邮件。
 *
 * @see ProFormCaptcha#addGetCaptchaListener(com.vaadin.flow.component.ComponentEventListener)
 */
@Getter
@ToString
public class GetCaptchaEvent extends ComponentEvent<ProFormCaptcha> {
    /**
     * 手机号（预留字段，当前传入空字符串）。
     */
    private String phone;

    /**
     * 构造获取验证码事件。
     *
     * @param source 触发事件的 ProFormCaptcha 组件
     * @param fromClient {@code true} 表示事件由客户端触发
     * @param phone 手机号
     */
    public GetCaptchaEvent(ProFormCaptcha source, boolean fromClient, String phone) {
        super(source, fromClient);
        this.phone = phone;
    }

}
