package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/logging/HttpClientCallLogger;", "", "ktor-client-logging"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class HttpClientCallLogger {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(HttpClientCallLogger.class, "requestLogged");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(HttpClientCallLogger.class, "responseLogged");
    public final LoggerJvmKt$DEFAULT$1 a;
    public final StringBuilder b = new StringBuilder();
    public final StringBuilder c = new StringBuilder();
    public final JobImpl d = JobKt.a();
    public final JobImpl e = JobKt.a();

    @NotNull
    private volatile /* synthetic */ int requestLogged = 0;

    @NotNull
    private volatile /* synthetic */ int responseLogged = 0;

    public HttpClientCallLogger(LoggerJvmKt$DEFAULT$1 loggerJvmKt$DEFAULT$1) {
        this.a = loggerJvmKt$DEFAULT$1;
    }

    public final void a() {
        JobImpl jobImpl = this.d;
        if (f.compareAndSet(this, 0, 1)) {
            try {
                String string = StringsKt.f0(this.b).toString();
                if (string.length() > 0) {
                    this.a.a.h(string);
                }
            } finally {
                jobImpl.e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        HttpClientCallLogger$closeResponseLog$1 httpClientCallLogger$closeResponseLog$1;
        if (continuationImpl instanceof HttpClientCallLogger$closeResponseLog$1) {
            httpClientCallLogger$closeResponseLog$1 = (HttpClientCallLogger$closeResponseLog$1) continuationImpl;
            int i = httpClientCallLogger$closeResponseLog$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpClientCallLogger$closeResponseLog$1.k = i - Integer.MIN_VALUE;
            } else {
                httpClientCallLogger$closeResponseLog$1 = new HttpClientCallLogger$closeResponseLog$1(this, continuationImpl);
            }
        } else {
            httpClientCallLogger$closeResponseLog$1 = new HttpClientCallLogger$closeResponseLog$1(this, continuationImpl);
        }
        Object obj = httpClientCallLogger$closeResponseLog$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpClientCallLogger$closeResponseLog$1.k;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (g.compareAndSet(this, 0, 1)) {
                httpClientCallLogger$closeResponseLog$1.k = 1;
                if (this.d.M(httpClientCallLogger$closeResponseLog$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return unit;
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        String string = StringsKt.f0(this.c).toString();
        if (string.length() > 0) {
            this.a.a.h(string);
        }
        return unit;
    }

    public final void c(String str) {
        String string = StringsKt.f0(str).toString();
        StringBuilder sb = this.b;
        sb.append(string);
        sb.append('\n');
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, ContinuationImpl continuationImpl) {
        HttpClientCallLogger$logResponseBody$1 httpClientCallLogger$logResponseBody$1;
        if (continuationImpl instanceof HttpClientCallLogger$logResponseBody$1) {
            httpClientCallLogger$logResponseBody$1 = (HttpClientCallLogger$logResponseBody$1) continuationImpl;
            int i = httpClientCallLogger$logResponseBody$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpClientCallLogger$logResponseBody$1.l = i - Integer.MIN_VALUE;
            } else {
                httpClientCallLogger$logResponseBody$1 = new HttpClientCallLogger$logResponseBody$1(this, continuationImpl);
            }
        } else {
            httpClientCallLogger$logResponseBody$1 = new HttpClientCallLogger$logResponseBody$1(this, continuationImpl);
        }
        Object obj = httpClientCallLogger$logResponseBody$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpClientCallLogger$logResponseBody$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            httpClientCallLogger$logResponseBody$1.i = str;
            httpClientCallLogger$logResponseBody$1.l = 1;
            if (this.e.M(httpClientCallLogger$logResponseBody$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = httpClientCallLogger$logResponseBody$1.i;
            ResultKt.b(obj);
        }
        this.c.append(str);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, ContinuationImpl continuationImpl) {
        HttpClientCallLogger$logResponseException$1 httpClientCallLogger$logResponseException$1;
        if (continuationImpl instanceof HttpClientCallLogger$logResponseException$1) {
            httpClientCallLogger$logResponseException$1 = (HttpClientCallLogger$logResponseException$1) continuationImpl;
            int i = httpClientCallLogger$logResponseException$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                httpClientCallLogger$logResponseException$1.l = i - Integer.MIN_VALUE;
            } else {
                httpClientCallLogger$logResponseException$1 = new HttpClientCallLogger$logResponseException$1(this, continuationImpl);
            }
        } else {
            httpClientCallLogger$logResponseException$1 = new HttpClientCallLogger$logResponseException$1(this, continuationImpl);
        }
        Object obj = httpClientCallLogger$logResponseException$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = httpClientCallLogger$logResponseException$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            httpClientCallLogger$logResponseException$1.i = str;
            httpClientCallLogger$logResponseException$1.l = 1;
            if (this.d.M(httpClientCallLogger$logResponseException$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = httpClientCallLogger$logResponseException$1.i;
            ResultKt.b(obj);
        }
        String string = StringsKt.f0(str).toString();
        string.getClass();
        this.a.a.h(string);
        return Unit.a;
    }
}
