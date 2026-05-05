package org.example;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

public class Strategy {
    public static Runnable handleRequest(Socket clientSocket){
        return () -> {
            try {
                OutputStream stream = clientSocket.getOutputStream();
                String response = ResponseBuilder.buildResponseFrom("Hello how are you??");
                stream.write(response.getBytes());
                stream.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        };
    }
}
