package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.j;
import defpackage.y5;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*`\u0010\b\"-\b\u0001\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00002-\b\u0001\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0000*`\u0010\u000b\"-\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00002-\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0000*\u008a\u0001\u0010\u000f\"B\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f2B\b\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¨\u0006\u0010"}, d2 = {"Lkotlin/Function2;", "Lio/ktor/client/statement/HttpResponse;", "Lkotlin/ParameterName;", "name", JsonConstants.KEY_RESPONSE, "Lkotlin/coroutines/Continuation;", "", "", "ResponseValidator", "", "cause", "CallExceptionHandler", "Lkotlin/Function3;", "Lio/ktor/client/request/HttpRequest;", JsonConstants.KEY_REQUEST, "CallRequestExceptionHandler", "ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpCallValidatorKt {
    public static final Logger a = LoggerFactory.b("io.ktor.client.plugins.HttpCallValidator");
    public static final ClientPlugin b = CreatePluginUtilsKt.a("HttpResponseValidator", HttpCallValidatorKt$HttpCallValidator$1.n, new a(3));
    public static final AttributeKey c;

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(Boolean.class);
        try {
            typeReferenceB = Reflection.b(Boolean.TYPE);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        c = new AttributeKey("ExpectSuccessAttributeKey", new TypeInfo(classReferenceA, typeReferenceB));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(List list, Throwable th, HttpRequest httpRequest, ContinuationImpl continuationImpl) {
        HttpCallValidatorKt$HttpCallValidator$2$processException$1 httpCallValidatorKt$HttpCallValidator$2$processException$1;
        Throwable th2;
        Iterator it;
        int i;
        if (continuationImpl instanceof HttpCallValidatorKt$HttpCallValidator$2$processException$1) {
            httpCallValidatorKt$HttpCallValidator$2$processException$1 = (HttpCallValidatorKt$HttpCallValidator$2$processException$1) continuationImpl;
            int i2 = httpCallValidatorKt$HttpCallValidator$2$processException$1.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCallValidatorKt$HttpCallValidator$2$processException$1.n = i2 - Integer.MIN_VALUE;
            } else {
                httpCallValidatorKt$HttpCallValidator$2$processException$1 = new HttpCallValidatorKt$HttpCallValidator$2$processException$1(continuationImpl);
            }
        } else {
            httpCallValidatorKt$HttpCallValidator$2$processException$1 = new HttpCallValidatorKt$HttpCallValidator$2$processException$1(continuationImpl);
        }
        Object obj = httpCallValidatorKt$HttpCallValidator$2$processException$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = httpCallValidatorKt$HttpCallValidator$2$processException$1.n;
        if (i3 == 0) {
            ResultKt.b(obj);
            a.j("Processing exception " + th + " for request " + httpRequest.getH());
            th2 = th;
            it = list.iterator();
            i = 0;
        } else {
            if (i3 != 1 && i3 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            i = httpCallValidatorKt$HttpCallValidator$2$processException$1.l;
            it = httpCallValidatorKt$HttpCallValidator$2$processException$1.k;
            httpRequest = httpCallValidatorKt$HttpCallValidator$2$processException$1.j;
            th2 = httpCallValidatorKt$HttpCallValidator$2$processException$1.i;
            ResultKt.b(obj);
        }
        if (it.hasNext()) {
            HandlerWrapper handlerWrapper = (HandlerWrapper) it.next();
            if (handlerWrapper instanceof ExceptionHandlerWrapper) {
                httpCallValidatorKt$HttpCallValidator$2$processException$1.i = th2;
                httpCallValidatorKt$HttpCallValidator$2$processException$1.j = httpRequest;
                httpCallValidatorKt$HttpCallValidator$2$processException$1.k = it;
                httpCallValidatorKt$HttpCallValidator$2$processException$1.l = i;
                httpCallValidatorKt$HttpCallValidator$2$processException$1.n = 1;
                throw null;
            }
            if (!(handlerWrapper instanceof RequestExceptionHandlerWrapper)) {
                y5.d();
                return;
            }
            httpCallValidatorKt$HttpCallValidator$2$processException$1.i = th2;
            httpCallValidatorKt$HttpCallValidator$2$processException$1.j = httpRequest;
            httpCallValidatorKt$HttpCallValidator$2$processException$1.k = it;
            httpCallValidatorKt$HttpCallValidator$2$processException$1.l = i;
            httpCallValidatorKt$HttpCallValidator$2$processException$1.n = 2;
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(List list, HttpResponse httpResponse, ContinuationImpl continuationImpl) {
        HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1 httpCallValidatorKt$HttpCallValidator$2$validateResponse$1;
        Iterator it;
        int i;
        HttpResponse httpResponse2;
        if (continuationImpl instanceof HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1) {
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1 = (HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1) continuationImpl;
            int i2 = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.m = i2 - Integer.MIN_VALUE;
            } else {
                httpCallValidatorKt$HttpCallValidator$2$validateResponse$1 = new HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1(continuationImpl);
            }
        } else {
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1 = new HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1(continuationImpl);
        }
        Object obj = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.m;
        if (i3 == 0) {
            ResultKt.b(obj);
            a.j("Validating response for request " + httpResponse.getF().d().getH());
            it = list.iterator();
            i = 0;
            httpResponse2 = httpResponse;
        } else {
            if (i3 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.k;
            it = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.j;
            HttpResponse httpResponse3 = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.i;
            ResultKt.b(obj);
            httpResponse2 = httpResponse3;
        }
        while (it.hasNext()) {
            Function2 function2 = (Function2) it.next();
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.i = httpResponse2;
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.j = it;
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.k = i;
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.m = 1;
            if (function2.invoke(httpResponse2, httpCallValidatorKt$HttpCallValidator$2$validateResponse$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.a;
    }
}
