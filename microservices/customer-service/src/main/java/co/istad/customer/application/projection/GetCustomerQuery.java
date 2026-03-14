package co.istad.customer.application.projection;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class GetCustomerQuery {
    private Integer pageNumber;
    private Integer pageSize;
}
