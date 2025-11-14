package grpcClient.grpcClient;

import grpcClient.grpcClient.service.GrpcClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GrpcClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(GrpcClientApplication.class, args);
    }

    // Run after app starts
    @Bean
    CommandLineRunner testGrpc(GrpcClient grpcClient) {
        return args -> {
            System.out.println("=== Testing gRPC call ===");
            grpcClient.getStockPrice("FinServe"); // should print "TechNova, 789"
        };
    }
}