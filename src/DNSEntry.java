import java.util.*;

class DNSEntry {

    String ip;
    long expiryTime;

    DNSEntry(String ip, long ttl) {
        this.ip = ip;
        this.expiryTime = System.currentTimeMillis() + ttl * 1000;
    }
}

class DNSCache {

    private Map<String, DNSEntry> cache = new HashMap<>();

    public String resolve(String domain) {

        DNSEntry entry = cache.get(domain);

        if (entry != null && entry.expiryTime > System.currentTimeMillis()) {
            return "Cache HIT: " + entry.ip;
        }

        String ip = queryUpstreamDNS(domain);

        cache.put(domain, new DNSEntry(ip, 300));

        return "Cache MISS: " + ip;
    }

    private String queryUpstreamDNS(String domain) {

        return "172.217.14." + new Random().nextInt(255);
    }
}