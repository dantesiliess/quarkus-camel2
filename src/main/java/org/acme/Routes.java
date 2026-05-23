package org.acme;

import jakarta.enterprise.context.ApplicationScoped;
import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.spi.annotations.Component;

@ApplicationScoped
public class Routes  extends RouteBuilder {

    @Override
    public void configure(){
        restConfiguration()
                .component("platform-http");

        from("platform-http:/hello")
                .routeId("1")
                .setBody(simple("stuff"));

        from("platform-http:/movie")
                .routeId("movie")
                //.setBody(simple("movie"))
                .to("direct:movie");

        from("direct:movie")

                .toD("https://imdb.iamidiotareyoutoo.com/search?q=Spiderman&bridgeEndpoint=true");

        rest("/api")
                .get("/hello2")
                .to("direct:hi");

        from("direct:hi")
                .setBody(constant("Hello"));


        from("direct:increment")
                .routeId("increment-route")
                .process(exchange -> {

                    int id = exchange.getIn().getBody(Integer.class);

                    exchange.getMessage().setBody(id + 1);
                });

//direct:routeme
        from("direct:routeme")
                .routeId("routeme")
                .setHeader("targetUrl", simple("${body.url}"))
              .process(exchange -> {

                    MyEchange<RequestModel> ret= exchange.getIn().getBody(MyEchange.class);
                    ret.setMessage(ret.getMessage()+" route camel");
                    exchange.getMessage().setBody(ret);
                     })
                .setHeader(Exchange.HTTP_METHOD, constant("GET"))
                .setHeader(Exchange.CONTENT_TYPE, constant("application/json"))
                //.setBody(simple(""))
                .log("camel endpoint")
                .log("${header.targetUrl}")
                .toD("${header.targetUrl}&bridgeEndpoint=true");
        /*
            rest("camel-api")
                    .get("/helloCamel")
                    .to("direct:hello")
                    .get("/bye")
                    .consumes("application/json")
                    .to("direct:bye");

            from("direct:hello")
                    .transform().constant("Hello kiki");

            from("direct:bye")
                    .transform().constant("bye kiki");
        */
    }
}
