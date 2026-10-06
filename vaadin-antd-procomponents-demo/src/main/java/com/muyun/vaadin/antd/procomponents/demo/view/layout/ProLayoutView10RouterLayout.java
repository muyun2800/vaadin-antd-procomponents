package com.muyun.vaadin.antd.procomponents.demo.view.layout;


import com.muyun.vaadin.antd.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.router.Route;

/**
 * @author muyun
 */
@Route(value = "demo/pro-layout10", layout = ProLayoutView1.class)
@SuppressWarnings("java:S1199")
public class ProLayoutView10RouterLayout extends Div {

    public ProLayoutView10RouterLayout() {
        //

        add(new Span("View content 10"));

        //
        Button button = new Button("Click me");
        button.addClickListener(event -> {
            event.getSource().getUI().ifPresent(ui -> ui.navigate("demo/pro-layout11"));
        });
        add(button);

        // 使用路由作为id
        setId("demo/pro-layout10");
    }
}
