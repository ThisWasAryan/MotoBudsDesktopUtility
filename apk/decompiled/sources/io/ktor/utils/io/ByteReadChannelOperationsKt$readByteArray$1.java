package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {224}, m = "readByteArray", v = 1)
final class ByteReadChannelOperationsKt$readByteArray$1 extends ContinuationImpl {
    public ByteReadChannel i;
    public Buffer j;
    public Sink k;
    public int l;
    public int m;
    public int n;
    public /* synthetic */ Object o;
    public int p;

    /* JADX WARN: Code duplicated, block: B:11:0x003e  */
    /* JADX WARN: Code duplicated, block: B:13:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x005c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x005c -> B:15:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            r10.o = r11
            int r0 = r10.p
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r10.p = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L28
            if (r0 != r3) goto L22
            int r0 = r10.n
            int r2 = r10.m
            int r4 = r10.l
            kotlinx.io.Sink r5 = r10.k
            kotlinx.io.Buffer r6 = r10.j
            io.ktor.utils.io.ByteReadChannel r7 = r10.i
            kotlin.ResultKt.b(r11)
            goto L60
        L22:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r10)
            return r2
        L28:
            kotlin.ResultKt.b(r11)
            kotlinx.io.Buffer r11 = new kotlinx.io.Buffer
            r11.<init>()
            r0 = 0
            r5 = r11
            r6 = r5
            r11 = r0
            r4 = r11
        L35:
            kotlinx.io.Buffer r7 = r5.getH()
            long r7 = r7.h
            int r7 = (int) r7
            if (r7 >= r4) goto L6e
            kotlinx.io.Buffer r7 = r5.getH()
            long r7 = r7.h
            int r7 = (int) r7
            int r7 = r4 - r7
            r10.i = r2
            r10.j = r6
            r10.k = r5
            r10.l = r4
            r10.m = r11
            r10.n = r0
            r10.p = r3
            java.lang.Object r7 = io.ktor.utils.io.ByteReadChannelOperationsKt.w(r2, r7, r10)
            if (r7 != r1) goto L5c
            return r1
        L5c:
            r9 = r2
            r2 = r11
            r11 = r7
            r7 = r9
        L60:
            kotlinx.io.Source r11 = (kotlinx.io.Source) r11
            r5.getClass()
            r11.getClass()
            r5.J0(r11)
            r11 = r2
            r2 = r7
            goto L35
        L6e:
            byte[] r10 = kotlinx.io.SourcesKt.b(r6)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
