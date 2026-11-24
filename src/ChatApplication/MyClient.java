package ChatApplication;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class MyClient {
    public static void main(String[] args){
        try{
            Socket s = new Socket("localhost", 6666);

            DataOutputStream dos = new DataOutputStream(s.getOutputStream());
            dos.writeUTF("Hello Server");

            DataInputStream dis = new DataInputStream(s.getInputStream());
            String str = (String)dis.readUTF();
            System.out.println("Server Message: " + str);

            dos.flush();
            dos.close();
            s.close();
        }catch (Exception e){
            System.out.println(e);
        }
    }
}
