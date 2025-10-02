package com.redhat.consulting.reproducer;

import org.springframework.stereotype.Component;

@Component
public class ReproducerRouteBuilder extends org.apache.camel.builder.RouteBuilder {

    @Override
    public void configure() {
        from("mllp://0.0.0.0:30001")
            .routeId("R0_Receiver")
            .to("direct://publish");

        from("direct://publish")
            .routeId("R1_Producer")
            .to("log:out");
    }
}
