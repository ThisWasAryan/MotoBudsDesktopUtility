package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import io.ktor.client.statement.HttpResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/logging/ResponseHook$Context;", JsonConstants.KEY_RESPONSE, "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt$Logging$2$3", f = "Logging.kt", l = {600, 608, 611, 612, 608, 611, 612}, m = "invokeSuspend", v = 1)
public final class LoggingKt$Logging$2$3 extends SuspendLambda implements Function3<ResponseHook.Context, HttpResponse, Continuation<? super Unit>, Object> {
    public HttpClientCallLogger j;
    public StringBuilder k;
    public Throwable l;
    public int m;
    public int n;
    public /* synthetic */ ResponseHook.Context o;
    public /* synthetic */ HttpResponse p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ LogLevel r;
    public final /* synthetic */ List s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggingKt$Logging$2$3(boolean z, LogLevel logLevel, List list, Continuation continuation) {
        super(3, continuation);
        this.q = z;
        this.r = logLevel;
        this.s = list;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        LogLevel logLevel = this.r;
        List list = this.s;
        LoggingKt$Logging$2$3 loggingKt$Logging$2$3 = new LoggingKt$Logging$2$3(this.q, logLevel, list, (Continuation) obj3);
        loggingKt$Logging$2$3.o = (ResponseHook.Context) obj;
        loggingKt$Logging$2$3.p = (HttpResponse) obj2;
        return loggingKt$Logging$2$3.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0195 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x0197 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017a, code lost:
    
        if (r3.b(r13) == r2) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x017d, code lost:
    
        r13 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0193, code lost:
    
        if (r9.b(r13) == r2) goto L78;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.LoggingKt$Logging$2$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
