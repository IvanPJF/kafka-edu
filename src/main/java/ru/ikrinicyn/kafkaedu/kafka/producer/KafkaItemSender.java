package ru.ikrinicyn.kafkaedu.kafka.producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.ikrinicyn.kafkaedu.kafka.message.ItemMessage;

@Service
public class KafkaItemSender {

    private final String topic;
    private final KafkaTemplate<String, ItemMessage> kafkaTemplate;

    public KafkaItemSender(KafkaTemplate<String, ItemMessage> kafkaTemplate,
                           @Value("${kafka.topic.kafka-edu.item.name}") String topic) {
        this.topic = topic;
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(ItemMessage message) {
        kafkaTemplate.send(topic, message);
    }
}
