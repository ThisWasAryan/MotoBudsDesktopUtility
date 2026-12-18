package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import io.ktor.utils.io.pool.ByteBufferPool;
import java.nio.ByteBuffer;
import java.util.zip.Checksum;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DeflaterKt {
    public static final byte[] a = new byte[7];
    public static final CoroutineName b = new CoroutineName("encoder-deflate-writer");
    public static final CoroutineName c = new CoroutineName("encoder-deflate-reader");

    /* JADX WARN: Code duplicated, block: B:58:0x012c A[Catch: all -> 0x01b8, TRY_LEAVE, TryCatch #6 {all -> 0x01b8, blocks: (B:85:0x01e7, B:56:0x0126, B:58:0x012c, B:78:0x01bb, B:80:0x01c1, B:92:0x0213), top: B:107:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0149  */
    /* JADX WARN: Code duplicated, block: B:64:0x015a A[Catch: all -> 0x01a3, TryCatch #0 {all -> 0x01a3, blocks: (B:62:0x0152, B:64:0x015a, B:66:0x0166, B:73:0x01a9, B:74:0x01b0), top: B:95:0x0152 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0166 A[Catch: all -> 0x01a3, TryCatch #0 {all -> 0x01a3, blocks: (B:62:0x0152, B:64:0x015a, B:66:0x0166, B:73:0x01a9, B:74:0x01b0), top: B:95:0x0152 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0199  */
    /* JADX WARN: Code duplicated, block: B:69:0x019b  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a9 A[Catch: all -> 0x01a3, TryCatch #0 {all -> 0x01a3, blocks: (B:62:0x0152, B:64:0x015a, B:66:0x0166, B:73:0x01a9, B:74:0x01b0), top: B:95:0x0152 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00ae: MOVE (r1 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:175), block:B:37:0x00ab */
    /* JADX WARN: Path cross not found for [B:108:0x002c, B:41:0x00c9], limit reached: 107 */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v19, types: [io.ktor.utils.io.pool.ObjectPool] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r21v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.zip.Deflater] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01b1 -> B:107:0x0126). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(io.ktor.utils.io.ByteReadChannel r19, io.ktor.utils.io.ByteWriteChannel r20, boolean r21, io.ktor.utils.io.pool.ObjectPool r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DeflaterKt.a(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, boolean, io.ktor.utils.io.pool.ObjectPool, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(ByteWriteChannel byteWriteChannel, Deflater deflater, ByteBuffer byteBuffer, Function0 function0, ContinuationImpl continuationImpl) {
        DeflaterKt$deflateWhile$1 deflaterKt$deflateWhile$1;
        if (continuationImpl instanceof DeflaterKt$deflateWhile$1) {
            deflaterKt$deflateWhile$1 = (DeflaterKt$deflateWhile$1) continuationImpl;
            int i = deflaterKt$deflateWhile$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                deflaterKt$deflateWhile$1.n = i - Integer.MIN_VALUE;
            } else {
                deflaterKt$deflateWhile$1 = new DeflaterKt$deflateWhile$1(continuationImpl);
            }
        } else {
            deflaterKt$deflateWhile$1 = new DeflaterKt$deflateWhile$1(continuationImpl);
        }
        Object obj = deflaterKt$deflateWhile$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = deflaterKt$deflateWhile$1.n;
        if (i2 == 0) {
            ResultKt.b(obj);
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Function0 function1 = deflaterKt$deflateWhile$1.l;
            ByteBuffer byteBuffer2 = deflaterKt$deflateWhile$1.k;
            Deflater deflater2 = deflaterKt$deflateWhile$1.j;
            ByteWriteChannel byteWriteChannel2 = deflaterKt$deflateWhile$1.i;
            ResultKt.b(obj);
            function0 = function1;
            byteWriteChannel = byteWriteChannel2;
            byteBuffer = byteBuffer2;
            deflater = deflater2;
        }
        while (((Boolean) function0.invoke()).booleanValue()) {
            byteBuffer.clear();
            if (byteBuffer.hasRemaining()) {
                byteBuffer.position(byteBuffer.position() + deflater.deflate(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining()));
            }
            byteBuffer.flip();
            deflaterKt$deflateWhile$1.i = byteWriteChannel;
            deflaterKt$deflateWhile$1.j = deflater;
            deflaterKt$deflateWhile$1.k = byteBuffer;
            deflaterKt$deflateWhile$1.l = function0;
            deflaterKt$deflateWhile$1.n = 1;
            if (ByteWriteChannelOperations_jvmKt.b(byteWriteChannel, byteBuffer, deflaterKt$deflateWhile$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.a;
    }

    public static ByteReadChannel c(ByteReadChannel byteReadChannel, boolean z, CoroutineContext coroutineContext) {
        ByteBufferPool byteBufferPool = ByteBufferPoolKt.a;
        byteReadChannel.getClass();
        byteBufferPool.getClass();
        coroutineContext.getClass();
        return ByteWriteChannelOperationsKt.j(GlobalScope.f, coroutineContext.G(b), new DeflaterKt$deflated$1(byteReadChannel, z, byteBufferPool, null)).a;
    }

    public static ByteWriteChannel d(ByteWriteChannel byteWriteChannel, boolean z, CoroutineContext coroutineContext) {
        ByteBufferPool byteBufferPool = ByteBufferPoolKt.a;
        byteWriteChannel.getClass();
        byteBufferPool.getClass();
        coroutineContext.getClass();
        return ByteReadChannelOperationsKt.B(coroutineContext.G(c), new DeflaterKt$deflated$2(byteWriteChannel, z, byteBufferPool, null)).a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.d(r7, io.ktor.util.DeflaterKt.a, 0, 7, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(io.ktor.utils.io.ByteWriteChannel r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.util.DeflaterKt$putGzipHeader$1
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.util.DeflaterKt$putGzipHeader$1 r0 = (io.ktor.util.DeflaterKt$putGzipHeader$1) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            io.ktor.util.DeflaterKt$putGzipHeader$1 r0 = new io.ktor.util.DeflaterKt$putGzipHeader$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.j
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.k
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L40
            if (r2 == r6) goto L3a
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2e
            kotlin.ResultKt.b(r8)
            goto L70
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r3
        L34:
            io.ktor.utils.io.ByteWriteChannel r7 = r0.i
            kotlin.ResultKt.b(r8)
            goto L61
        L3a:
            io.ktor.utils.io.ByteWriteChannel r7 = r0.i
            kotlin.ResultKt.b(r8)
            goto L54
        L40:
            kotlin.ResultKt.b(r8)
            r8 = -29921(0xffffffffffff8b1f, float:NaN)
            short r8 = java.lang.Short.reverseBytes(r8)
            r0.i = r7
            r0.k = r6
            java.lang.Object r8 = io.ktor.utils.io.ByteWriteChannelOperationsKt.h(r7, r8, r0)
            if (r8 != r1) goto L54
            goto L6f
        L54:
            r0.i = r7
            r0.k = r5
            r8 = 8
            java.lang.Object r8 = io.ktor.utils.io.ByteWriteChannelOperationsKt.c(r7, r8, r0)
            if (r8 != r1) goto L61
            goto L6f
        L61:
            r0.i = r3
            r0.k = r4
            r8 = 0
            r2 = 7
            byte[] r3 = io.ktor.util.DeflaterKt.a
            java.lang.Object r7 = io.ktor.utils.io.ByteWriteChannelOperationsKt.d(r7, r3, r8, r2, r0)
            if (r7 != r1) goto L70
        L6f:
            return r1
        L70:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DeflaterKt.e(io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.e(r8, r9, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(io.ktor.utils.io.ByteWriteChannel r8, java.util.zip.CRC32 r9, java.util.zip.Deflater r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            boolean r0 = r11 instanceof io.ktor.util.DeflaterKt$putGzipTrailer$1
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.util.DeflaterKt$putGzipTrailer$1 r0 = (io.ktor.util.DeflaterKt$putGzipTrailer$1) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            io.ktor.util.DeflaterKt$putGzipTrailer$1 r0 = new io.ktor.util.DeflaterKt$putGzipTrailer$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.l
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r11)
            goto L67
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r8)
            return r5
        L31:
            java.util.zip.Deflater r10 = r0.j
            io.ktor.utils.io.ByteWriteChannel r8 = r0.i
            kotlin.ResultKt.b(r11)
            goto L52
        L39:
            kotlin.ResultKt.b(r11)
            long r6 = r9.getValue()
            int r9 = (int) r6
            int r9 = java.lang.Integer.reverseBytes(r9)
            r0.i = r8
            r0.j = r10
            r0.l = r4
            java.lang.Object r9 = io.ktor.utils.io.ByteWriteChannelOperationsKt.e(r8, r9, r0)
            if (r9 != r1) goto L52
            goto L66
        L52:
            int r9 = r10.getTotalIn()
            int r9 = java.lang.Integer.reverseBytes(r9)
            r0.i = r5
            r0.j = r5
            r0.l = r3
            java.lang.Object r8 = io.ktor.utils.io.ByteWriteChannelOperationsKt.e(r8, r9, r0)
            if (r8 != r1) goto L67
        L66:
            return r1
        L67:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DeflaterKt.f(io.ktor.utils.io.ByteWriteChannel, java.util.zip.CRC32, java.util.zip.Deflater, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void g(Checksum checksum, ByteBuffer byteBuffer) {
        checksum.getClass();
        byteBuffer.getClass();
        if (!byteBuffer.hasArray()) {
            j.x("buffer need to be array-backed");
            return;
        }
        checksum.update(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
    }
}
