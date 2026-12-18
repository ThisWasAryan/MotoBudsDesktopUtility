package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.URLBuilder;
import io.ktor.util.logging.LoggerJvmKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.HttpTimeoutKt$applyRequestTimeout$killer$1", f = "HttpTimeout.kt", l = {185}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class HttpTimeoutKt$applyRequestTimeout$killer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ Long k;
    public final /* synthetic */ HttpRequestBuilder l;
    public final /* synthetic */ Job m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpTimeoutKt$applyRequestTimeout$killer$1(Long l, HttpRequestBuilder httpRequestBuilder, Job job, Continuation continuation) {
        super(2, continuation);
        this.k = l;
        this.l = httpRequestBuilder;
        this.m = job;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HttpTimeoutKt$applyRequestTimeout$killer$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HttpTimeoutKt$applyRequestTimeout$killer$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        Unit unit = Unit.a;
        if (i == 0) {
            ResultKt.b(obj);
            Duration.Companion companion = Duration.g;
            long jF = DurationKt.f(this.k.longValue(), DurationUnit.MILLISECONDS);
            this.j = 1;
            Object objB = DelayKt.b(DelayKt.d(jF), this);
            if (objB != coroutineSingletons) {
                objB = unit;
            }
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        HttpRequestBuilder httpRequestBuilder = this.l;
        httpRequestBuilder.getClass();
        URLBuilder uRLBuilder = httpRequestBuilder.a;
        String strC = uRLBuilder.c();
        Map map = (Map) httpRequestBuilder.f.e(HttpClientEngineCapabilityKt.a);
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) (map != null ? map.get(HttpTimeoutCapability.a) : null);
        HttpRequestTimeoutException httpRequestTimeoutException = new HttpRequestTimeoutException(strC, httpTimeoutConfig != null ? httpTimeoutConfig.a : null, null);
        Logger logger = HttpTimeoutKt.a;
        if (LoggerJvmKt.a(logger)) {
            logger.j("Request timeout: " + uRLBuilder);
        }
        String message = httpRequestTimeoutException.getMessage();
        message.getClass();
        this.m.i(ExceptionsKt.a(message, httpRequestTimeoutException));
        return unit;
    }
}
