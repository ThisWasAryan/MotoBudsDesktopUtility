package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.utils.io.ByteWriteChannel;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.util.DeflaterKt", f = "Deflater.kt", l = {WindowInsetsSides.e, 49}, m = "putGzipTrailer", v = 1)
final class DeflaterKt$putGzipTrailer$1 extends ContinuationImpl {
    public ByteWriteChannel i;
    public Deflater j;
    public /* synthetic */ Object k;
    public int l;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return DeflaterKt.f(null, null, null, this);
    }
}
