package com.example.votecommentservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class VoteCommentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(VoteCommentServiceApplication.class, args);
    }

}
