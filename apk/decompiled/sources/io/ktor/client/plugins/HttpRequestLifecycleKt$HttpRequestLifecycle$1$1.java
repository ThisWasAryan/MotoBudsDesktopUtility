package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.c;
import defpackage.j;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.request.HttpRequestBuilder;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\n"}, d2 = {"<anonymous>", "", JsonConstants.KEY_REQUEST, "Lio/ktor/client/request/HttpRequestBuilder;", "proceed", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", ""}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.HttpRequestLifecycleKt$HttpRequestLifecycle$1$1", f = "HttpRequestLifecycle.kt", l = {29}, m = "invokeSuspend", v = 1)
public final class HttpRequestLifecycleKt$HttpRequestLifecycle$1$1 extends SuspendLambda implements Function3<HttpRequestBuilder, Function1<? super Continuation<? super Unit>, ? extends Object>, Continuation<? super Unit>, Object> {
    public Object j;
    public int k;
    public /* synthetic */ HttpRequestBuilder l;
    public /* synthetic */ Function1 m;
    public final /* synthetic */ ClientPluginBuilder n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(ClientPluginBuilder clientPluginBuilder, Continuation continuation) {
        super(3, continuation);
        this.n = clientPluginBuilder;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        HttpRequestLifecycleKt$HttpRequestLifecycle$1$1 httpRequestLifecycleKt$HttpRequestLifecycle$1$1 = new HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(this.n, (Continuation) obj3);
        httpRequestLifecycleKt$HttpRequestLifecycle$1$1.l = (HttpRequestBuilder) obj;
        httpRequestLifecycleKt$HttpRequestLifecycle$1$1.m = (Function1) obj2;
        return httpRequestLifecycleKt$HttpRequestLifecycle$1$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [kotlinx.coroutines.CompletableJob] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [kotlinx.coroutines.CompletableJob] */
    /* JADX WARN: Type inference failed for: r9v6, types: [kotlinx.coroutines.CompletableJob] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        ?? r9;
        ?? r10;
        HttpRequestBuilder httpRequestBuilder = this.l;
        Function1 function1 = this.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        if (i != 0) {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r9 = (CompletableJob) this.j;
            try {
                ResultKt.b(obj);
                r10 = r9;
                r10.e();
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                try {
                    r9.f(th);
                    throw th;
                } catch (Throwable th3) {
                    r9.e();
                    throw th3;
                }
            }
        }
        ResultKt.b(obj);
        Job jobA = SupervisorKt.a(httpRequestBuilder.e);
        CoroutineContext.Element elementF = this.n.a.h.F(Job.Key.f);
        elementF.getClass();
        Logger logger = HttpRequestLifecycleKt.a;
        ((JobSupport) jobA).L0(new c(28, ((Job) elementF).L0(new c(27, jobA))));
        try {
            httpRequestBuilder.e = jobA;
            this.l = null;
            this.m = null;
            this.j = jobA;
            this.k = 1;
            if (function1.i(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            r10 = jobA;
            r10.e();
            return Unit.a;
        } catch (Throwable th4) {
            th = th4;
            r9 = jobA;
            r9.f(th);
            throw th;
        }
    }
}
