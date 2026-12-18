package io.ktor.client.plugins.cache.storage;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.http.Url;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$store$2", f = "FileCacheStorage.kt", l = {271, 274, 275}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class FileCacheStorage$store$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Mutex j;
    public int k;
    public int l;
    public int m;
    public int n;
    public final /* synthetic */ FileCacheStorage o;
    public final /* synthetic */ Url p;
    public final /* synthetic */ CachedResponseData q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$store$2(FileCacheStorage fileCacheStorage, Url url, CachedResponseData cachedResponseData, Continuation continuation) {
        super(2, continuation);
        this.o = fileCacheStorage;
        this.p = url;
        this.q = cachedResponseData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FileCacheStorage$store$2(this.o, this.p, this.q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        FileCacheStorage$store$2 fileCacheStorage$store$2 = (FileCacheStorage$store$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        fileCacheStorage$store$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.n;
        if (i == 0) {
            ResultKt.b(obj);
            FileCacheStorage.e(this.o, this.p);
            throw null;
        }
        try {
            if (i == 1) {
                int i2 = this.l;
                int i3 = this.k;
                ResultKt.b(obj);
                this.j = null;
                this.k = i3;
                this.l = i2;
                this.m = 0;
                this.n = 2;
                throw null;
            }
            if (i != 2) {
                if (i != 3) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex = this.j;
                try {
                    ResultKt.b(obj);
                    mutex.d(null);
                    return Unit.a;
                } catch (Throwable th) {
                    th = th;
                    mutex.d(null);
                    throw th;
                }
            }
            int i4 = this.m;
            int i5 = this.l;
            int i6 = this.k;
            ResultKt.b(obj);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Set) obj).iterator();
            if (it.hasNext()) {
                Map map = ((CachedResponseData) it.next()).h;
                throw null;
            }
            ArrayList arrayListO = CollectionsKt.O(null, arrayList);
            this.j = null;
            this.k = i6;
            this.l = i5;
            this.m = i4;
            this.n = 3;
            try {
                FileCacheStorage.h(null, null, arrayListO, this);
                throw null;
            } catch (Throwable th2) {
                th = th2;
                mutex = null;
                mutex.d(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
