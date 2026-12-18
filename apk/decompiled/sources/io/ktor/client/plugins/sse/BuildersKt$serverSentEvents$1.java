package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.sdk.DebugSseQuantumClient;
import io.ktor.client.HttpClient;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.sse.BuildersKt", f = "builders.kt", l = {189, 191}, m = "serverSentEvents-mY9Nd3A", v = 1)
final class BuildersKt$serverSentEvents$1 extends ContinuationImpl {
    public HttpClient i;
    public DebugSseQuantumClient.AnonymousClass4.AnonymousClass1 j;
    public ClientSSESession k;
    public /* synthetic */ Object l;
    public int m;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.m |= Integer.MIN_VALUE;
        return BuildersKt.b(null, null, null, this);
    }
}
