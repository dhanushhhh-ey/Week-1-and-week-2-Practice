import java.util.*;

class TokenBucket {

    int tokens;
    long lastRefill;

    int maxTokens = 1000;

    TokenBucket() {
        tokens = maxTokens;
        lastRefill = System.currentTimeMillis();
    }
}

class RateLimiter {

    Map<String, TokenBucket> clients = new HashMap<>();

    public synchronized boolean checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId, new TokenBucket());

        TokenBucket bucket = clients.get(clientId);

        long now = System.currentTimeMillis();

        if (now - bucket.lastRefill > 3600000) {
            bucket.tokens = bucket.maxTokens;
            bucket.lastRefill = now;
        }

        if (bucket.tokens > 0) {
            bucket.tokens--;
            return true;
        }

        return false;
    }
}