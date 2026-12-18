package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\n\u0010\u0001\"\u00020\u00002\u00020\u0000*\n\u0010\u0003\"\u00020\u00022\u00020\u0002¨\u0006\u0004"}, d2 = {"Lio/ktor/utils/io/WriterJob;", "DecoderJob", "Lio/ktor/utils/io/ReaderJob;", "EncoderJob", "ktor-http-cio"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ChunkedTransferEncodingKt {
    public static final byte[] a;
    public static final byte[] b;

    static {
        Charset charset = Charsets.a;
        a = StringsKt.b("\r\n", charset);
        b = StringsKt.b("0\r\n\r\n", charset);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2 A[PHI: r9 r10 r11 r12
  0x00d2: PHI (r9v5 int) = (r9v4 int), (r9v11 int) binds: [B:34:0x00cf, B:18:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x00d2: PHI (r10v5 int) = (r10v4 int), (r10v11 int) binds: [B:34:0x00cf, B:18:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x00d2: PHI (r11v4 int) = (r11v3 int), (r11v8 int) binds: [B:34:0x00cf, B:18:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x00d2: PHI (r12v7 io.ktor.utils.io.ByteWriteChannel) = (r12v6 io.ktor.utils.io.ByteWriteChannel), (r12v11 io.ktor.utils.io.ByteWriteChannel) binds: [B:34:0x00cf, B:18:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e2, code lost:
    
        if (r12.g(r0) == r1) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(io.ktor.utils.io.ByteWriteChannel r9, byte[] r10, int r11, int r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.a(io.ktor.utils.io.ByteWriteChannel, byte[], int, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0097 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7 A[PHI: r10 r11 r12
  0x00a7: PHI (r10v5 int) = (r10v2 int), (r10v3 int), (r10v2 int) binds: [B:62:0x00db, B:73:0x00fd, B:36:0x00a3] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r11v5 int) = (r11v2 int), (r11v4 int), (r11v2 int) binds: [B:62:0x00db, B:73:0x00fd, B:36:0x00a3] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r12v6 long) = (r12v2 long), (r12v5 long), (r12v2 long) binds: [B:62:0x00db, B:73:0x00fd, B:36:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00de  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    /* JADX WARN: Code duplicated, block: B:77:0x0106  */
    /* JADX WARN: Code duplicated, block: B:79:0x011c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0078 -> B:23:0x007e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008e -> B:29:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:70:0x00f1
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(io.ktor.utils.io.ByteReadChannel r23, kotlin.coroutines.jvm.internal.ContinuationImpl r24) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.b(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (r7 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(io.ktor.utils.io.ByteReadChannel r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.io.IOException {
        /*
            boolean r0 = r7 instanceof io.ktor.http.cio.ChunkedTransferEncodingKt$skipCrLf$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.http.cio.ChunkedTransferEncodingKt$skipCrLf$1 r0 = (io.ktor.http.cio.ChunkedTransferEncodingKt$skipCrLf$1) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            io.ktor.http.cio.ChunkedTransferEncodingKt$skipCrLf$1 r0 = new io.ktor.http.cio.ChunkedTransferEncodingKt$skipCrLf$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.j
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            kotlin.ResultKt.b(r7)
            goto L5a
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r3
        L31:
            io.ktor.utils.io.ByteReadChannel r6 = r0.i
            kotlin.ResultKt.b(r7)
            goto L45
        L37:
            kotlin.ResultKt.b(r7)
            r0.i = r6
            r0.k = r5
            java.lang.Object r7 = io.ktor.utils.io.ByteReadChannelOperationsKt.n(r6, r0)
            if (r7 != r1) goto L45
            goto L59
        L45:
            java.lang.Number r7 = (java.lang.Number) r7
            byte r7 = r7.byteValue()
            r2 = 13
            if (r7 != r2) goto L6d
            r0.i = r3
            r0.k = r4
            java.lang.Object r7 = io.ktor.utils.io.ByteReadChannelOperationsKt.n(r6, r0)
            if (r7 != r1) goto L5a
        L59:
            return r1
        L5a:
            java.lang.Number r7 = (java.lang.Number) r7
            byte r6 = r7.byteValue()
            r7 = 10
            if (r6 != r7) goto L67
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L67:
            java.lang.String r6 = "Expected LF"
            defpackage.y5.j(r6)
            return r3
        L6d:
            java.lang.String r6 = "Expected CR"
            defpackage.y5.j(r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.c(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
