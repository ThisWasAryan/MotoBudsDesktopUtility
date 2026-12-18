package io.ktor.http.cio;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.http.cio.MultipartEvent$MultipartPart", f = "Multipart.kt", l = {91, 93, 93}, m = "releaseSuspend", v = 1)
final class MultipartEvent$MultipartPart$releaseSuspend$1 extends ContinuationImpl {
    public Throwable i;
    public /* synthetic */ Object j;
    public final /* synthetic */ MultipartEvent.MultipartPart k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipartEvent$MultipartPart$releaseSuspend$1(MultipartEvent.MultipartPart multipartPart, Continuation continuation) {
        super(continuation);
        this.k = multipartPart;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.k.a(this);
    }
}
