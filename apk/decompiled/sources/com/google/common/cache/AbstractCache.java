package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class AbstractCache<K, V> implements Cache<K, V> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SimpleStatsCounter implements StatsCounter {
        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public final void a() {
            throw null;
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public final void b() {
            throw null;
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public final void c(long j) {
            throw null;
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public final void d(long j) {
            throw null;
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public final void e() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface StatsCounter {
        void a();

        void b();

        void c(long j);

        void d(long j);

        void e();
    }
}
