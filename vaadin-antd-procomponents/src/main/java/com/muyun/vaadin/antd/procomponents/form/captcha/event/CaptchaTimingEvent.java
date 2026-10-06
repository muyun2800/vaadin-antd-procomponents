
package com.muyun.vaadin.antd.procomponents.form.captcha.event;

import com.muyun.vaadin.antd.procomponents.form.captcha.ProFormCaptcha;
import com.vaadin.flow.component.ComponentEvent;

import lombok.Getter;
import lombok.ToString;

/**
 * 验证码倒计时事件。
 * <p>
 * 在 {@link ProFormCaptcha} 倒计时期间每秒触发，携带当前剩余秒数。
 *
 * @see ProFormCaptcha#addTimingListener(com.vaadin.flow.component.ComponentEventListener)
 */
@Getter
@ToString
public class CaptchaTimingEvent extends ComponentEvent<ProFormCaptcha> {
    /**
     * 剩余倒计时秒数。
     */
    private int count;

    /**
     * 构造倒计时事件。
     *
     * @param source 触发事件的 ProFormCaptcha 组件
     * @param fromClient {@code true} 表示事件由客户端触发
     * @param count 剩余倒计时秒数
     */
    public CaptchaTimingEvent(ProFormCaptcha source, boolean fromClient, int count) {
        super(source, fromClient);
        this.count = count;
    }

}
