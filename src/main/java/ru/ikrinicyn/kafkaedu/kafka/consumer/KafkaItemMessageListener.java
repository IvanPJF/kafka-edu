package ru.ikrinicyn.kafkaedu.kafka.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import ru.ikrinicyn.kafkaedu.kafka.message.ItemMessage;

@Slf4j
@Component
public class KafkaItemMessageListener {

    @KafkaListener(topics = "${kafka.topic.kafka-edu.item.name}",
            autoStartup = "${kafka.topic.kafka-edu.item.auto-startup}",
            groupId = "${spring.kafka.consumer.group-id}")
    public void listen(@Header(KafkaHeaders.OFFSET) Long offset,
                       @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
                       @Payload ItemMessage message,
                       Acknowledgment acknowledgment) {
        try {
            log.info("[partition={},offset={}] Starting: {}", partition, offset, message);
            acknowledgment.acknowledge();
            log.info("[partition={},offset={}] Successfully processed and acknowledged", partition, offset);
        } catch (Exception exception) {
            log.error("[partition={},offset={}] Error processing message: {}", partition, offset, exception.getMessage(), exception);
            throw exception;
        }
    }
}
