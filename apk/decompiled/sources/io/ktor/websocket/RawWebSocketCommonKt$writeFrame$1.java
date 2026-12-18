package io.ktor.websocket;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.io.Buffer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.websocket.RawWebSocketCommonKt", f = "RawWebSocketCommon.kt", l = {186, 196, 199, 200, 208, 214}, m = "writeFrame", v = 1)
final class RawWebSocketCommonKt$writeFrame$1 extends ContinuationImpl {
    public ByteWriteChannel i;
    public Frame j;
    public Buffer k;
    public int l;
    public int m;
    public int n;
    public int o;
    public /* synthetic */ Object p;
    public int q;

    /* JADX WARN: Code duplicated, block: B:29:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00da  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f9  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ed, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.f(r12, r7, r0) == r2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f0, code lost:
    
        r4 = r1;
        r6 = r7;
        r7 = r11;
        r8 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x010c, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.h(r12, (short) r7, r0) == r2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0133, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.g(r13, r1, r0) == r2) goto L42;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
