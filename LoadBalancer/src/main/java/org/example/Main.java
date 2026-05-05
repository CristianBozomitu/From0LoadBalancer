package org.example;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        ServerSocket serverSocket = new ServerSocket(8080);


        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
        while (!serverSocket.isClosed()) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("Connection accepted at:" + LocalDateTime.now());
            System.out.println("Connection from" + clientSocket.getInetAddress());
            executor.submit(Strategy.handleRequest(clientSocket));
            }
        System.out.println("Connection closed at:" + LocalDateTime.now());


    }
}