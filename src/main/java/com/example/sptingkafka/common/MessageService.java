package com.example.sptingkafka.common;

import org.apache.kafka.common.protocol.types.Field;

public interface MessageService {
    void send(String message);
}
