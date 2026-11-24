package ChatApplication;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class MyServer {
    public static void main(String[] args) {
        try{
            ServerSocket ss = new ServerSocket(6666);
            Socket s = ss.accept(); //establises connection

            DataInputStream dis = new DataInputStream(s.getInputStream());
            String str = (String)dis.readUTF(); // return utf to string
            System.out.println("Client Message: " + str);

            DataOutputStream dos = new DataOutputStream(s.getOutputStream());
            dos.writeUTF("Hello Client");

            dos.flush();
            dos.close();
            ss.close();
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
