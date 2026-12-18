package io.ktor.utils.io;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.utils.io.CountedByteWriteChannel", f = "CountedByteWriteChannel.kt", l = {DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER}, m = "flush", v = 1)
final class CountedByteWriteChannel$flush$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public final /* synthetic */ CountedByteWriteChannel j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountedByteWriteChannel$flush$1(CountedByteWriteChannel countedByteWriteChannel, Continuation continuation) {
        super(continuation);
        this.j = countedByteWriteChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        this.j.g(this);
        throw null;
    }
}
