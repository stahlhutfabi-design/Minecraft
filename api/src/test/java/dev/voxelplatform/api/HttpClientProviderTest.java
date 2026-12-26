package dev.voxelplatform.api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class HttpClientProviderTest {
    @Test
    void createsConfiguredHttpClient() {
        assertNotNull(HttpClientProvider.create());
    }
}
