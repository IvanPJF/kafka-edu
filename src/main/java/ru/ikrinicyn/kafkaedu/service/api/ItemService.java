package ru.ikrinicyn.kafkaedu.service.api;

import ru.ikrinicyn.kafkaedu.controller.dto.request.ItemRequest;

public interface ItemService {

    void items(ItemRequest request);

}
