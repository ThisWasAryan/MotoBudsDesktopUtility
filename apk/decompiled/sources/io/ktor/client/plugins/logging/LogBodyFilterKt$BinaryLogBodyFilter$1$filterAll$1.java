package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.http.ContentType;
import io.ktor.utils.io.ByteReadChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.io.Buffer;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LogBodyFilterKt$BinaryLogBodyFilter$1", f = "LogBodyFilter.kt", l = {123, 136, 171}, m = "filterAll", v = 1)
final class LogBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1 extends ContinuationImpl {
    public Long i;
    public ContentType j;
    public ByteReadChannel k;
    public Charset l;
    public byte[] m;
    public Buffer n;
    public Buffer o;
    public int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ LogBodyFilterKt$BinaryLogBodyFilter$1 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogBodyFilterKt$BinaryLogBodyFilter$1$filterAll$1(LogBodyFilterKt$BinaryLogBodyFilter$1 logBodyFilterKt$BinaryLogBodyFilter$1, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = logBodyFilterKt$BinaryLogBodyFilter$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.c(null, null, null, null, this);
    }
}
