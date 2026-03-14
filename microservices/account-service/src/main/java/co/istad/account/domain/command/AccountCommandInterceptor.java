package co.istad.account.domain.command;

import co.istad.account.application.ports.output.client.CustomerAcl;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.CommandMessage;
import org.axonframework.messaging.MessageDispatchInterceptor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.BiFunction;

@Component
@RequiredArgsConstructor
public class AccountCommandInterceptor implements MessageDispatchInterceptor<CommandMessage<?>> {

    private final CustomerAcl customerAcl;

    @Override
    public BiFunction<Integer, CommandMessage<?>, CommandMessage<?>> handle(List<? extends CommandMessage<?>> messages) {
        return (index, commandMessage) -> {

            if (commandMessage.getPayload() instanceof CreateAccountCommand cmd) {
                boolean allowed = customerAcl.findCustomerById(cmd.customerId().getValue());
                if (!allowed) {
                    throw new IllegalStateException("Customer not found");
                }
            }

            return commandMessage;
        };
    }
}
