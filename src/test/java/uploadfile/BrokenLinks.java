package uploadfile;

import java.net.HttpURLConnection;
import java.net.URL;

public class BrokenLinks {

    public static void main(String[] args) throws Exception {

        String link = "https://testautomationpractice.blogspot.com/p/error-code-404.html";

        URL url = new URL(link);

        HttpURLConnection conn =(HttpURLConnection) url.openConnection();

        conn.connect();

        int responseCode = conn.getResponseCode();

        if(responseCode >= 400) {
            System.out.println("Broken Link : " + responseCode);
        }
        else {
            System.out.println("Valid Link : " + responseCode);
        }

        conn.disconnect();
    }
}
