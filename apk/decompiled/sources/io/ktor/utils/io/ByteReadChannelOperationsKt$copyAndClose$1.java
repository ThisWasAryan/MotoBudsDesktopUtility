package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {132, 133, 142, 142}, m = "copyAndClose", v = 1)
final class ByteReadChannelOperationsKt$copyAndClose$1 extends ContinuationImpl {
    public ByteReadChannel i;
    public ByteWriteChannel j;
    public Throwable k;
    public long l;
    public /* synthetic */ Object m;
    public int n;

    /* JADX WARN: Code duplicated, block: B:21:0x004c A[Catch: all -> 0x0039, PHI: r0 r7 r9
  0x004c: PHI (r0v6 ??) = (r0v4 ??), (r0v12 ??), (r0v13 ??) binds: [B:20:0x0045, B:27:0x007c, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r7v3 long) = (r7v1 long), (r7v2 long), (r7v6 long) binds: [B:20:0x0045, B:27:0x007c, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r9v3 io.ktor.utils.io.ByteReadChannel) = 
  (r9v1 io.ktor.utils.io.ByteReadChannel)
  (r9v2 io.ktor.utils.io.ByteReadChannel)
  (r9v5 io.ktor.utils.io.ByteReadChannel)
 binds: [B:20:0x0045, B:27:0x007c, B:13:0x0035] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0035, B:21:0x004c, B:23:0x0052, B:26:0x006e, B:29:0x007f, B:37:0x009b, B:18:0x0041), top: B:48:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0052 A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0035, B:21:0x004c, B:23:0x0052, B:26:0x006e, B:29:0x007f, B:37:0x009b, B:18:0x0041), top: B:48:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e A[Catch: all -> 0x0039, PHI: r0 r7 r9
  0x006e: PHI (r0v5 ??) = (r0v14 ??), (r0v15 ??) binds: [B:24:0x006b, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r7v2 long) = (r7v4 long), (r7v5 long) binds: [B:24:0x006b, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r9v2 io.ktor.utils.io.ByteReadChannel) = (r9v3 io.ktor.utils.io.ByteReadChannel), (r9v4 io.ktor.utils.io.ByteReadChannel) binds: [B:24:0x006b, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0035, B:21:0x004c, B:23:0x0052, B:26:0x006e, B:29:0x007f, B:37:0x009b, B:18:0x0041), top: B:48:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r0v6, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007c -> B:21:0x004c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            r12.m = r13
            int r0 = r12.n
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r12.n = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            r2 = 0
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r0 == 0) goto L45
            if (r0 == r6) goto L3b
            if (r0 == r5) goto L2f
            if (r0 == r4) goto L28
            if (r0 == r3) goto L21
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r12)
            return r2
        L21:
            java.lang.Throwable r12 = r12.k
            kotlin.ResultKt.b(r13)
            goto Lb6
        L28:
            long r0 = r12.l
            kotlin.ResultKt.b(r13)
            goto L95
        L2f:
            long r7 = r12.l
            io.ktor.utils.io.ByteWriteChannel r0 = r12.j
            io.ktor.utils.io.ByteReadChannel r9 = r12.i
            kotlin.ResultKt.b(r13)     // Catch: java.lang.Throwable -> L39
            goto L4c
        L39:
            r13 = move-exception
            goto L9c
        L3b:
            long r7 = r12.l
            io.ktor.utils.io.ByteWriteChannel r0 = r12.j
            io.ktor.utils.io.ByteReadChannel r9 = r12.i
            kotlin.ResultKt.b(r13)     // Catch: java.lang.Throwable -> L39
            goto L6e
        L45:
            kotlin.ResultKt.b(r13)
            r7 = 0
            r0 = r2
            r9 = r0
        L4c:
            boolean r13 = r9.f()     // Catch: java.lang.Throwable -> L39
            if (r13 != 0) goto L7f
            kotlinx.io.Buffer r13 = r9.getD()     // Catch: java.lang.Throwable -> L39
            kotlinx.io.Sink r10 = r0.j()     // Catch: java.lang.Throwable -> L39
            long r10 = r13.g(r10)     // Catch: java.lang.Throwable -> L39
            long r7 = r7 + r10
            r12.i = r9     // Catch: java.lang.Throwable -> L39
            r12.j = r0     // Catch: java.lang.Throwable -> L39
            r12.l = r7     // Catch: java.lang.Throwable -> L39
            r12.n = r6     // Catch: java.lang.Throwable -> L39
            java.lang.Object r13 = r0.g(r12)     // Catch: java.lang.Throwable -> L39
            if (r13 != r1) goto L6e
            goto Lb4
        L6e:
            r12.i = r9     // Catch: java.lang.Throwable -> L39
            r12.j = r0     // Catch: java.lang.Throwable -> L39
            r12.l = r7     // Catch: java.lang.Throwable -> L39
            r12.n = r5     // Catch: java.lang.Throwable -> L39
            io.ktor.utils.io.ByteReadChannel$Companion r13 = io.ktor.utils.io.ByteReadChannel.a     // Catch: java.lang.Throwable -> L39
            java.lang.Object r13 = r9.e(r6, r12)     // Catch: java.lang.Throwable -> L39
            if (r13 != r1) goto L4c
            goto Lb4
        L7f:
            java.lang.Throwable r13 = r9.c()     // Catch: java.lang.Throwable -> L39
            if (r13 != 0) goto L9b
            r12.i = r2
            r12.j = r2
            r12.l = r7
            r12.n = r4
            java.lang.Object r12 = r0.h(r12)
            if (r12 != r1) goto L94
            goto Lb4
        L94:
            r0 = r7
        L95:
            java.lang.Long r12 = new java.lang.Long
            r12.<init>(r0)
            return r12
        L9b:
            throw r13     // Catch: java.lang.Throwable -> L39
        L9c:
            r9.b(r13)     // Catch: java.lang.Throwable -> La3
            io.ktor.utils.io.ByteWriteChannelOperationsKt.a(r0, r13)     // Catch: java.lang.Throwable -> La3
            throw r13     // Catch: java.lang.Throwable -> La3
        La3:
            r13 = move-exception
            r12.i = r2
            r12.j = r2
            r12.k = r13
            r12.l = r7
            r12.n = r3
            java.lang.Object r12 = r0.h(r12)
            if (r12 != r1) goto Lb5
        Lb4:
            return r1
        Lb5:
            r12 = r13
        Lb6:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt$copyAndClose$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
