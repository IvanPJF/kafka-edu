package ru.ikrinicyn.kafkaedu.controller.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Getter
@Builder
@Jacksonized
public class ItemRequest {

    private List<ItemDto> items;

}
