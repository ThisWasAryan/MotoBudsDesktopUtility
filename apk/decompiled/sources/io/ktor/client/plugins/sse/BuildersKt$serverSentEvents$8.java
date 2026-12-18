package io.ktor.client.plugins.sse;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.util.AttributeKey;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.sse.BuildersKt", f = "builders.kt", l = {705, 713}, m = "serverSentEvents-Mswn-_c", v = 1)
final class BuildersKt$serverSentEvents$8 extends ContinuationImpl {
    public HttpClient i;
    public ClientSSESessionWithDeserialization j;
    public /* synthetic */ Object k;
    public int l;

    /* JADX WARN: Type inference failed for: r0v2, types: [int, kotlinx.coroutines.CoroutineScope] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        HttpClient httpClient;
        ClientSSESessionWithDeserialization clientSSESessionWithDeserialization;
        this.k = obj;
        int i = this.l | Integer.MIN_VALUE;
        this.l = i;
        AttributeKey attributeKey = BuildersKt.a;
        ?? r0 = i - Integer.MIN_VALUE;
        this.l = r0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (r0 == 0) {
            ResultKt.b(obj);
            this.i = null;
            this.l = 1;
            HttpClientPluginKt.a(null, SSEKt.b);
            throw null;
        }
        try {
            if (r0 == 1) {
                HttpClient httpClient2 = this.i;
                ResultKt.b(obj);
                ClientSSESessionWithDeserialization clientSSESessionWithDeserialization2 = (ClientSSESessionWithDeserialization) obj;
                try {
                    try {
                        this.i = httpClient2;
                        this.j = clientSSESessionWithDeserialization2;
                        this.l = 2;
                        throw null;
                    } catch (CancellationException e) {
                        throw e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpClient = httpClient2;
                    clientSSESessionWithDeserialization = clientSSESessionWithDeserialization2;
                }
            } else {
                if (r0 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                clientSSESessionWithDeserialization = this.j;
                httpClient = this.i;
                try {
                    ResultKt.b(obj);
                    CoroutineScopeKt.b(clientSSESessionWithDeserialization, null);
                    return Unit.a;
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            throw BuildersKt.a(httpClient, clientSSESessionWithDeserialization.g, clientSSESessionWithDeserialization.f.h.f1(), th);
        } catch (Throwable th4) {
            CoroutineScopeKt.b(r0, null);
            throw th4;
        }
    }
}
