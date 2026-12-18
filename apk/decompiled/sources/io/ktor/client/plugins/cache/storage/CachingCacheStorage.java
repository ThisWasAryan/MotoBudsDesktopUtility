package io.ktor.client.plugins.cache.storage;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.Url;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cache/storage/CachingCacheStorage;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CachingCacheStorage implements CacheStorage {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object a(Url url, Map map, Continuation continuation) {
        CachingCacheStorage$remove$1 cachingCacheStorage$remove$1;
        if (continuation instanceof CachingCacheStorage$remove$1) {
            cachingCacheStorage$remove$1 = (CachingCacheStorage$remove$1) continuation;
            int i = cachingCacheStorage$remove$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                cachingCacheStorage$remove$1.l = i - Integer.MIN_VALUE;
            } else {
                cachingCacheStorage$remove$1 = new CachingCacheStorage$remove$1(this, (ContinuationImpl) continuation);
            }
        } else {
            cachingCacheStorage$remove$1 = new CachingCacheStorage$remove$1(this, (ContinuationImpl) continuation);
        }
        Object obj = cachingCacheStorage$remove$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = cachingCacheStorage$remove$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            cachingCacheStorage$remove$1.i = url;
            cachingCacheStorage$remove$1.l = 1;
            throw null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            throw null;
        }
        ResultKt.b(obj);
        cachingCacheStorage$remove$1.i = null;
        cachingCacheStorage$remove$1.l = 2;
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object b(Url url, Map map, Continuation continuation) {
        CachingCacheStorage$find$1 cachingCacheStorage$find$1;
        if (continuation instanceof CachingCacheStorage$find$1) {
            cachingCacheStorage$find$1 = (CachingCacheStorage$find$1) continuation;
            int i = cachingCacheStorage$find$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                cachingCacheStorage$find$1.k = i - Integer.MIN_VALUE;
            } else {
                cachingCacheStorage$find$1 = new CachingCacheStorage$find$1(this, (ContinuationImpl) continuation);
            }
        } else {
            cachingCacheStorage$find$1 = new CachingCacheStorage$find$1(this, (ContinuationImpl) continuation);
        }
        Object obj = cachingCacheStorage$find$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = cachingCacheStorage$find$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            throw null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object c(Url url, ContinuationImpl continuationImpl) {
        CachingCacheStorage$findAll$1 cachingCacheStorage$findAll$1;
        if (continuationImpl instanceof CachingCacheStorage$findAll$1) {
            cachingCacheStorage$findAll$1 = (CachingCacheStorage$findAll$1) continuationImpl;
            int i = cachingCacheStorage$findAll$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                cachingCacheStorage$findAll$1.k = i - Integer.MIN_VALUE;
            } else {
                cachingCacheStorage$findAll$1 = new CachingCacheStorage$findAll$1(this, continuationImpl);
            }
        } else {
            cachingCacheStorage$findAll$1 = new CachingCacheStorage$findAll$1(this, continuationImpl);
        }
        Object obj = cachingCacheStorage$findAll$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = cachingCacheStorage$findAll$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            throw null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.b(obj);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public final Object d(Url url, CachedResponseData cachedResponseData, ContinuationImpl continuationImpl) {
        CachingCacheStorage$store$1 cachingCacheStorage$store$1;
        if (continuationImpl instanceof CachingCacheStorage$store$1) {
            cachingCacheStorage$store$1 = (CachingCacheStorage$store$1) continuationImpl;
            int i = cachingCacheStorage$store$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                cachingCacheStorage$store$1.l = i - Integer.MIN_VALUE;
            } else {
                cachingCacheStorage$store$1 = new CachingCacheStorage$store$1(this, continuationImpl);
            }
        } else {
            cachingCacheStorage$store$1 = new CachingCacheStorage$store$1(this, continuationImpl);
        }
        Object obj = cachingCacheStorage$store$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = cachingCacheStorage$store$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            cachingCacheStorage$store$1.i = url;
            cachingCacheStorage$store$1.l = 1;
            throw null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            throw null;
        }
        ResultKt.b(obj);
        cachingCacheStorage$store$1.i = null;
        cachingCacheStorage$store$1.l = 2;
        throw null;
    }
}
