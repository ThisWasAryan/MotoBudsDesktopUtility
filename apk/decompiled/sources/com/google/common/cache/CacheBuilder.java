package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Ascii;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.base.Ticker;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class CacheBuilder<K, V> {
    public static final Supplier c = Suppliers.a(new AnonymousClass1());
    public static final Ticker d = new AnonymousClass2();
    public LocalCache.Strength.AnonymousClass3 a;
    public Supplier b;

    /* JADX INFO: renamed from: com.google.common.cache.CacheBuilder$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 extends Ticker {
        @Override // com.google.common.base.Ticker
        public final long a() {
            return 0L;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class NullListener implements RemovalListener<Object, Object> {
        public static final NullListener f;
        public static final /* synthetic */ NullListener[] g;

        static {
            NullListener nullListener = new NullListener("INSTANCE", 0);
            f = nullListener;
            g = new NullListener[]{nullListener};
        }

        public static NullListener valueOf(String str) {
            return (NullListener) Enum.valueOf(NullListener.class, str);
        }

        public static NullListener[] values() {
            return (NullListener[]) g.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class OneWeigher implements Weigher<Object, Object> {
        public static final OneWeigher f;
        public static final /* synthetic */ OneWeigher[] g;

        static {
            OneWeigher oneWeigher = new OneWeigher("INSTANCE", 0);
            f = oneWeigher;
            g = new OneWeigher[]{oneWeigher};
        }

        public static OneWeigher valueOf(String str) {
            return (OneWeigher) Enum.valueOf(OneWeigher.class, str);
        }

        public static OneWeigher[] values() {
            return (OneWeigher[]) g.clone();
        }
    }

    static {
        Logger.getLogger(CacheBuilder.class.getName());
    }

    public static CacheBuilder b() {
        CacheBuilder cacheBuilder = new CacheBuilder();
        cacheBuilder.b = c;
        return cacheBuilder;
    }

    public final LoadingCache a(CacheLoader cacheLoader) {
        return new LocalCache.LocalLoadingCache(new LocalCache(this, cacheLoader));
    }

    public final void c() {
        LocalCache.Strength.AnonymousClass3 anonymousClass3 = this.a;
        Preconditions.m(anonymousClass3 == null, "Key strength was already set to %s", anonymousClass3);
        this.a = LocalCache.Strength.g;
    }

    public final String toString() {
        MoreObjects.ToStringHelper toStringHelperB = MoreObjects.b(this);
        LocalCache.Strength.AnonymousClass3 anonymousClass3 = this.a;
        if (anonymousClass3 != null) {
            toStringHelperB.a(Ascii.a(anonymousClass3.toString()), "keyStrength");
        }
        return toStringHelperB.toString();
    }

    /* JADX INFO: renamed from: com.google.common.cache.CacheBuilder$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements AbstractCache.StatsCounter {
        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public final void a() {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public final void b() {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public final void e() {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public final void c(long j) {
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public final void d(long j) {
        }
    }
}
