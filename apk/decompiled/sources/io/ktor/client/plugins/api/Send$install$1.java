package io.ktor.client.plugins.api;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.Sender;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/plugins/Sender;", JsonConstants.KEY_REQUEST, "Lio/ktor/client/request/HttpRequestBuilder;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.api.Send$install$1", f = "CommonHooks.kt", l = {52}, m = "invokeSuspend", v = 1)
final class Send$install$1 extends SuspendLambda implements Function3<Sender, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object> {
    public int j;
    public /* synthetic */ Sender k;
    public /* synthetic */ HttpRequestBuilder l;
    public final /* synthetic */ Function3 m;
    public final /* synthetic */ HttpClient n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Send$install$1(Function3 function3, HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.m = function3;
        this.n = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        Send$install$1 send$install$1 = new Send$install$1(this.m, this.n, (Continuation) obj3);
        send$install$1.k = (Sender) obj;
        send$install$1.l = (HttpRequestBuilder) obj2;
        return send$install$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Sender sender = this.k;
        HttpRequestBuilder httpRequestBuilder = this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i != 0) {
            if (i == 1) {
                ResultKt.b(obj);
                return obj;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        Send.Sender sender2 = new Send.Sender(sender, this.n.h);
        this.k = null;
        this.l = null;
        this.j = 1;
        Object objG = this.m.g(sender2, httpRequestBuilder, this);
        return objG == coroutineSingletons ? coroutineSingletons : objG;
    }
}
