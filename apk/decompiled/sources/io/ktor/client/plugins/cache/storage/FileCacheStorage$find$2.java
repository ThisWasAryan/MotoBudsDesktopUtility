package io.ktor.client.plugins.cache.storage;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.http.Url;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$find$2", f = "FileCacheStorage.kt", l = {98}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class FileCacheStorage$find$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CachedResponseData>, Object> {
    public int j;
    public final /* synthetic */ FileCacheStorage k;
    public final /* synthetic */ Url l;
    public final /* synthetic */ Map m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$find$2(FileCacheStorage fileCacheStorage, Url url, Map map, Continuation continuation) {
        super(2, continuation);
        this.k = fileCacheStorage;
        this.l = url;
        this.m = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FileCacheStorage$find$2(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileCacheStorage$find$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            Url url = this.l;
            FileCacheStorage fileCacheStorage = this.k;
            FileCacheStorage.e(fileCacheStorage, url);
            this.j = 1;
            FileCacheStorage.f(fileCacheStorage, this);
            return coroutineSingletons;
        }
        if (i != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        for (Object obj2 : (Set) obj) {
            CachedResponseData cachedResponseData = (CachedResponseData) obj2;
            Map map = this.m;
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (!Intrinsics.a(cachedResponseData.h.get(str), (String) entry.getValue())) {
                    }
                }
            }
            return obj2;
        }
        return null;
    }
}
