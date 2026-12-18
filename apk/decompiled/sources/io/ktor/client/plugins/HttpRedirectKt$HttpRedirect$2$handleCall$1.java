package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.api.Send;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.HttpRedirectKt", f = "HttpRedirect.kt", l = {105}, m = "HttpRedirect$lambda$0$handleCall", v = 1)
final class HttpRedirectKt$HttpRedirect$2$handleCall$1 extends ContinuationImpl {
    public Send.Sender i;
    public HttpClient j;
    public Ref.ObjectRef k;
    public Ref.ObjectRef l;
    public Ref.ObjectRef m;
    public /* synthetic */ Object n;
    public int o;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.o |= Integer.MIN_VALUE;
        return HttpRedirectKt.a(null, null, null, null, this);
    }
}
