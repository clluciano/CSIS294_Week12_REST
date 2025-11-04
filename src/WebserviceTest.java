import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class WebserviceTest {
 public static void main(String[] args) {

     String sUrl =
             "https://www.alphavantage.co/query?function=GLOBAL_QUOTE&symbol=IBM&apikey=demo";
     String sReceivedJson = "";
     String sTemp;
     try {
         URL url = new URL(sUrl);

         BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));
         while (null != (sTemp = br.readLine())) {
             sReceivedJson += sTemp;
         }

         System.out.println(sReceivedJson);
     }
     catch (Exception ex) {
         ex.printStackTrace();
     }
 }
}