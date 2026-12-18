package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/utils/io/ChannelJob;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ReaderJob implements ChannelJob {
    public final CloseHookByteWriteChannel a;
    public final Job b;

    public ReaderJob(CloseHookByteWriteChannel closeHookByteWriteChannel, Job job) {
        this.a = closeHookByteWriteChannel;
        this.b = job;
    }

    @Override // io.ktor.utils.io.ChannelJob
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Job getB() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (r7.a.h(r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.ReaderJob$flushAndClose$1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ReaderJob$flushAndClose$1 r0 = (io.ktor.utils.io.ReaderJob$flushAndClose$1) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            io.ktor.utils.io.ReaderJob$flushAndClose$1 r0 = new io.ktor.utils.io.ReaderJob$flushAndClose$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.m
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r8)
            goto L76
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r5
        L31:
            int r2 = r0.j
            java.util.Iterator r6 = r0.i
            kotlin.ResultKt.b(r8)
            goto L4d
        L39:
            kotlin.ResultKt.b(r8)
            kotlinx.coroutines.Job r8 = r7.b
            kotlinx.coroutines.JobKt.e(r8)
            kotlinx.coroutines.JobSupport r8 = (kotlinx.coroutines.JobSupport) r8
            kotlin.sequences.Sequence r8 = r8.d()
            java.util.Iterator r8 = r8.getA()
            r2 = 0
            r6 = r8
        L4d:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L69
            java.lang.Object r8 = r6.next()
            kotlinx.coroutines.Job r8 = (kotlinx.coroutines.Job) r8
            r8.i(r5)
            r0.i = r6
            r0.j = r2
            r0.m = r4
            java.lang.Object r8 = r8.M(r0)
            if (r8 != r1) goto L4d
            goto L75
        L69:
            r0.i = r5
            r0.m = r3
            io.ktor.utils.io.CloseHookByteWriteChannel r7 = r7.a
            java.lang.Object r7 = r7.h(r0)
            if (r7 != r1) goto L76
        L75:
            return r1
        L76:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ReaderJob.b(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
