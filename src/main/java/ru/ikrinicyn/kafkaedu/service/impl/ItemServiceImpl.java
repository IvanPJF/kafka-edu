package ru.ikrinicyn.kafkaedu.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import ru.ikrinicyn.kafkaedu.controller.dto.request.ItemDto;
import ru.ikrinicyn.kafkaedu.controller.dto.request.ItemRequest;
import ru.ikrinicyn.kafkaedu.kafka.producer.KafkaItemSender;
import ru.ikrinicyn.kafkaedu.kafka.message.ItemMessage;
import ru.ikrinicyn.kafkaedu.service.api.ItemService;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final KafkaItemSender kafkaItemSender;

    @Override
    public void items(ItemRequest request) {
        if (!CollectionUtils.isEmpty(request.getItems())) {
            request.getItems().forEach(this::itemSend);
        }
    }

    private void itemSend(ItemDto item) {
        kafkaItemSender.send(ItemMessage.builder()
                .name(item.getName())
                .description(item.getDescription())
                .build());
    }
}
