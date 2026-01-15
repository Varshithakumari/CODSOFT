import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task4 {
    private static final String API_URL = "https://open.er-api.com/v6/latest/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HttpClient client = HttpClient.newHttpClient();

        System.out.println("=== Real-Time Currency Converter ===");

        try {
            System.out.print("Enter Base Currency (e.g., USD, EUR, INR): ");
            String baseCurrency = scanner.next().toUpperCase();

            System.out.print("Enter Target Currency (e.g., JPY, GBP, CAD): ");
            String targetCurrency = scanner.next().toUpperCase();
            System.out.print("Enter Amount to convert: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid amount. Exiting.");
                return;
            }
            double amount = scanner.nextDouble();
            System.out.println("Fetching exchange rates...");
            String url = API_URL + baseCurrency;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                String jsonResponse = response.body();
                double exchangeRate = extractRateFromJSON(jsonResponse, targetCurrency);

                if (exchangeRate != -1) {
                    double convertedAmount = amount * exchangeRate;
                    System.out.println("\n--- Conversion Result ---");
                    System.out.printf("Exchange Rate: 1 %s = %.4f %s%n", baseCurrency, exchangeRate, targetCurrency);
                    System.out.printf("Converted Amount: %.2f %s%n", convertedAmount, targetCurrency);
                } else {
                    System.out.println("Error: Could not find rate for " + targetCurrency + ". Please check the currency code.");
                }

            } else {
                System.out.println("Error: API request failed with status " + response.statusCode());
                System.out.println("Please check if the base currency '" + baseCurrency + "' is valid.");
            }

        } catch (IOException | InterruptedException e) {
            System.out.println("Network Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
    private static double extractRateFromJSON(String json, String targetCurrency) {
        String patternString = "\"" + targetCurrency + "\":\\s*([\\d\\.]+)";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }
        return -1; 
    }
}