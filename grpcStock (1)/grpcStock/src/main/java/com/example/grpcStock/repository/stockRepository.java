package com.example.grpcStock.repository;

import com.example.grpcStock.model.stockModel;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;


public interface stockRepository extends ReactiveCrudRepository<stockModel, Long> {
    Mono<stockModel> findByName(String name);

}
