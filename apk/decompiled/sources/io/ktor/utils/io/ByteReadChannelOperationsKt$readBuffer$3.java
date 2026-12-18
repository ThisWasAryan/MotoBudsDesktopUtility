package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.utils.io.core.ByteReadPacketKt;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.io.Buffer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {116}, m = "readBuffer", v = 1)
final class ByteReadChannelOperationsKt$readBuffer$3 extends ContinuationImpl {
    public ByteReadChannel i;
    public Buffer j;
    public int k;
    public int l;
    public /* synthetic */ Object m;
    public int n;

    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003f -> B:19:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:18:0x0054). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws EOFException {
        int i;
        Buffer buffer;
        int i2;
        ByteReadChannel byteReadChannel;
        int i3;
        this.m = obj;
        int i4 = (this.n | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.n = i4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ByteReadChannel byteReadChannel2 = null;
        if (i4 == 0) {
            ResultKt.b(obj);
            i = 0;
            buffer = new Buffer();
            i2 = 0;
            if (i > 0 || byteReadChannel2.f()) {
                return buffer;
            }
            if (byteReadChannel2.getD().o()) {
                this.i = byteReadChannel2;
                this.j = buffer;
                this.k = i2;
                this.l = i;
                this.n = 1;
                if (byteReadChannel2.e(1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                byteReadChannel = byteReadChannel2;
                i3 = i2;
            }
            long jMin = Math.min(i, ByteReadPacketKt.b(byteReadChannel2.getD()));
            byteReadChannel2.getD().c(buffer, jMin);
            i -= (int) jMin;
            if (i > 0) {
            }
            return buffer;
        }
        if (i4 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = this.l;
        i3 = this.k;
        buffer = this.j;
        byteReadChannel = this.i;
        ResultKt.b(obj);
        i2 = i3;
        byteReadChannel2 = byteReadChannel;
        long jMin2 = Math.min(i, ByteReadPacketKt.b(byteReadChannel2.getD()));
        byteReadChannel2.getD().c(buffer, jMin2);
        i -= (int) jMin2;
        if (i > 0) {
        }
        return buffer;
    }
}
