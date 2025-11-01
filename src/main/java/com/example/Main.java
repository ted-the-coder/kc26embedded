package com.example;

import io.quarkus.bootstrap.forkjoin.QuarkusForkJoinWorkerThreadFactory;
import org.keycloak.Keycloak;
import org.keycloak.quarkus.runtime.Environment;

public class Main {



    static {
        System.setProperty("java.util.logging.manager", "org.jboss.logmanager.LogManager");
        System.setProperty(Environment.KC_CONFIG_BUILT, "true");
        System.setProperty("quarkus.http.test-port", "${kc.http-port}");
        System.setProperty("quarkus.http.test-ssl-port", "${kc.https-port}");
        System.setProperty("java.util.concurrent.ForkJoinPool.common.threadFactory", QuarkusForkJoinWorkerThreadFactory.class.getName());
    }

    public static void main(String[] args) {
       Keycloak.builder().setVersion("26.4.1").start(args);
    }


}
