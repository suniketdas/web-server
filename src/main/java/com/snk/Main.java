package com.snk;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.*;


public class Main {
    public static void main(String[] args) {
        int portNo = 8080;

        try (ServerSocket serverSocket = new ServerSocket(portNo)) {
            System.out.println("Server listening on port: " + portNo);
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected!");

            PrintWriter socketOut = new PrintWriter(clientSocket.getOutputStream(), true);

            socketOut.println("HTTP/1.1 200 OK");           // Status line
            socketOut.println("Content-Type: text/plain");  // Header
            socketOut.println();                            // Blank line (required!)
            socketOut.println("Hello World!");              // Body
        } catch (SocketException e) {
            System.out.println("An error occurred while accessing the socket: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("An IO error occurred while reading/writing to the socket: " + e.getMessage());
        }
    }
}