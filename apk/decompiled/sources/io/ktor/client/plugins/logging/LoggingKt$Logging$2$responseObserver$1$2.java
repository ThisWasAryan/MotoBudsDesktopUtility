package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", JsonConstants.KEY_RESPONSE, "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt$Logging$2$responseObserver$1$2", f = "Logging.kt", l = {650, 651}, m = "invokeSuspend", v = 1)
public final class LoggingKt$Logging$2$responseObserver$1$2 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
    public HttpClientCallLogger j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ LogLevel m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggingKt$Logging$2$responseObserver$1$2(LogLevel logLevel, Continuation continuation) {
        super(2, continuation);
        this.m = logLevel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LoggingKt$Logging$2$responseObserver$1$2 loggingKt$Logging$2$responseObserver$1$2 = new LoggingKt$Logging$2$responseObserver$1$2(this.m, continuation);
        loggingKt$Logging$2$responseObserver$1$2.l = obj;
        return loggingKt$Logging$2$responseObserver$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoggingKt$Logging$2$responseObserver$1$2) create((HttpResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpClientCallLogger httpClientCallLogger;
        HttpResponse httpResponse = (HttpResponse) this.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        Unit unit = Unit.a;
        if (i == 0) {
            ResultKt.b(obj);
            if (this.m != LogLevel.NONE && !httpResponse.getF().getAttributes().c(LoggingKt.b)) {
                HttpClientCallLogger httpClientCallLogger2 = (HttpClientCallLogger) httpResponse.getF().getAttributes().d(LoggingKt.a);
                this.l = null;
                this.j = httpClientCallLogger2;
                this.k = 1;
                if (LoggingUtilsKt.d(httpClientCallLogger2, httpResponse, this) != coroutineSingletons) {
                    httpClientCallLogger = httpClientCallLogger2;
                }
            }
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.b(obj);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        httpClientCallLogger = this.j;
        ResultKt.b(obj);
        this.l = null;
        this.j = null;
        this.k = 2;
        return httpClientCallLogger.b(this) == coroutineSingletons ? coroutineSingletons : unit;
    }
}
