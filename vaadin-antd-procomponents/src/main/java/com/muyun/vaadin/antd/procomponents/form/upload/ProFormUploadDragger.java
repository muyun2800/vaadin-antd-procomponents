
package com.muyun.vaadin.antd.procomponents.form.upload;

import java.util.Collections;
import java.util.List;

import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.muyun.vaadin.antd.upload.UploadDragger;
import com.muyun.vaadin.antd.upload.props.UploadFile;
import com.vaadin.flow.component.html.Paragraph;

/**
 * 拖拽式上传表单字段。
 * <p>
 * 基于 antd Upload.Dragger 的拖拽上传组件，支持点击或拖拽文件到区域进行上传， 值类型为 {@code List<UploadFile>}。
 */
public class ProFormUploadDragger extends BaseFormItem<ProFormUploadDragger, List<UploadFile>> {
    /** 内部拖拽上传组件 */
    private final UploadDragger uploadDragger = new UploadDragger();
    /** 图标区域 */
    Paragraph p1 = new Paragraph();
    /** 标题文本区域 */
    Paragraph p2;
    /** 描述文本区域 */
    Paragraph p3;

    /**
     * 默认构造函数，初始化拖拽区域的图标、标题和提示文本。
     */
    public ProFormUploadDragger() {
        this.p1.addClassName("ant-upload-drag-icon");
        this.p1.add(Icon.of(IconName.INBOX_OUTLINED));
        this.p2 = new Paragraph();
        this.p2.addClassName("ant-upload-text");
        this.p2.add("\u5355\u51fb\u6216\u62d6\u52a8\u6587\u4ef6\u5230\u6b64\u533a\u57df\u8fdb\u884c\u4e0a\u4f20");
        this.p3 = new Paragraph();
        this.p3.addClassName("ant-upload-hint");
        this.p3.add("\u652f\u6301\u5355\u6b21\u6216\u6279\u91cf\u4e0a\u4f20");
        this.uploadDragger.add(this.p1, this.p2, this.p3);
        this.add(this.uploadDragger);
    }

    /**
     * 获取内部拖拽上传组件。
     */
    public UploadDragger getField() {
        return this.uploadDragger;
    }

    @Override
    public ProFormUploadDragger setInitialValue(List<UploadFile> initialValue) {
        this.uploadDragger.setFileList(initialValue);
        return this;
    }

    @Override
    public List<UploadFile> getEmptyValue() {
        return Collections.emptyList();
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.uploadDragger.setDisabled(readOnly);
    }

    @Override
    public void setValue(List<UploadFile> value) {
        this.uploadDragger.setFileList(value);
    }

    @Override
    public List<UploadFile> getValue() {
        return this.uploadDragger.getFileList();
    }

    /**
     * 设置拖拽区域图标。
     */
    public ProFormUploadDragger setIcon(Icon icon) {
        this.p1.removeAll();
        this.p1.add(icon);
        return this;
    }

    /**
     * 设置拖拽区域标题文本。
     */
    public ProFormUploadDragger setTitle(String title) {
        this.p2.setText(title);
        return this;
    }

    /**
     * 设置拖拽区域描述文本。
     */
    public ProFormUploadDragger setDescription(String description) {
        this.p3.setText(description);
        return this;
    }

    /**
     * 设置上传地址。
     */
    public ProFormUploadDragger setAction(String action) {
        this.uploadDragger.setAction(action);
        return this;
    }

    /**
     * 设置接受的文件类型。
     */
    public ProFormUploadDragger setAccept(String accept) {
        this.uploadDragger.setAccept(accept);
        return this;
    }

    /**
     * 设置最大上传文件数。
     */
    public ProFormUploadDragger setMax(int max) {
        this.uploadDragger.setMaxCount(max);
        return this;
    }
}
