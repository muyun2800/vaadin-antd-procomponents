
package com.muyun.vaadin.antd.procomponents.form.upload;

import java.util.Collections;
import java.util.List;

import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.form.BaseFormItem;
import com.muyun.vaadin.antd.icon.Icon;
import com.muyun.vaadin.antd.icon.enums.IconName;
import com.muyun.vaadin.antd.upload.Upload;
import com.muyun.vaadin.antd.upload.props.UploadFile;

/**
 * 按钮式上传表单字段。
 * <p>
 * 基于 antd Upload 的按钮式上传组件，点击按钮触发文件选择， 值类型为 {@code List<UploadFile>}（文件列表）。
 */
public class ProFormUploadButton extends BaseFormItem<ProFormUploadButton, List<UploadFile>> {
    /** 内部上传组件 */
    private final Upload upload = new Upload();
    /** 触发上传的按钮 */
    private final Button button;

    /**
     * 默认构造函数，创建带上传图标的"点击上传"按钮。
     */
    public ProFormUploadButton() {
        String title = "\u5355\u51fb\u4e0a\u4f20";
        Icon icon = Icon.of(IconName.UPLOAD_OUTLINED);
        this.button = new Button(title, icon);
        this.upload.add(this.button);
        this.add(this.upload);
    }

    /**
     * 获取内部上传组件。
     */
    public Upload getField() {
        return this.upload;
    }

    /**
     * 获取上传按钮组件。
     */
    public Button getButton() {
        return this.button;
    }

    @Override
    public ProFormUploadButton setInitialValue(List<UploadFile> initialValue) {
        this.upload.setFileList(initialValue);
        return this;
    }

    @Override
    public List<UploadFile> getEmptyValue() {
        return Collections.emptyList();
    }

    @Override
    public void setReadOnly(boolean readOnly) {
        this.upload.setDisabled(readOnly);
    }

    @Override
    public void setValue(List<UploadFile> value) {
        this.upload.setFileList(value);
    }

    @Override
    public List<UploadFile> getValue() {
        return this.upload.getFileList();
    }

    @Override
    public ProFormUploadButton setName(String name) {
        this.upload.setName(name);
        return this;
    }

    /**
     * 设置上传按钮图标。
     */
    public ProFormUploadButton setIcon(Icon icon) {
        this.button.setIcon(icon);
        return this;
    }

    /**
     * 设置上传按钮文本。
     */
    public ProFormUploadButton setTitle(String title) {
        this.button.setText(title);
        return this;
    }

    /**
     * 设置上传地址。
     */
    public ProFormUploadButton setAction(String action) {
        this.upload.setAction(action);
        return this;
    }

    /**
     * 设置接受的文件类型。
     */
    public ProFormUploadButton setAccept(String accept) {
        this.upload.setAccept(accept);
        return this;
    }

    /**
     * 设置最大上传文件数。
     */
    public ProFormUploadButton setMax(int max) {
        this.upload.setMaxCount(max);
        return this;
    }
}
