package io.ktor.utils.io.jvm.nio;

import defpackage.e3;
import defpackage.j;
import io.ktor.utils.io.ByteWriteChannel;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.SegmentKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
@DebugMetadata(c = "io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt", f = "WriteSuspendSession.kt", l = {59}, m = "writeWhile", v = 1)
@SourceDebugExtension
final class WriteSuspendSessionKt$writeWhile$1 extends ContinuationImpl {
    public ByteWriteChannel i;
    public Function1 j;
    public Ref.BooleanRef k;
    public int l;
    public /* synthetic */ Object m;
    public int n;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Ref.BooleanRef booleanRef;
        Function1 function1;
        ByteWriteChannel byteWriteChannel;
        this.m = obj;
        int i2 = (this.n | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.n = i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i2 == 0) {
            ResultKt.b(obj);
            i = 0;
            booleanRef = new Ref.BooleanRef();
            function1 = null;
            byteWriteChannel = null;
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.l;
            booleanRef = this.k;
            function1 = this.j;
            byteWriteChannel = this.i;
            ResultKt.b(obj);
        }
        while (!booleanRef.f) {
            Buffer h = byteWriteChannel.j().getH();
            Segment segmentI = h.i(1);
            byte[] bArr = segmentI.a;
            int i3 = segmentI.c;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i3, bArr.length - i3);
            byteBufferWrap.getClass();
            booleanRef.f = !((Boolean) function1.i(byteBufferWrap)).booleanValue();
            int iPosition = byteBufferWrap.position() - i3;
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
            this.i = byteWriteChannel;
            this.j = function1;
            this.k = booleanRef;
            this.l = i;
            this.n = 1;
            if (byteWriteChannel.g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.a;
    }
}
