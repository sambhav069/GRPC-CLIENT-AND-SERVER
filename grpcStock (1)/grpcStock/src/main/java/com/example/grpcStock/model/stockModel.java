package com.example.grpcStock.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("stocks")
public class stockModel {
    @Id
    private Long id;
    private String name;
    private Integer price;


}
