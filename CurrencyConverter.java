import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class CurrencyConverter {

    public static double getExchangeRate(String baseCurrency, String targetCurrency) {

        try {
            String apiUrl = "https://api.exchangerate-api.com/v4/latest/" + baseCurrency;

            URL url = new URL(apiUrl);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            // Convert response to String
            String json = response.toString();

          
            String searchKey = "\"" + targetCurrency + "\":";

            int start = json.indexOf(searchKey);

            if (start == -1) {
                return 0;
            }

            start = start + searchKey.length();

            int end = json.indexOf(",", start);

            if (end == -1) {
                end = json.indexOf("}", start);
            }

            String rate = json.substring(start, end);

            return Double.parseDouble(rate);

        } catch (Exception e) {
            System.out.println("Error fetching exchange rate!");
            e.printStackTrace();
        }

        return 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Currency Converter =====");

        System.out.print("Enter Base Currency (e.g. USD, INR, EUR): ");
        String baseCurrency = sc.next().toUpperCase();

        System.out.print("Enter Target Currency (e.g. USD, INR, EUR): ");
        String targetCurrency = sc.next().toUpperCase();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        double exchangeRate = getExchangeRate(baseCurrency, targetCurrency);

        if (exchangeRate == 0) {
            System.out.println("Invalid currency code!");
        } else {

            double convertedAmount = amount * exchangeRate;

            System.out.println("\n===== Conversion Result =====");
            System.out.println(amount + " " + baseCurrency + " = "
                    + convertedAmount + " " + targetCurrency);
        }

        sc.close();
    }
}