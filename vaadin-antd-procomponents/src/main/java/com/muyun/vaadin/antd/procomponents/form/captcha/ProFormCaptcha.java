
package com.muyun.vaadin.antd.procomponents.form.captcha;

import java.io.Serializable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.input.Input;
import com.muyun.vaadin.antd.procomponents.form.captcha.event.CaptchaTimingEvent;
import com.muyun.vaadin.antd.procomponents.form.captcha.event.GetCaptchaEvent;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.dom.Style;
import com.vaadin.flow.server.Command;

import cn.hutool.core.thread.ThreadUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 验证码表单字段。
 * <p>
 * 包含一个输入框和一个"获取验证码"按钮，点击按钮后会触发 {@link GetCaptchaEvent} 并启动倒计时（默认 60 秒），倒计时期间按钮禁用并显示剩余秒数， 每秒触发
 * {@link CaptchaTimingEvent}。
 */
@Slf4j
public class ProFormCaptcha extends BaseFormItem<ProFormCaptcha, String> {

    /**
     * 倒计时定时任务线程池。
     */
    private static final ScheduledThreadPoolExecutor scheduledExecutor = new ScheduledThreadPoolExecutor(5,
        ThreadUtil.newNamedThreadFactory("vaadin-antd-ProFormCaptcha-", false));

    /** 验证码输入框 */
    private final Input input = new Input();

    /** 获取验证码按钮 */
    private final Button button;

    /** 倒计时秒数，默认 60 */
    private int countDown;

    /** 剩余倒计时计数 */
    private final AtomicInteger counter;

    /** 当前执行的倒计时定时任务 */
    transient ScheduledFuture<?> scheduledFuture;
    /** 按钮文本渲染器 */
    transient CaptchaTextRender captchaTextRender;

    /**
     * 默认构造函数。
     * <p>
     * 初始化输入框（可清除）、按钮、默认倒计时 60 秒， 以及默认的按钮文本渲染逻辑（"获取验证码" / "N秒后重新获取"）。
     */
    public ProFormCaptcha() {
        this.input.setAllowClear(Boolean.valueOf(true));
        this.button = new Button();
        this.button.addClickListener((ComponentEventListener & Serializable)event -> this.handleButtonClick());
        this.add(this.input, this.button);
        this.countDown = 60;
        this.counter = new AtomicInteger(this.countDown);
        this.captchaTextRender = (timing, count) -> timing ? count + "\u79d2\u540e\u91cd\u65b0\u83b7\u53d6"
            : "\u83b7\u53d6\u9a8c\u8bc1\u7801";
        this.button.setText(this.captchaTextRender.render(false, this.countDown));
        this.initStyle();
    }

    /**
     * 初始化输入框与按钮的弹性布局样式。
     */
    private void initStyle() {
        Element contentWrapper = this.getContentElement("itemContentWrapper");
        contentWrapper.getStyle().setDisplay(Style.Display.FLEX).setAlignItems(Style.AlignItems.CENTER);
        this.input.getElement().getStyle().setFlexGrow("1").setFlexShrink("1").setMarginRight("8px");
    }

    /**
     * 获取内部输入框组件。
     *
     * @return 输入框组件
     */
    public Input getInputField() {
        return this.input;
    }

    /**
     * 获取内部按钮组件。
     *
     * @return 按钮组件
     */
    public Button getButtonField() {
        return this.button;
    }

    /**
     * 设置输入框占位符。
     *
     * @param placeholder 占位符文本
     * @return 当前组件实例，支持链式调用
     */
    public ProFormCaptcha setPlaceholder(String placeholder) {
        this.input.setPlaceholder(placeholder);
        return this;
    }

    /**
     * 获取输入框的值。
     *
     * @return 输入框文本
     */
    @Override
    public String getValue() {
        return this.input.getValue();
    }

    /**
     * 设置输入框是否只读。
     *
     * @param readOnly 是否只读
     */
    @Override
    public void setReadOnly(boolean readOnly) {
        this.input.setReadOnly(Boolean.valueOf(readOnly));
    }

    /**
     * 设置倒计时秒数。
     *
     * @param countDown 倒计时秒数
     * @return 当前组件实例，支持链式调用
     */
    public ProFormCaptcha setCountDown(int countDown) {
        this.countDown = countDown;
        return this;
    }

    /**
     * 设置自定义按钮文本渲染器。
     *
     * @param captchaTextRender 文本渲染器
     * @return 当前组件实例，支持链式调用
     */
    public ProFormCaptcha setCaptchaTextRender(CaptchaTextRender captchaTextRender) {
        this.captchaTextRender = captchaTextRender;
        this.button.setText(captchaTextRender.render(false, this.countDown));
        return this;
    }

    /**
     * 添加获取验证码事件监听器。
     * <p>
     * 用户点击"获取验证码"按钮时触发，可在此回调中向服务端请求发送验证码。
     *
     * @param listener 事件监听器
     * @return 当前组件实例，支持链式调用
     */
    public ProFormCaptcha addGetCaptchaListener(ComponentEventListener<GetCaptchaEvent> listener) {
        super.addListener(GetCaptchaEvent.class, listener);
        return this;
    }

    /**
     * 添加倒计时事件监听器。
     * <p>
     * 倒计时期间每秒触发，携带当前剩余秒数。
     *
     * @param listener 事件监听器
     * @return 当前组件实例，支持链式调用
     */
    public ProFormCaptcha addTimingListener(ComponentEventListener<CaptchaTimingEvent> listener) {
        super.addListener(CaptchaTimingEvent.class, listener);
        return this;
    }

    /**
     * 处理获取验证码按钮点击事件。
     * <p>
     * 触发 {@link GetCaptchaEvent}，并启动定时任务进行倒计时， 倒计时期间每秒更新按钮文本并触发 {@link CaptchaTimingEvent}。
     */
    private void handleButtonClick() {
        GetCaptchaEvent event1 = new GetCaptchaEvent(this, false, "");
        super.fireEvent(event1);
        UI ui = UI.getCurrent();
        this.counter.set(this.countDown);
        this.scheduledFuture = scheduledExecutor.scheduleAtFixedRate(() -> {
            try {
                int newCountValue = this.counter.getAndDecrement();
                boolean timing = newCountValue > 0;
                String renderedText = this.captchaTextRender.render(timing, newCountValue);
                ui.access((Command & Serializable)() -> {
                    this.button.setText(renderedText);
                    this.button.setDisabled(timing);
                });
                if (!timing) {
                    this.scheduledFuture.cancel(false);
                }
                ui.access(
                    (Command & Serializable)() -> this.fireEvent(new CaptchaTimingEvent(this, false, newCountValue)));
            } catch (Exception e) {
                log.error("countDown error", e);
            }
        }, 0L, 1L, TimeUnit.SECONDS);
    }
}
