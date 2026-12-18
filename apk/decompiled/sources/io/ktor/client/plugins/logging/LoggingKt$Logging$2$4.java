package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/logging/ReceiveHook$Context;", "call", "Lio/ktor/client/call/HttpClientCall;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt$Logging$2$4", f = "Logging.kt", l = {625, 632, 633}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
public final class LoggingKt$Logging$2$4 extends SuspendLambda implements Function3<ReceiveHook.Context, HttpClientCall, Continuation<? super Unit>, Object> {
    public Throwable j;
    public HttpClientCallLogger k;
    public int l;
    public /* synthetic */ ReceiveHook.Context m;
    public /* synthetic */ HttpClientCall n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ LogLevel p;
    public final /* synthetic */ LoggerJvmKt$DEFAULT$1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggingKt$Logging$2$4(boolean z, LogLevel logLevel, LoggerJvmKt$DEFAULT$1 loggerJvmKt$DEFAULT$1, Continuation continuation) {
        super(3, continuation);
        this.o = z;
        this.p = logLevel;
        this.q = loggerJvmKt$DEFAULT$1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        LogLevel logLevel = this.p;
        LoggerJvmKt$DEFAULT$1 loggerJvmKt$DEFAULT$1 = this.q;
        LoggingKt$Logging$2$4 loggingKt$Logging$2$4 = new LoggingKt$Logging$2$4(this.o, logLevel, loggerJvmKt$DEFAULT$1, (Continuation) obj3);
        loggingKt$Logging$2$4.m = (ReceiveHook.Context) obj;
        loggingKt$Logging$2$4.n = (HttpClientCall) obj2;
        return loggingKt$Logging$2$4.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        HttpClientCallLogger httpClientCallLogger;
        ReceiveHook.Context context = this.m;
        HttpClientCall httpClientCall = this.n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.l;
        LogLevel logLevel = this.p;
        Unit unit = Unit.a;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                if (this.o || logLevel == LogLevel.NONE || httpClientCall.getAttributes().c(LoggingKt.b)) {
                    return unit;
                }
                this.m = null;
                this.n = httpClientCall;
                this.l = 1;
                obj = context.a.e(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th = this.j;
                        ResultKt.b(obj);
                        throw th;
                    }
                    httpClientCallLogger = this.k;
                    Throwable th2 = this.j;
                    ResultKt.b(obj);
                    th = th2;
                    this.m = null;
                    this.n = null;
                    this.j = th;
                    this.k = null;
                    this.l = 3;
                    if (httpClientCallLogger.b(this) != coroutineSingletons) {
                        throw th;
                    }
                    return coroutineSingletons;
                }
                ResultKt.b(obj);
            }
            return unit;
        } catch (Throwable th3) {
            th = th3;
            StringBuilder sb = new StringBuilder();
            HttpClientCallLogger httpClientCallLogger2 = (HttpClientCallLogger) httpClientCall.getAttributes().e(LoggingKt.a);
            if (httpClientCallLogger2 == null) {
                httpClientCallLogger2 = new HttpClientCallLogger(this.q);
                httpClientCallLogger2.a();
            }
            LoggingKt.h(logLevel, sb, httpClientCall.d(), th);
            String string = sb.toString();
            this.m = null;
            this.n = null;
            this.j = th;
            this.k = httpClientCallLogger2;
            this.l = 2;
            if (httpClientCallLogger2.e(string, this) != coroutineSingletons) {
                httpClientCallLogger = httpClientCallLogger2;
            }
        }
    }
}
