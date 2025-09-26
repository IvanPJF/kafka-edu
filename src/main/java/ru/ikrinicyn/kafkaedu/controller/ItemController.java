package ru.ikrinicyn.kafkaedu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.ikrinicyn.kafkaedu.controller.dto.request.ItemRequest;
import ru.ikrinicyn.kafkaedu.service.api.ItemService;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "${api.prefix.public}/items")
public class ItemController {

    private final ItemService itemService;

    @PostMapping
    public void items(@RequestBody ItemRequest request) {
        itemService.items(request);
    }

}
