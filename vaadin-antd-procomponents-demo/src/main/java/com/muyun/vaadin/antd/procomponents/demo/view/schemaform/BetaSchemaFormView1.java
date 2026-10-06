package com.muyun.vaadin.antd.procomponents.demo.view.schemaform;


import cn.hutool.core.lang.Console;
import com.muyun.vaadin.antd.procomponents.schemaform.BetaSchemaForm;
import com.muyun.vaadin.antd.procomponents.schemaform.props.FormSchema;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.ArrayList;
import java.util.List;

/**
 * @author muyun
 */
@Route("demo/beta-schema-form1")
@SuppressWarnings("java:S1199")
public class BetaSchemaFormView1 extends Div {

    public BetaSchemaFormView1() {

        List<FormSchema> columnList = new ArrayList<>();
        {
            FormSchema column1 = new FormSchema();
            column1.setTitle("标题");
            column1.setDataIndex("title");
            column1.setWidth("m");
            {
                FormSchema.FormItemProps formItemProps = new FormSchema.FormItemProps();
                FormSchema.Rule rule1 = new FormSchema.Rule("此项为必填项", true);
                formItemProps.setRules(rule1);
                column1.setFormItemProps(formItemProps);
            }
            {
                FormSchema.ColProps colProps = new FormSchema.ColProps().setXs(24).setMd(12);
                column1.setColProps(colProps);
            }
            columnList.add(column1);
        }
        {
            FormSchema column2 = new FormSchema();
            column2.setTitle("创建时间");
            column2.setKey("showTime");
            column2.setDataIndex("createName");
            column2.setValueType("date");
            columnList.add(column2);
        }
        //
        BetaSchemaForm schemaForm = new BetaSchemaForm();
        schemaForm.setLayoutType("Form");
        schemaForm.addFinishListener(event -> {
            Console.log("event = " + event);
        });
        schemaForm.setColumns(columnList);

        super.add(schemaForm);

    }
}
