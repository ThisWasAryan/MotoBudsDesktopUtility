package com.motorola.metrics.network;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.metrics.models.AuthResponseV2;
import defpackage.h9;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/motorola/metrics/models/AuthResponseV2;", "it", "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.metrics.network.RestApiClient$metricsAuthV2$3", f = "RestApiClient.kt", l = {147}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class RestApiClient$metricsAuthV2$3 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super AuthResponseV2>, Object> {
    public int j;
    public /* synthetic */ Object k;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RestApiClient$metricsAuthV2$3 restApiClient$metricsAuthV2$3 = new RestApiClient$metricsAuthV2$3(2, continuation);
        restApiClient$metricsAuthV2$3.k = obj;
        return restApiClient$metricsAuthV2$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestApiClient$metricsAuthV2$3) create((HttpResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TypeReference typeReferenceB;
        HttpResponse httpResponse = (HttpResponse) this.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            HttpClientCall f = httpResponse.getF();
            ClassReference classReferenceA = Reflection.a(AuthResponseV2.class);
            try {
                typeReferenceB = Reflection.b(AuthResponseV2.class);
            } catch (Throwable unused) {
                typeReferenceB = null;
            }
            TypeInfo typeInfo = new TypeInfo(classReferenceA, typeReferenceB);
            this.k = null;
            this.j = 1;
            obj = f.a(typeInfo, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        if (obj != null) {
            return (AuthResponseV2) obj;
        }
        h9.l("null cannot be cast to non-null type com.motorola.metrics.models.AuthResponseV2");
        return null;
    }
}
