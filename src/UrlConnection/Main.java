package UrlConnection;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

public class Main {

    static void main(String[] args) throws ClassNotFoundException {
        if(args.length > 0) {
            try {
                URL u = new URL(args[0]);
                URLConnection urlConnection = u.openConnection();
                System.out.println(urlConnection.getContentType());
                System.out.println(urlConnection.getContentLength());
                System.out.println(urlConnection.getDate());
                try (InputStream raw = urlConnection.getInputStream()) {
                    InputStream buffer = new BufferedInputStream(raw);
                    Reader reader = new InputStreamReader(buffer);
                    int c;
                    while ((c = reader.read()) != -1) {
                        System.out.print((char) c);
                    }
                }
            } catch (MalformedURLException e) {
                System.out.println("url is not parseable");
            } catch (IOException e) {
                System.out.println("error reading from url " + e);
            }
        } else {
            System.out.println("what are you doing bro");
        }
    }
}
