package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.ByteChannel", f = "ByteChannel.kt", l = {325}, m = "awaitContent", v = 1)
final class ByteChannel$awaitContent$1 extends ContinuationImpl {
    public int i;
    public int j;
    public ByteChannel k;
    public /* synthetic */ Object l;
    public final /* synthetic */ ByteChannel m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannel$awaitContent$1(ByteChannel byteChannel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = byteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        return this.m.e(0, this);
    }
}
