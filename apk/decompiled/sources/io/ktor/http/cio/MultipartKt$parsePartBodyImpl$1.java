package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.CountedByteReadChannel;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.io.bytestring.ByteString;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.cio.MultipartKt", f = "Multipart.kt", l = {155, 156, 156, 159}, m = "parsePartBodyImpl", v = 1)
final class MultipartKt$parsePartBodyImpl$1 extends ContinuationImpl {
    public ByteString i;
    public CountedByteReadChannel j;
    public ByteWriteChannel k;
    public long l;
    public long m;
    public /* synthetic */ Object n;
    public int o;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.o |= Integer.MIN_VALUE;
        return MultipartKt.a(null, null, null, null, 0L, this);
    }
}
