package io.ktor.client.plugins.compression;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.c;
import defpackage.j;
import defpackage.q1;
import io.ktor.client.call.DelegatedCallKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.util.CaseInsensitiveMap;
import io.ktor.util.ContentEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lio/ktor/client/statement/HttpResponse;", JsonConstants.KEY_RESPONSE}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.compression.ContentEncodingKt$ContentEncoding$2$3", f = "ContentEncoding.kt", l = {}, m = "invokeSuspend", v = 1)
public final class ContentEncodingKt$ContentEncoding$2$3 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super HttpResponse>, Object> {
    public /* synthetic */ Object j;
    public final /* synthetic */ ContentEncodingConfig.Mode k;
    public final /* synthetic */ CaseInsensitiveMap l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentEncodingKt$ContentEncoding$2$3(ContentEncodingConfig.Mode mode, CaseInsensitiveMap caseInsensitiveMap, Continuation continuation) {
        super(2, continuation);
        this.k = mode;
        this.l = caseInsensitiveMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ContentEncodingKt$ContentEncoding$2$3 contentEncodingKt$ContentEncoding$2$3 = new ContentEncodingKt$ContentEncoding$2$3(this.k, this.l, continuation);
        contentEncodingKt$ContentEncoding$2$3.j = obj;
        return contentEncodingKt$ContentEncoding$2$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContentEncodingKt$ContentEncoding$2$3) create((HttpResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpResponse httpResponse = (HttpResponse) this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        if (this.k.g) {
            HttpMethod f = HttpResponseKt.b(httpResponse).getF();
            Long lB = HttpMessagePropertiesKt.b(httpResponse);
            if ((lB == null || lB.longValue() != 0) && (lB != null || !Intrinsics.a(f, HttpMethod.e))) {
                Logger logger = ContentEncodingKt.a;
                if (httpResponse.getL().c("Content-Encoding") == null) {
                    return httpResponse;
                }
                String strC = httpResponse.getL().c("Content-Encoding");
                if (strC == null) {
                    j.m("Content-Encoding unavailable");
                    return null;
                }
                List listN = StringsKt.N(strC, new String[]{","}, 6);
                ArrayList arrayList = new ArrayList(CollectionsKt.o(listN, 10));
                Iterator it = listN.iterator();
                while (it.hasNext()) {
                    String lowerCase = StringsKt.f0((String) it.next()).toString().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    arrayList.add(lowerCase);
                }
                List<String> listK = CollectionsKt.k(arrayList);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.o(listK, 10));
                for (String str : listK) {
                    ContentEncoder contentEncoder = (ContentEncoder) this.l.get(str);
                    if (contentEncoder == null) {
                        throw new UnsupportedContentEncodingException(str);
                    }
                    arrayList2.add(contentEncoder);
                }
                q1 q1Var = new q1(httpResponse, 12, arrayList);
                Headers.Companion companion = Headers.a;
                HeadersBuilder headersBuilder = new HeadersBuilder();
                q1Var.i(headersBuilder);
                HeadersImpl headersImplL = headersBuilder.l();
                httpResponse.getF().getAttributes().g(ContentEncodingKt.d, arrayList);
                return DelegatedCallKt.a(httpResponse.getF(), headersImplL, new c(12, arrayList2)).e();
            }
        }
        return null;
    }
}
