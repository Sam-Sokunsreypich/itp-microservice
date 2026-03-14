package co.istad.common.domain.valueobject;

import lombok.Getter;

import java.util.UUID;

public record AccountId(
        UUID value
) {
//    @Override
//    public String toString() {
//        return "AccountId{" +
//                "value=" + value +
//                '}';
//    }
}

//@Getter
//public class AccountId{
//    private final UUID value;
//    public AccountId(UUID value) {
//        this.value = value;
//    }
//    @Override
//    public String toString() {
//        return value.toString();
//    }
//    public UUID getValue() {
//        return value;
//    }
//}
