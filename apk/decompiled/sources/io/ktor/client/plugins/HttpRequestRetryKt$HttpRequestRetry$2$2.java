package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/plugins/api/Send$Sender;", JsonConstants.KEY_REQUEST, "Lio/ktor/client/request/HttpRequestBuilder;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.HttpRequestRetryKt$HttpRequestRetry$2$2", f = "HttpRequestRetry.kt", l = {358, 361, 377}, m = "invokeSuspend", v = 1)
public final class HttpRequestRetryKt$HttpRequestRetry$2$2 extends SuspendLambda implements Function3<Send.Sender, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object> {
    public final /* synthetic */ ClientPluginBuilder A;
    public final /* synthetic */ Function2 B;
    public Function3 j;
    public Function3 k;
    public Function2 l;
    public Function2 m;
    public HttpClientCall n;
    public HttpRetryEventData o;
    public HttpRequestBuilder p;
    public int q;
    public int r;
    public int s;
    public /* synthetic */ Send.Sender t;
    public /* synthetic */ HttpRequestBuilder u;
    public final /* synthetic */ Function3 v;
    public final /* synthetic */ Function3 w;
    public final /* synthetic */ int x;
    public final /* synthetic */ Function2 y;
    public final /* synthetic */ Function2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpRequestRetryKt$HttpRequestRetry$2$2(Function3 function3, Function3 function4, int i, Function2 function2, Function2 function5, ClientPluginBuilder clientPluginBuilder, Function2 function6, Continuation continuation) {
        super(3, continuation);
        this.v = function3;
        this.w = function4;
        this.x = i;
        this.y = function2;
        this.z = function5;
        this.A = clientPluginBuilder;
        this.B = function6;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        ClientPluginBuilder clientPluginBuilder = this.A;
        Function2 function2 = this.B;
        HttpRequestRetryKt$HttpRequestRetry$2$2 httpRequestRetryKt$HttpRequestRetry$2$2 = new HttpRequestRetryKt$HttpRequestRetry$2$2(this.v, this.w, this.x, this.y, this.z, clientPluginBuilder, function2, (Continuation) obj3);
        httpRequestRetryKt$HttpRequestRetry$2$2.t = (Send.Sender) obj;
        httpRequestRetryKt$HttpRequestRetry$2$2.u = (HttpRequestBuilder) obj2;
        return httpRequestRetryKt$HttpRequestRetry$2$2.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(2:67|38) */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fd A[Catch: all -> 0x00d6, PHI: r0 r9 r10 r11 r12 r13 r14 r15
  0x00fd: PHI (r0v6 java.lang.Object) = (r0v12 java.lang.Object), (r0v20 java.lang.Object) binds: [B:42:0x00f9, B:18:0x0060] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r9v5 int) = (r9v6 int), (r9v14 int) binds: [B:42:0x00f9, B:18:0x0060] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r10v6 int) = (r10v8 int), (r10v16 int) binds: [B:42:0x00f9, B:18:0x0060] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r11v3 io.ktor.client.request.HttpRequestBuilder) = (r11v5 io.ktor.client.request.HttpRequestBuilder), (r11v14 io.ktor.client.request.HttpRequestBuilder) binds: [B:42:0x00f9, B:18:0x0060] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r12v4 kotlin.jvm.functions.Function2) = (r12v5 kotlin.jvm.functions.Function2), (r12v14 kotlin.jvm.functions.Function2) binds: [B:42:0x00f9, B:18:0x0060] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r13v4 kotlin.jvm.functions.Function2) = (r13v5 kotlin.jvm.functions.Function2), (r13v11 kotlin.jvm.functions.Function2) binds: [B:42:0x00f9, B:18:0x0060] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r14v4 kotlin.jvm.functions.Function3) = (r14v5 kotlin.jvm.functions.Function3), (r14v9 kotlin.jvm.functions.Function3) binds: [B:42:0x00f9, B:18:0x0060] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r15v6 kotlin.jvm.functions.Function3) = (r15v7 kotlin.jvm.functions.Function3), (r15v10 kotlin.jvm.functions.Function3) binds: [B:42:0x00f9, B:18:0x0060] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00d6, blocks: (B:38:0x00cd, B:41:0x00da, B:44:0x00fd, B:46:0x0103, B:48:0x011c, B:50:0x0130), top: B:67:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0103 A[Catch: all -> 0x00d6, TryCatch #0 {all -> 0x00d6, blocks: (B:38:0x00cd, B:41:0x00da, B:44:0x00fd, B:46:0x0103, B:48:0x011c, B:50:0x0130), top: B:67:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x016a, code lost:
    
        r10 = r10 + 1;
        r5 = new io.ktor.client.plugins.HttpRetryEventData(r11, r10, null, r0);
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01b1 -> B:8:0x002c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRequestRetryKt$HttpRequestRetry$2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
