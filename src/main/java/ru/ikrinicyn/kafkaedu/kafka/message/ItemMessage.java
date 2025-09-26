package ru.ikrinicyn.kafkaedu.kafka.message;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import lombok.extern.jackson.Jacksonized;

@ToString
@Getter
@Builder
@Jacksonized
public class ItemMessage {

    private String name;
    private String description;

}
