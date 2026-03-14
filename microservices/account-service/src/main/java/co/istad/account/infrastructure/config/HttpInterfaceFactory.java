package co.istad.account.infrastructure.config;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;

@Component
@RequiredArgsConstructor
public class HttpInterfaceFactory {

    private final WebClient.Builder loadbalancerWebClientBuilder;

    // 2nd method invoke 1st method
    public <T> T createLoadBalanceClient(String baseUrl, Class<T> interfaceClass) {


        WebClient webClient = loadbalancerWebClientBuilder
                .baseUrl(baseUrl)
                .build();
        return createClient(webClient, interfaceClass);
    }

    // 1st method
    public <T> T createClient(WebClient webClient, Class<T> interfaceClass) {
        HttpServiceProxyFactory factory = HttpServiceProxyFactory
                .builderFor(WebClientAdapter.create(webClient))
                .build();
        return factory.createClient(interfaceClass);
    }
}
