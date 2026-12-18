package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.q1;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ByteChannelsKt {
    public static final void a(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, ByteChannel byteChannel) {
        byteReadChannel.getClass();
        byteWriteChannel.getClass();
        ((JobSupport) BuildersKt.c(GlobalScope.f, Dispatchers.a, null, new ByteChannelsKt$copyToBoth$1(byteReadChannel, byteWriteChannel, byteChannel, null), 2)).L0(new q1(byteWriteChannel, 9, byteChannel));
    }

    public static final Pair b(ByteReadChannel byteReadChannel, CoroutineScope coroutineScope) {
        byteReadChannel.getClass();
        coroutineScope.getClass();
        ByteChannel byteChannel = new ByteChannel(true);
        ByteChannel byteChannel2 = new ByteChannel(true);
        ((JobSupport) BuildersKt.c(coroutineScope, null, null, new ByteChannelsKt$split$1(byteReadChannel, byteChannel, byteChannel2, null), 3)).L0(new q1(byteChannel, 10, byteChannel2));
        return new Pair(byteChannel, byteChannel2);
    }
}
