
package com.muyun.vaadin.antd.procomponents.form.captcha;

/**
 * 验证码按钮文本渲染函数。
 * <p>
 * 用于自定义 {@link ProFormCaptcha} 获取验证码按钮在倒计时期间和非倒计时期间的显示文本。
 */
public interface CaptchaTextRender {
    /**
     * 渲染按钮文本。
     *
     * @param var1 是否处于倒计时中
     * @param var2 剩余倒计时秒数
     * @return 按钮显示文本
     */
    String render(boolean var1, int var2);
}
