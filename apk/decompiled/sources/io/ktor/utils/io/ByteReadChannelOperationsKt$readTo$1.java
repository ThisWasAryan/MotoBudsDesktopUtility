package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.core.ByteReadPacketKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.io.RawSink;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {184}, m = "readTo", v = 1)
final class ByteReadChannelOperationsKt$readTo$1 extends ContinuationImpl {
    public ByteReadChannel i;
    public RawSink j;
    public long k;
    public long l;
    public /* synthetic */ Object m;
    public int n;

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0040 -> B:37:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0053 -> B:23:0x0054). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        RawSink rawSink;
        long j;
        long j2;
        Throwable th;
        Throwable thC;
        this.m = obj;
        int i = (this.n | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.n = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ByteReadChannel byteReadChannel = null;
        if (i == 0) {
            ResultKt.b(obj);
            rawSink = null;
            j = 0;
            j2 = 0;
            if (byteReadChannel.f()) {
            }
            thC = byteReadChannel.c();
            if (thC == null) {
                return new Long(j2 - j);
            }
            throw thC;
        }
        if (i != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = this.l;
        j2 = this.k;
        RawSink rawSink2 = this.j;
        byteReadChannel = this.i;
        try {
            ResultKt.b(obj);
            try {
                rawSink = rawSink2;
                long jMin = Math.min(j, ByteReadPacketKt.b(byteReadChannel.getD()));
                byteReadChannel.getD().c(rawSink, jMin);
                j -= jMin;
                rawSink.flush();
                if (!byteReadChannel.f() || j <= 0) {
                    thC = byteReadChannel.c();
                    if (thC == null) {
                        return new Long(j2 - j);
                    }
                    throw thC;
                }
                if (byteReadChannel.getD().o()) {
                    this.i = byteReadChannel;
                    this.j = rawSink;
                    this.k = j2;
                    this.l = j;
                    this.n = 1;
                    if (byteReadChannel.e(1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    rawSink2 = rawSink;
                    rawSink = rawSink2;
                }
                long jMin2 = Math.min(j, ByteReadPacketKt.b(byteReadChannel.getD()));
                byteReadChannel.getD().c(rawSink, jMin2);
                j -= jMin2;
                rawSink.flush();
                if (byteReadChannel.f()) {
                }
                thC = byteReadChannel.c();
                if (thC == null) {
                    return new Long(j2 - j);
                }
                throw thC;
            } catch (Throwable th2) {
                th = th2;
                rawSink2 = rawSink;
                byteReadChannel.b(th);
                rawSink2.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            byteReadChannel.b(th);
            rawSink2.close();
            throw th;
        }
    }
}
