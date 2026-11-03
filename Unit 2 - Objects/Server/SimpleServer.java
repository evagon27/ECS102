package Server;

import java.util.*;
import java.io.*;
import java.net.*;

public class SimpleServer {
    private ServerSocket serverSocket;
    private Socket socket;
    private PrintWriter out;
    private Scanner in;

    public SimpleServer(int port) throws Exception{
        serverSocket = new ServerSocket(port);
    }

    public void acceptClient() throws Exception{
        socket = serverSocket.accept();
        in = new Scanner (socket.getInputStream());
        out = new PrintWriter (socket.getOutputStream());
    }

    public String recieveMessage(){
        return in.nextLine();
    }

    public void sendMessage(String msg){
        out.println(msg);
    }

    public void close() throws Exception{
        serverSocket.close();
        socket.close();
        in.close();
        out.close();
    }

    public static void main() throws Exception{
        SimpleServer smp = new SimpleServer(9090);
        smp.acceptClient();
        while(true){
            smp.sendMessage("hello");
            String msg = smp.recieveMessage();
            System.out.print("Reply "+msg);
            if(msg.equals("stop")){
                break;
            }
        }
        smp.close();
    }
}