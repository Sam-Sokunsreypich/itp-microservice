package co.istad.account.config;

import co.istad.account.domain.command.AccountCommandInterceptor;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.CommandBus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class AxonConfig {

    private final AccountCommandInterceptor interceptor;

    @Autowired
    public void configure(CommandBus commandBus) {
        commandBus.registerDispatchInterceptor(interceptor);
    }
}