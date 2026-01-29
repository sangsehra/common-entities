package com.entities.common.common_entities;

import java.util.List;

public class Records {

    public record UserCreatedEvent(
            Long userId,
            String name
    ) {}

    public record OrderRequestEvent(
            String requestId,
            Long userId
    ) {}

    public record OrderResponseEvent(
            String requestId,
            List<String> orderName
    ) {}
}
