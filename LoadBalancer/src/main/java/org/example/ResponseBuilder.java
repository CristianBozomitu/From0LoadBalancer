package org.example;

public class ResponseBuilder {
    public static String buildResponseFrom(String content){
        return "HTTP/1.1 200 OK\r\n" +
                "Content-Type: text/plain\r\n" +
                "Content-Length: " + content.length() + "\r\n" +
                "Connection: keep-alive\r\n" +
                "\r\n" + content;
    }
}
