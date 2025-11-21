package com.example.tcc.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "products_document")
@CompoundIndex(name = "compound_index", def = "{'id':-1")
public class Products {
    @Id
    ObjectId id;
    String productCode; // format: xxxx-xxxx-xxxx-xxxx
    LocalDateTime date;
}
