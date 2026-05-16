package com.flowaid.server.versioning.infrastructure.cache;

import com.flowaid.server.versioning.domain.model.FilePath;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Component
public class VersionCacheManager {

    private final ConcurrentMap<String, CachedEntry> cache = new ConcurrentHashMap<>();

    static class CachedEntry {
        final byte[] content;
        final String versionId;
        final boolean dirty;

        CachedEntry(byte[] content, String versionId, boolean dirty) {
            this.content = content;
            this.versionId = versionId;
            this.dirty = dirty;
        }
    }

    @Nullable
    public CachedEntry get(FilePath path) {
        return cache.get(path.value());
    }

    public Optional<byte[]> getContent(FilePath path) {
        CachedEntry entry = cache.get(path.value());
        if (entry != null) {
            return Optional.of(entry.content);
        }
        return Optional.empty();
    }

    public void put(FilePath path, byte[] content, String versionId) {
        cache.put(path.value(), new CachedEntry(content, versionId, false));
    }

    public void markDirty(FilePath path) {
        cache.computeIfPresent(path.value(), (k, entry) ->
                new CachedEntry(entry.content, entry.versionId, true));
    }

    public void evict(FilePath path) {
        cache.remove(path.value());
    }

    public void clear() {
        cache.clear();
    }
}
