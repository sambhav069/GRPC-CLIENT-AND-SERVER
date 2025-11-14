package com.example.grpcStock.Service;

import com.example.grpcStock.repository.stockRepository;
import com.example.grpcStock.stockPredictionServiceGrpc;
import com.example.grpcStock.stockReqMessage;
import com.example.grpcStock.stockResponseMessage;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;

import reactor.core.publisher.Mono;

@org.springframework.grpc.server.service.GrpcService
@RequiredArgsConstructor
public class StockGrpcStockImpl extends stockPredictionServiceGrpc.stockPredictionServiceImplBase {

    private final stockRepository stockRepository;

    @Override
    public void getStockPrice(stockReqMessage request, StreamObserver<stockResponseMessage> responseObserver) {
        stockRepository.findByName(request.getNameOfStock())
                .map(stock -> stockResponseMessage.newBuilder()
                        .setNameOfStock(stock.getName())
                        .setPrice(stock.getPrice())
                        .build())
                .switchIfEmpty(Mono.fromRunnable(() ->
                        responseObserver.
                                onError(new RuntimeException("Stock not found: " + request.getNameOfStock()))
                ))
                .subscribe(
                        response -> {
                            responseObserver.onNext(response);
                            responseObserver.onCompleted();
                        },
                        responseObserver::onError
                );
    }
}