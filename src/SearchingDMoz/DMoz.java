package SearchingDMoz;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;

public class DMoz {
    static void main(String[] args) {
        String target = "";
        for (int i = 0; i < args.length; i++) {
            target += args[i] + " ";
        }
        target.trim();

        QueryString query = new QueryString();
        query.add("q", target);
        try {
            URL url = new URL("https://www.odp.org/search/?" + query);
            System.out.println(url);
            try (InputStream in = new BufferedInputStream(url.openStream())) {
                InputStreamReader theHTML = new InputStreamReader(in);
                int c;
                while((c = theHTML.read()) != -1) {
                    System.out.print((char) c);
                }
            }
        } catch (MalformedURLException e) {
           System.err.println(e);
        } catch (IOException ex) {
            System.err.println(ex);
        }
    }
}
