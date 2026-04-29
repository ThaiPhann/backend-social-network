package com.thaiphan.backendsocialnetwork.entity;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "image")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Message {
    @MongoId
    String id;

    String content;
}
