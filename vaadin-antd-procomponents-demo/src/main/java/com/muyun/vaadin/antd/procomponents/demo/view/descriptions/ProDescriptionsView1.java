package com.muyun.vaadin.antd.procomponents.demo.view.descriptions;


import com.muyun.vaadin.antd.button.Button;
import com.muyun.vaadin.antd.procomponents.common.schema.ValueEnumType;
import com.muyun.vaadin.antd.procomponents.descriptions.ProDescriptions;
import com.muyun.vaadin.antd.procomponents.descriptions.props.ProDescriptionsItem;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.Route;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author muyun
 */
@Route("demo/pro-descriptions1")
@SuppressWarnings("java:S1199")
public class ProDescriptionsView1 extends Div {


    public ProDescriptionsView1() {

        ProDescriptions descriptions = new ProDescriptions();
        descriptions.setColumnCount(2);
        descriptions.setTitle("高级定义列表");
        descriptions.setTooltip("包含了从服务器请求，columns等功能");

        List<ProDescriptionsItem> itemList = new ArrayList<>();

        //
        {
            ProDescriptionsItem item1 = new ProDescriptionsItem()
                    .setValueType("option")
                    .setValueComponent(new Button("提交"));
            itemList.add(item1);
            ProDescriptionsItem item2 = new ProDescriptionsItem()
                    .setValueType("option")
                    .setValueComponent(new Button("提交2"));
            itemList.add(item2);
        }
        //
        {
            ProDescriptionsItem item1 = new ProDescriptionsItem()
                    .setSpan(2)
                    .setValueType("text")
                    //   .setContentStyle(new ReactStyle().setMaxWidth("80%"))
                    .setRenderText("""
                            (_) => {
                                return _ + _;
                            }
                            """)
                    .setEllipsis(true)
                    .setLabel("文本")
                    .setValue("这是一段很长很长超级超级长的无意义说明文本并且重复了很多没有意义的词语，就是为了让它变得很长很长超级超级长");
            itemList.add(item1);
        }
        //
        {
            ProDescriptionsItem item1 = new ProDescriptionsItem()
                    .setLabel("金额")
                    .setTooltip("仅供参考，以实际为准")
                    .setValueType("money")
                    .setValue(100);
            itemList.add(item1);

            //
            ProDescriptionsItem item2 = new ProDescriptionsItem()
                    .setLabel("百分比")
                    .setValueType("percent")
                    .setValue(22);

            itemList.add(item2);
        }
        {
            Map<String, ValueEnumType> valueEnumMap = new HashMap<>();
            valueEnumMap.put("all", new ValueEnumType("全部", "Default"));
            valueEnumMap.put("open", new ValueEnumType("未解决", "Error"));
            valueEnumMap.put("closed", new ValueEnumType("已解决", "Success"));
            valueEnumMap.put("processing", new ValueEnumType("解决中", "Processing"));
            ProDescriptionsItem item1 = new ProDescriptionsItem()
                    .setLabel("选择框")
                    .setValueEnum(valueEnumMap)
                    .setValue("open");
            itemList.add(item1);
            //
            ProDescriptionsItem item2 = new ProDescriptionsItem()
                    .setLabel("选择框")
                    .setValueEnum(valueEnumMap)
                    .setValue("closed");
            itemList.add(item2);
        }

        {
            ProDescriptionsItem item1 = new ProDescriptionsItem()
                    .setLabel("进度条")
                    .setValueType("progress")
                    .setValue(40);
            itemList.add(item1);
            //
            ProDescriptionsItem item2 = new ProDescriptionsItem()
                    .setLabel("日期时间")
                    .setValueType("dateTime")
                    .setValue(System.currentTimeMillis());
            itemList.add(item2);
        }
        //
        {
            ProDescriptionsItem item1 = new ProDescriptionsItem()
                    .setLabel("日期")
                    .setValueType("date")
                    .setValue(System.currentTimeMillis());
            itemList.add(item1);
            //
            ProDescriptionsItem item2 = new ProDescriptionsItem()
                    .setLabel("日期区间")
                    .setValueType("dateTimeRange")
                    .setValue(new Long[]{System.currentTimeMillis() - 1000000000, System.currentTimeMillis()});
            itemList.add(item2);
        }
        //
        {
            ProDescriptionsItem item1 = new ProDescriptionsItem()
                    .setLabel("时间")
                    .setValueType("time")
                    .setValue(System.currentTimeMillis());
            itemList.add(item1);
            //
            ProDescriptionsItem item2 = new ProDescriptionsItem()
                    .setLabel("代码块")
                    .setValueType("code")
                    .setValue("""
                            yarn run v1.22.0
                            $ eslint --format=pretty ./packages
                            Done in 9.70s.""");
            itemList.add(item2);
        }
        //
        {
            ProDescriptionsItem item1 = new ProDescriptionsItem()
                    .setLabel("JSON 代码块")
                    .setValueType("jsonCode")
                    .setValue("""
                            {
                              "compilerOptions": {
                                "target": "esnext",
                                "moduleResolution": "node",
                                "jsx": "preserve",
                                "esModuleInterop": true,
                                "experimentalDecorators": true,
                                "strict": true,
                                "forceConsistentCasingInFileNames": true,
                                "noImplicitReturns": true,

                                "declaration": true,
                                "skipLibCheck": true
                              },
                              "include": ["**/src", "**/docs", "scripts", "**/demo", ".eslintrc.js"]
                            }
                            """);
            itemList.add(item1);
        }
        descriptions.setItems(itemList);
        super.add(descriptions);

    }
}
