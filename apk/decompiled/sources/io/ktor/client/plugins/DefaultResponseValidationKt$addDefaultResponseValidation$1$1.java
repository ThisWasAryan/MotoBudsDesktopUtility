package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.utils.io.charsets.MalformedInputException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", JsonConstants.KEY_RESPONSE, "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1$1", f = "DefaultResponseValidation.kt", l = {42, WindowInsetsSides.e}, m = "invokeSuspend", v = 1)
final class DefaultResponseValidationKt$addDefaultResponseValidation$1$1 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
    public HttpResponse j;
    public boolean k;
    public int l;
    public int m;
    public /* synthetic */ Object n;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DefaultResponseValidationKt$addDefaultResponseValidation$1$1 defaultResponseValidationKt$addDefaultResponseValidation$1$1 = new DefaultResponseValidationKt$addDefaultResponseValidation$1$1(2, continuation);
        defaultResponseValidationKt$addDefaultResponseValidation$1$1.n = obj;
        return defaultResponseValidationKt$addDefaultResponseValidation$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultResponseValidationKt$addDefaultResponseValidation$1$1) create((HttpResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00da  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        boolean z;
        HttpResponse httpResponseE;
        HttpResponse httpResponse;
        int i2;
        String str;
        Throwable responseException;
        HttpResponse httpResponse2 = (HttpResponse) this.n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = this.m;
        Unit unit = Unit.a;
        try {
            if (i3 == 0) {
                ResultKt.b(obj);
                boolean zBooleanValue = ((Boolean) httpResponse2.getF().getAttributes().d(HttpCallValidatorKt.c)).booleanValue();
                if (!zBooleanValue) {
                    DefaultResponseValidationKt.b.j("Skipping default response validation for " + httpResponse2.getF().d().getG());
                    return unit;
                }
                i = httpResponse2.getH().f;
                HttpClientCall f = httpResponse2.getF();
                if (i < 300 || f.getAttributes().c(DefaultResponseValidationKt.a)) {
                    return unit;
                }
                this.n = httpResponse2;
                this.k = zBooleanValue;
                this.l = i;
                this.m = 1;
                Object objA = SavedCallKt.a(f, this);
                if (objA != coroutineSingletons) {
                    z = zBooleanValue;
                    obj = objA;
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = this.l;
                httpResponse = this.j;
                try {
                    ResultKt.b(obj);
                    str = (String) obj;
                } catch (MalformedInputException unused) {
                    str = "<body failed decoding>";
                }
                if (300 > i2 && i2 < 400) {
                    responseException = new RedirectResponseException(httpResponse, str);
                } else if (400 > i2 && i2 < 500) {
                    responseException = new ClientRequestException(httpResponse, str);
                } else if (500 <= i2 || i2 >= 600) {
                    responseException = new ResponseException(httpResponse, str);
                } else {
                    responseException = new ServerResponseException(httpResponse, str);
                }
                DefaultResponseValidationKt.b.j("Default response validation for " + httpResponse2.getF().d().getG() + " failed with " + responseException);
                throw responseException;
            }
            i = this.l;
            z = this.k;
            ResultKt.b(obj);
            this.n = httpResponse2;
            this.j = httpResponseE;
            this.k = z;
            this.l = i;
            this.m = 2;
            Object objA2 = HttpResponseKt.a(httpResponseE, Charsets.a, this);
            if (objA2 != coroutineSingletons) {
                obj = objA2;
                httpResponse = httpResponseE;
                i2 = i;
                str = (String) obj;
                if (300 > i2) {
                    if (400 > i2) {
                        if (500 <= i2) {
                            responseException = new ResponseException(httpResponse, str);
                        } else {
                            responseException = new ResponseException(httpResponse, str);
                        }
                    } else if (500 <= i2) {
                        responseException = new ResponseException(httpResponse, str);
                    } else {
                        responseException = new ResponseException(httpResponse, str);
                    }
                } else if (400 > i2) {
                    if (500 <= i2) {
                        responseException = new ResponseException(httpResponse, str);
                    } else {
                        responseException = new ResponseException(httpResponse, str);
                    }
                } else if (500 <= i2) {
                    responseException = new ResponseException(httpResponse, str);
                } else {
                    responseException = new ResponseException(httpResponse, str);
                }
                DefaultResponseValidationKt.b.j("Default response validation for " + httpResponse2.getF().d().getG() + " failed with " + responseException);
                throw responseException;
            }
            return coroutineSingletons;
        } catch (MalformedInputException unused2) {
            httpResponse = httpResponseE;
            i2 = i;
            str = "<body failed decoding>";
        }
        HttpClientCall httpClientCall = (HttpClientCall) obj;
        httpClientCall.getAttributes().g(DefaultResponseValidationKt.a, unit);
        httpResponseE = httpClientCall.e();
    }
}
