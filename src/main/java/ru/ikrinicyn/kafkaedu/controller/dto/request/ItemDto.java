package ru.ikrinicyn.kafkaedu.controller.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.extern.jackson.Jacksonized;

@Getter
@Builder
@Jacksonized
public class ItemDto {

    private String name;
    private String description;

}
