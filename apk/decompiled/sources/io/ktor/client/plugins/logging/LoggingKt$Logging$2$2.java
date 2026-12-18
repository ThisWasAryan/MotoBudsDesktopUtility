package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import io.ktor.client.statement.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/logging/ResponseAfterEncodingHook$Context;", JsonConstants.KEY_RESPONSE, "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.logging.LoggingKt$Logging$2$2", f = "Logging.kt", l = {577, 584}, m = "invokeSuspend", v = 1)
public final class LoggingKt$Logging$2$2 extends SuspendLambda implements Function3<ResponseAfterEncodingHook.Context, HttpResponse, Continuation<? super Unit>, Object> {
    public ArrayList j;
    public int k;
    public /* synthetic */ ResponseAfterEncodingHook.Context l;
    public /* synthetic */ HttpResponse m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ LoggerJvmKt$DEFAULT$1 o;
    public final /* synthetic */ List p;
    public final /* synthetic */ LogLevel q;
    public final /* synthetic */ LogBodyFilter r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggingKt$Logging$2$2(boolean z, LoggerJvmKt$DEFAULT$1 loggerJvmKt$DEFAULT$1, List list, LogLevel logLevel, LogBodyFilter logBodyFilter, Continuation continuation) {
        super(3, continuation);
        this.n = z;
        this.o = loggerJvmKt$DEFAULT$1;
        this.p = list;
        this.q = logLevel;
        this.r = logBodyFilter;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        LogLevel logLevel = this.q;
        LogBodyFilter logBodyFilter = this.r;
        LoggingKt$Logging$2$2 loggingKt$Logging$2$2 = new LoggingKt$Logging$2$2(this.n, this.o, this.p, logLevel, logBodyFilter, (Continuation) obj3);
        loggingKt$Logging$2$2.l = (ResponseAfterEncodingHook.Context) obj;
        loggingKt$Logging$2$2.m = (HttpResponse) obj2;
        return loggingKt$Logging$2$2.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
    
        if (r6.a.f(r0, r16) == r7) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r5 = r16
            io.ktor.client.plugins.logging.ResponseAfterEncodingHook$Context r6 = r5.l
            io.ktor.client.statement.HttpResponse r3 = r5.m
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r0 = r5.k
            r8 = 2
            r1 = 1
            r9 = 0
            if (r0 == 0) goto L26
            if (r0 == r1) goto L1d
            if (r0 != r8) goto L17
            kotlin.ResultKt.b(r17)
            goto L79
        L17:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r0)
            return r9
        L1d:
            java.util.ArrayList r0 = r5.j
            kotlin.ResultKt.b(r17)
            r10 = r0
            r0 = r17
            goto L48
        L26:
            kotlin.ResultKt.b(r17)
            boolean r0 = r5.n
            if (r0 == 0) goto L79
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5.l = r6
            r5.m = r3
            r5.j = r4
            r5.k = r1
            java.util.List r0 = r5.p
            io.ktor.client.plugins.logging.LogLevel r1 = r5.q
            io.ktor.client.plugins.logging.LogBodyFilter r2 = r5.r
            java.lang.Object r0 = io.ktor.client.plugins.logging.LoggingKt.i(r0, r1, r2, r3, r4, r5)
            if (r0 != r7) goto L47
            goto L78
        L47:
            r10 = r4
        L48:
            io.ktor.client.statement.HttpResponse r0 = (io.ktor.client.statement.HttpResponse) r0
            int r1 = r10.size()
            if (r1 <= 0) goto L62
            r14 = 0
            r15 = 62
            java.lang.String r11 = "\n"
            r12 = 0
            r13 = 0
            java.lang.String r1 = kotlin.collections.CollectionsKt.D(r10, r11, r12, r13, r14, r15)
            io.ktor.client.plugins.logging.LoggerJvmKt$DEFAULT$1 r2 = r5.o
            org.slf4j.Logger r2 = r2.a
            r2.h(r1)
        L62:
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r0, r3)
            if (r1 != 0) goto L79
            r5.l = r9
            r5.m = r9
            r5.j = r9
            r5.k = r8
            io.ktor.util.pipeline.PipelineContext r1 = r6.a
            java.lang.Object r0 = r1.f(r0, r5)
            if (r0 != r7) goto L79
        L78:
            return r7
        L79:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.LoggingKt$Logging$2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
