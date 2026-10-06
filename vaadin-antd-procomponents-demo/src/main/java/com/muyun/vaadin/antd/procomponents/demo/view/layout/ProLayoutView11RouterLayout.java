package com.muyun.vaadin.antd.procomponents.demo.view.layout;


import com.muyun.vaadin.antd.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route(value = "demo/pro-layout11", layout = ProLayoutView1.class)
@SuppressWarnings("java:S1199")
public class ProLayoutView11RouterLayout extends Div {

    public ProLayoutView11RouterLayout() {
        //

        add(new Span("View content 11"));

        //
        Button button = new Button("Click me");
        button.addClickListener(event -> {
            event.getSource().getUI().ifPresent(ui -> ui.navigate("demo/pro-layout10"));
        });
        add(button);

        // 使用路由作为id
        setId("demo/pro-layout11");
    }
}
