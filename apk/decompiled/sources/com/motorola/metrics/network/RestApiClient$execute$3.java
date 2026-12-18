package com.motorola.metrics.network;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.metrics.models.ServerResponse;
import com.motorola.uxcore.sdk.model.JsonConstants;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/motorola/metrics/models/ServerResponse;", JsonConstants.KEY_RESPONSE, "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.metrics.network.RestApiClient$execute$3", f = "RestApiClient.kt", l = {147, 84}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class RestApiClient$execute$3 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super ServerResponse>, Object> {
    public StringBuilder j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestApiClient$execute$3(String str, Continuation continuation) {
        super(2, continuation);
        this.m = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RestApiClient$execute$3 restApiClient$execute$3 = new RestApiClient$execute$3(this.m, continuation);
        restApiClient$execute$3.l = obj;
        return restApiClient$execute$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestApiClient$execute$3) create((HttpResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a0, code lost:
    
        if (r8 == r1) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.l
            io.ktor.client.statement.HttpResponse r0 = (io.ktor.client.statement.HttpResponse) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r7.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L26
            if (r2 == r4) goto L1d
            if (r2 != r3) goto L17
            java.lang.StringBuilder r7 = r7.j
            kotlin.ResultKt.b(r8)
            goto L70
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r5
        L1d:
            java.lang.StringBuilder r7 = r7.j
            io.ktor.client.statement.HttpResponse r7 = (io.ktor.client.statement.HttpResponse) r7
            kotlin.ResultKt.b(r8)
            goto La3
        L26:
            kotlin.ResultKt.b(r8)
            io.ktor.http.HttpStatusCode r8 = r0.getH()
            boolean r8 = io.ktor.http.HttpStatusCodeKt.a(r8)
            if (r8 != 0) goto L81
            io.ktor.http.HttpStatusCode r8 = r0.getH()
            io.ktor.http.HttpStatusCode r2 = io.ktor.http.HttpStatusCode.q
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r2)
            if (r8 == 0) goto L40
            goto L81
        L40:
            java.lang.String r8 = "execute: unexpected "
            java.lang.StringBuilder r8 = defpackage.e3.o(r8)
            io.ktor.http.HttpStatusCode r2 = r0.getH()
            int r2 = r2.f
            r8.append(r2)
            java.lang.String r2 = " for "
            r8.append(r2)
            java.lang.String r2 = r7.m
            r8.append(r2)
            java.lang.String r2 = " — "
            r8.append(r2)
            r7.l = r5
            r7.j = r8
            r7.k = r3
            java.nio.charset.Charset r2 = kotlin.text.Charsets.a
            java.lang.Object r7 = io.ktor.client.statement.HttpResponseKt.a(r0, r2, r7)
            if (r7 != r1) goto L6d
            goto La2
        L6d:
            r6 = r8
            r8 = r7
            r7 = r6
        L70:
            java.lang.String r8 = (java.lang.String) r8
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = com.motorola.metrics.common.Logger.a()
            android.util.Log.e(r8, r7)
            return r5
        L81:
            io.ktor.client.call.HttpClientCall r8 = r0.getF()
            java.lang.Class<com.motorola.metrics.models.ServerResponse> r0 = com.motorola.metrics.models.ServerResponse.class
            kotlin.jvm.internal.ClassReference r2 = kotlin.jvm.internal.Reflection.a(r0)
            kotlin.jvm.internal.TypeReference r0 = kotlin.jvm.internal.Reflection.b(r0)     // Catch: java.lang.Throwable -> L90
            goto L91
        L90:
            r0 = r5
        L91:
            io.ktor.util.reflect.TypeInfo r3 = new io.ktor.util.reflect.TypeInfo
            r3.<init>(r2, r0)
            r7.l = r5
            r7.j = r5
            r7.k = r4
            java.lang.Object r8 = r8.a(r3, r7)
            if (r8 != r1) goto La3
        La2:
            return r1
        La3:
            if (r8 == 0) goto La8
            com.motorola.metrics.models.ServerResponse r8 = (com.motorola.metrics.models.ServerResponse) r8
            return r8
        La8:
            java.lang.String r7 = "null cannot be cast to non-null type com.motorola.metrics.models.ServerResponse"
            defpackage.h9.l(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.metrics.network.RestApiClient$execute$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
