package co.istad.account.infrastructure.config;

import co.istad.account.infrastructure.client.CustomerClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HttpInterfaceConfig {

    @Bean
    public CustomerClient customerClient(HttpInterfaceFactory factory) {
        return factory.createLoadBalanceClient("http://customer", CustomerClient.class);
    }
}
