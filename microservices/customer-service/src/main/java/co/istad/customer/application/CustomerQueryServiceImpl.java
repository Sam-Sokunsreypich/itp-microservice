package co.istad.customer.application;

import co.istad.common.domain.valueobject.CustomerId;
import co.istad.customer.application.dto.query.CustomerPageResponse;
import co.istad.customer.application.dto.query.CustomerResponse;
import co.istad.customer.application.projection.GetCustomerQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.axonframework.messaging.Message;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerQueryServiceImpl implements CustomerQueryService {

    private final QueryGateway queryGateway;
    private final EventStore eventStore;
;
    @Override
    public CustomerPageResponse getAllCustomers(int page, int size) {
        GetCustomerQuery getCustomerQuery = new GetCustomerQuery();
        getCustomerQuery.setPageNumber(page);
        getCustomerQuery.setPageSize(size);

        return  queryGateway.query(getCustomerQuery, ResponseTypes.instanceOf(CustomerPageResponse.class)).join();
    }
    @Override
    public CustomerResponse getCustomerById(UUID customerId) {
        CustomerId query = new CustomerId(customerId); // or however your query class is constructed
        return queryGateway.query(query, ResponseTypes.instanceOf(CustomerResponse.class)).join();
    }

    @Override
    public List<?> getCustomerHistory(UUID customerId) {

        return eventStore.readEvents(customerId.toString())
                .asStream()
                .map(Message::getPayload)
                .toList();
    }




}
