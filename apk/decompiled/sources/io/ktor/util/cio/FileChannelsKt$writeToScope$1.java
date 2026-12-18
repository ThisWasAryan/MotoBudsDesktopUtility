package io.ktor.util.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.nio.channels.SeekableByteChannel;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.util.cio.FileChannelsKt", f = "FileChannels.kt", l = {149, 185}, m = "writeToScope", v = 1)
final class FileChannelsKt$writeToScope$1 extends ContinuationImpl {
    public SeekableByteChannel i;
    public Object j;
    public Object k;
    public Ref.BooleanRef l;
    public long m;
    public int n;
    public /* synthetic */ Object o;
    public int p;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.p |= Integer.MIN_VALUE;
        return FileChannelsKt.a(null, null, 0L, this);
    }
}
