package io.ktor.client.plugins.cache.storage;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteChannel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCacheUnsafe$2$1$1", f = "FileCacheStorage.kt", l = {156, 158}, m = "invokeSuspend", v = 1)
final class FileCacheStorage$writeCacheUnsafe$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Iterator j;
    public int k;
    public final /* synthetic */ ByteChannel l;
    public final /* synthetic */ List m;
    public final /* synthetic */ FileCacheStorage n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$writeCacheUnsafe$2$1$1(ByteChannel byteChannel, List list, FileCacheStorage fileCacheStorage, Continuation continuation) {
        super(2, continuation);
        this.l = byteChannel;
        this.m = list;
        this.n = fileCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FileCacheStorage$writeCacheUnsafe$2$1$1(this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileCacheStorage$writeCacheUnsafe$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x0036->B:24:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.e(r5, r7, r6) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r1 = r6.k
            java.util.List r2 = r6.m
            r3 = 2
            r4 = 1
            io.ktor.utils.io.ByteChannel r5 = r6.l
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L16
            java.util.Iterator r1 = r6.j
            kotlin.ResultKt.b(r7)
            goto L36
        L16:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            r6 = 0
            return r6
        L1d:
            kotlin.ResultKt.b(r7)
            goto L31
        L21:
            kotlin.ResultKt.b(r7)
            int r7 = r2.size()
            r6.k = r4
            java.lang.Object r7 = io.ktor.utils.io.ByteWriteChannelOperationsKt.e(r5, r7, r6)
            if (r7 != r0) goto L31
            goto L4e
        L31:
            java.util.Iterator r7 = r2.iterator()
            r1 = r7
        L36:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L4f
            java.lang.Object r7 = r1.next()
            io.ktor.client.plugins.cache.storage.CachedResponseData r7 = (io.ktor.client.plugins.cache.storage.CachedResponseData) r7
            r6.j = r1
            r6.k = r3
            io.ktor.client.plugins.cache.storage.FileCacheStorage r2 = r6.n
            java.lang.Object r7 = io.ktor.client.plugins.cache.storage.FileCacheStorage.g(r2, r5, r7, r6)
            if (r7 != r0) goto L36
        L4e:
            return r0
        L4f:
            r5.a()
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCacheUnsafe$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
