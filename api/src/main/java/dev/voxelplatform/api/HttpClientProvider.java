package dev.voxelplatform.api;

import java.net.http.HttpClient;
import java.time.Duration;

public final class HttpClientProvider {
    private HttpClientProvider() {}

    public static HttpClient create() {
        return HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(20))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
    }
}
