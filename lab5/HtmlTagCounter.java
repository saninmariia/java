
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import java.nio.charset.StandardCharsets;
import java.time.Duration;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class HtmlTagCounter {

    // Match opening HTML tags
    private static final Pattern TAG_PATTERN =
            Pattern.compile(
                    "<([a-zA-Z][a-zA-Z0-9:-]*)(?=\\s|/?>)"
            );

    // Read HTML from a URL
    public static String readHtml(String url)
            throws IOException, InterruptedException {

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(15))
                .followRedirects(
                        HttpClient.Redirect.NORMAL)
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(20))
                .header("User-Agent", "JavaLab5")
                .GET()
                .build();

        HttpResponse<InputStream> response =
                client.send(
                        request,
                        HttpResponse.BodyHandlers.ofInputStream());

        StringBuilder html = new StringBuilder();

        try (InputStream input = response.body()) {

            if (response.statusCode() != 200) {
                throw new IOException(
                        "HTTP error: " + response.statusCode());
            }

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            input,
                            StandardCharsets.UTF_8))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    html.append(line).append('\n');
                }
            }
        }

        return html.toString();
    }

    // Count HTML tags
    public static Map<String, Integer> countTags(String html) {

        Map<String, Integer> tags = new TreeMap<>();

        // Remove comments
        html = html.replaceAll("(?s)<!--.*?-->", "");

        // Remove contents of script and style elements
        html = html.replaceAll(
                "(?is)(<script\\b[^>]*>).*?(</script\\s*>)",
                "$1$2");

        html = html.replaceAll(
                "(?is)(<style\\b[^>]*>).*?(</style\\s*>)",
                "$1$2");

        Matcher matcher = TAG_PATTERN.matcher(html);

        while (matcher.find()) {

            String tag = matcher.group(1)
                    .toLowerCase(Locale.ROOT);

            tags.merge(tag, 1, Integer::sum);
        }

        return tags;
    }

    // Display tags in lexicographical order
    public static void displayAlphabetically(
            Map<String, Integer> tags) {

        System.out.println("\n=== Tags by Name ===");

        for (Map.Entry<String, Integer> entry
                : new TreeMap<>(tags).entrySet()) {

            System.out.printf(
                    "%-15s %d%n",
                    entry.getKey(),
                    entry.getValue());
        }
    }

    // Display tags by ascending frequency
    public static void displayByFrequency(
            Map<String, Integer> tags) {

        List<Map.Entry<String, Integer>> entries =
                new ArrayList<>(tags.entrySet());

        entries.sort(
                Comparator
                .comparingInt(
                        (Map.Entry<String, Integer> entry)
                                -> entry.getValue())
                .thenComparing(Map.Entry::getKey)
        );

        System.out.println("\n=== Tags by Frequency ===");

        for (Map.Entry<String, Integer> entry : entries) {

            System.out.printf(
                    "%-15s %d%n",
                    entry.getKey(),
                    entry.getValue());
        }
    }

    // Run task 5.3
    public static void run(String url)
            throws IOException, InterruptedException {

        System.out.println("\n=== TASK 5.3 ===");
        System.out.println("URL: " + url);

        String html = readHtml(url);

        Map<String, Integer> tags = countTags(html);

        if (tags.isEmpty()) {
            System.out.println("No HTML tags found.");
            return;
        }

        displayAlphabetically(tags);
        displayByFrequency(tags);

        int total = 0;

        for (int count : tags.values()) {
            total += count;
        }

        System.out.println("\nUnique tags: " + tags.size());
        System.out.println("Total opening tags: " + total);
    }
}
