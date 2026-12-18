package io.ktor.client.engine.okhttp;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.request.HttpRequestData;
import io.ktor.utils.io.WriterScope;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.engine.okhttp.OkHttpEngineKt$toChannel$1", f = "OkHttpEngine.kt", l = {171, 180}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class OkHttpEngineKt$toChannel$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
    public Closeable j;
    public CoroutineContext k;
    public HttpRequestData l;
    public BufferedSource m;
    public Ref.IntRef n;
    public int o;
    public int p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ BufferedSource s;
    public final /* synthetic */ CoroutineContext t;
    public final /* synthetic */ HttpRequestData u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkHttpEngineKt$toChannel$1(BufferedSource bufferedSource, CoroutineContext coroutineContext, HttpRequestData httpRequestData, Continuation continuation) {
        super(2, continuation);
        this.s = bufferedSource;
        this.t = coroutineContext;
        this.u = httpRequestData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OkHttpEngineKt$toChannel$1 okHttpEngineKt$toChannel$1 = new OkHttpEngineKt$toChannel$1(this.s, this.t, this.u, continuation);
        okHttpEngineKt$toChannel$1.r = obj;
        return okHttpEngineKt$toChannel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OkHttpEngineKt$toChannel$1) create((WriterScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
    
        if (r13.g(r16) == r2) goto L31;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a6 -> B:8:0x0024). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object r1 = r0.r
            io.ktor.utils.io.WriterScope r1 = (io.ktor.utils.io.WriterScope) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r3 = r0.q
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L44
            if (r3 == r5) goto L32
            if (r3 != r4) goto L2c
            int r3 = r0.p
            int r7 = r0.o
            kotlin.jvm.internal.Ref$IntRef r8 = r0.n
            okio.BufferedSource r9 = r0.m
            io.ktor.client.request.HttpRequestData r10 = r0.l
            kotlin.coroutines.CoroutineContext r11 = r0.k
            java.io.Closeable r12 = r0.j
            kotlin.ResultKt.b(r17)     // Catch: java.lang.Throwable -> L28
        L24:
            r13 = r3
            r3 = r7
            r14 = r12
            goto L5a
        L28:
            r0 = move-exception
            r1 = r0
            goto Lb6
        L2c:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r0)
            return r6
        L32:
            int r3 = r0.p
            int r7 = r0.o
            kotlin.jvm.internal.Ref$IntRef r8 = r0.n
            okio.BufferedSource r9 = r0.m
            io.ktor.client.request.HttpRequestData r10 = r0.l
            kotlin.coroutines.CoroutineContext r11 = r0.k
            java.io.Closeable r12 = r0.j
            kotlin.ResultKt.b(r17)     // Catch: java.lang.Throwable -> L28
            goto L8e
        L44:
            kotlin.ResultKt.b(r17)
            okio.BufferedSource r12 = r0.s
            kotlin.jvm.internal.Ref$IntRef r3 = new kotlin.jvm.internal.Ref$IntRef     // Catch: java.lang.Throwable -> L28
            r3.<init>()     // Catch: java.lang.Throwable -> L28
            r7 = 0
            kotlin.coroutines.CoroutineContext r8 = r0.t
            io.ktor.client.request.HttpRequestData r9 = r0.u
            r13 = r7
            r11 = r8
            r10 = r9
            r9 = r12
            r14 = r9
            r8 = r3
            r3 = r13
        L5a:
            boolean r7 = r9.isOpen()     // Catch: java.lang.Throwable -> La9
            if (r7 == 0) goto Lad
            boolean r7 = kotlinx.coroutines.JobKt.i(r11)     // Catch: java.lang.Throwable -> La9
            if (r7 == 0) goto Lad
            int r7 = r8.f     // Catch: java.lang.Throwable -> La9
            if (r7 < 0) goto Lad
            io.ktor.utils.io.ByteWriteChannel r15 = r1.f     // Catch: java.lang.Throwable -> La9
            o3 r7 = new o3     // Catch: java.lang.Throwable -> La9
            r12 = 4
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> La9
            r0.r = r1     // Catch: java.lang.Throwable -> La9
            r0.j = r14     // Catch: java.lang.Throwable -> La9
            r0.k = r11     // Catch: java.lang.Throwable -> La9
            r0.l = r10     // Catch: java.lang.Throwable -> La9
            r0.m = r9     // Catch: java.lang.Throwable -> La9
            r0.n = r8     // Catch: java.lang.Throwable -> La9
            r0.o = r3     // Catch: java.lang.Throwable -> La9
            r0.p = r13     // Catch: java.lang.Throwable -> La9
            r0.q = r5     // Catch: java.lang.Throwable -> La9
            java.lang.Object r7 = io.ktor.utils.io.ByteWriteChannelOperations_jvmKt.a(r15, r7, r0)     // Catch: java.lang.Throwable -> La9
            if (r7 != r2) goto L8b
            goto La8
        L8b:
            r7 = r3
            r3 = r13
            r12 = r14
        L8e:
            io.ktor.utils.io.ByteWriteChannel r13 = r1.f     // Catch: java.lang.Throwable -> L28
            r0.r = r1     // Catch: java.lang.Throwable -> L28
            r0.j = r12     // Catch: java.lang.Throwable -> L28
            r0.k = r11     // Catch: java.lang.Throwable -> L28
            r0.l = r10     // Catch: java.lang.Throwable -> L28
            r0.m = r9     // Catch: java.lang.Throwable -> L28
            r0.n = r8     // Catch: java.lang.Throwable -> L28
            r0.o = r7     // Catch: java.lang.Throwable -> L28
            r0.p = r3     // Catch: java.lang.Throwable -> L28
            r0.q = r4     // Catch: java.lang.Throwable -> L28
            java.lang.Object r13 = r13.g(r0)     // Catch: java.lang.Throwable -> L28
            if (r13 != r2) goto L24
        La8:
            return r2
        La9:
            r0 = move-exception
            r1 = r0
            r12 = r14
            goto Lb6
        Lad:
            if (r14 == 0) goto Lc1
            r14.close()     // Catch: java.lang.Throwable -> Lb3
            goto Lc1
        Lb3:
            r0 = move-exception
            r6 = r0
            goto Lc1
        Lb6:
            if (r12 == 0) goto Lc0
            r12.close()     // Catch: java.lang.Throwable -> Lbc
            goto Lc0
        Lbc:
            r0 = move-exception
            kotlin.ExceptionsKt.a(r1, r0)
        Lc0:
            r6 = r1
        Lc1:
            if (r6 != 0) goto Lc6
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        Lc6:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.okhttp.OkHttpEngineKt$toChannel$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
