package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.SegmentKt;
import kotlinx.io.Sink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-io"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ByteWriteChannelOperations_jvmKt {
    public static Object a(ByteWriteChannel byteWriteChannel, Function1 function1, ContinuationImpl continuationImpl) {
        Buffer h = byteWriteChannel.j().getH();
        Segment segmentI = h.i(1);
        byte[] bArr = segmentI.a;
        int i = segmentI.c;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, bArr.length - i);
        byteBufferWrap.getClass();
        function1.i(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i;
        if (iPosition == 1) {
            segmentI.c += iPosition;
            h.h += (long) iPosition;
        } else {
            if (iPosition < 0 || iPosition > segmentI.a()) {
                j.u(segmentI.a(), e3.p("Invalid number of bytes written: ", iPosition, ". Should be in 0.."));
                return null;
            }
            if (iPosition != 0) {
                segmentI.c += iPosition;
                h.h += (long) iPosition;
            } else if (SegmentKt.b(segmentI)) {
                h.e();
            }
        }
        Object objG = byteWriteChannel.g(continuationImpl);
        return objG == CoroutineSingletons.f ? objG : Unit.a;
    }

    public static final Object b(ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer, ContinuationImpl continuationImpl) {
        Sink sinkJ = byteWriteChannel.j();
        sinkJ.getClass();
        byteBuffer.getClass();
        long j = sinkJ.getH().h;
        Buffer h = sinkJ.getH();
        h.getClass();
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        while (iRemaining > 0) {
            Segment segmentI = h.i(1);
            byte[] bArr = segmentI.a;
            int i = segmentI.c;
            int iMin = Math.min(iRemaining, bArr.length - i);
            byteBuffer.get(bArr, i, iMin);
            if (iMin == 1) {
                segmentI.c += iMin;
                h.h += (long) iMin;
            } else {
                if (iMin < 0 || iMin > segmentI.a()) {
                    j.u(segmentI.a(), e3.p("Invalid number of bytes written: ", iMin, ". Should be in 0.."));
                    break;
                }
                if (iMin != 0) {
                    segmentI.c += iMin;
                    h.h += (long) iMin;
                } else if (SegmentKt.b(segmentI)) {
                    h.e();
                }
            }
            iRemaining -= iMin;
        }
        long j2 = sinkJ.getH().h;
        sinkJ.e1();
        Object objG = byteWriteChannel.g(continuationImpl);
        return objG == CoroutineSingletons.f ? objG : Unit.a;
    }
}
