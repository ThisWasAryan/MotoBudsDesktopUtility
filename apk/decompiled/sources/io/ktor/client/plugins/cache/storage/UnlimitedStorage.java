package io.ktor.client.plugins.cache.storage;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.gd;
import defpackage.p9;
import io.ktor.http.Url;
import io.ktor.util.collections.ConcurrentMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/storage/UnlimitedStorage;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class UnlimitedStorage implements CacheStorage {
    public final ConcurrentMap a = new ConcurrentMap();

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object a(Url url, Map map, Continuation continuation) {
        Set set = (Set) this.a.f.get(url);
        if (set != null) {
            CollectionsKt.S(set, new gd(map, 1));
        }
        return Unit.a;
    }

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object b(Url url, Map map, Continuation continuation) {
        for (Object obj : (Set) this.a.a(url, new p9(27))) {
            CachedResponseData cachedResponseData = (CachedResponseData) obj;
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (!Intrinsics.a(cachedResponseData.h.get(str), (String) entry.getValue())) {
                    }
                }
            }
            return obj;
        }
        return null;
    }

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object c(Url url, ContinuationImpl continuationImpl) {
        Set set = (Set) this.a.f.get(url);
        return set == null ? EmptySet.f : set;
    }

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object d(Url url, CachedResponseData cachedResponseData, ContinuationImpl continuationImpl) {
        Set set = (Set) this.a.a(url, new p9(26));
        if (!set.add(cachedResponseData)) {
            set.remove(cachedResponseData);
            set.add(cachedResponseData);
        }
        return Unit.a;
    }
}
