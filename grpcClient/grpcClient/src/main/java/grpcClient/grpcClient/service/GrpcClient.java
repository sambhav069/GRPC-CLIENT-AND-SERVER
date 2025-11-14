package grpcClient.grpcClient.service;

import com.example.grpcStock.stockPredictionServiceGrpc;
import com.example.grpcStock.stockReqMessage;
import com.example.grpcStock.stockResponseMessage;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.MoreExecutors;
import org.springframework.stereotype.Service;

@Service
public class GrpcClient {

    private final stockPredictionServiceGrpc.stockPredictionServiceFutureStub futureStub;
    private final ManagedChannel channel;

    public GrpcClient() {

        this.channel = ManagedChannelBuilder.forAddress("localhost", 9090)
                .usePlaintext() // disable TLS for local dev
                .build();

        this.futureStub = stockPredictionServiceGrpc.newFutureStub(channel);
    }

    public void getStockPrice(String stockName) {
        stockReqMessage request = stockReqMessage.newBuilder()
                .setNameOfStock(stockName)
                .build();

        ListenableFuture<stockResponseMessage> future = futureStub.getStockPrice(request);

        Futures.addCallback(future, new com.google.common.util.concurrent.FutureCallback<>() {
            @Override
            public void onSuccess(stockResponseMessage response) {
                System.out.println("Stock: " + response.getNameOfStock() +
                        ", Price: " + response.getPrice());
            }

            @Override
            public void onFailure(Throwable t) {
                System.err.println("RPC failed: " + t.getMessage());
            }
        }, MoreExecutors.directExecutor());
    }

    public void shutdown() {
        channel.shutdown();
    }
}