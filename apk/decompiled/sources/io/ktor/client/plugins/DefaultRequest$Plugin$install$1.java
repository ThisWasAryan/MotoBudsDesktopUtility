package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.t3;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.ParametersBuilder;
import io.ktor.http.ParametersBuilderImpl;
import io.ktor.http.QueryKt;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLProtocol;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.UrlDecodedParametersBuilder;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.StringValuesKt;
import io.ktor.util.pipeline.PipelineContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.client.plugins.DefaultRequest$Plugin$install$1", f = "DefaultRequest.kt", l = {}, m = "invokeSuspend", v = 1)
@SourceDebugExtension
final class DefaultRequest$Plugin$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
    public /* synthetic */ PipelineContext j;
    public final /* synthetic */ DefaultRequest k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultRequest$Plugin$install$1(DefaultRequest defaultRequest, Continuation continuation) {
        super(3, continuation);
        this.k = defaultRequest;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object g(Object obj, Object obj2, Object obj3) {
        DefaultRequest$Plugin$install$1 defaultRequest$Plugin$install$1 = new DefaultRequest$Plugin$install$1(this.k, (Continuation) obj3);
        defaultRequest$Plugin$install$1.j = (PipelineContext) obj;
        Unit unit = Unit.a;
        defaultRequest$Plugin$install$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PipelineContext pipelineContext = this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        String string = ((HttpRequestBuilder) pipelineContext.f).a.toString();
        DefaultRequest.DefaultRequestBuilder defaultRequestBuilder = new DefaultRequest.DefaultRequestBuilder();
        HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) pipelineContext.f;
        HeadersBuilder headersBuilder = httpRequestBuilder.c;
        HeadersBuilder headersBuilder2 = defaultRequestBuilder.a;
        StringValuesKt.a(headersBuilder2, headersBuilder);
        Map map = headersBuilder2.a;
        HeadersImpl headersImplL = headersBuilder2.l();
        this.k.a.i(defaultRequestBuilder);
        for (Map.Entry entry : headersImplL.e()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            List listB = headersBuilder2.b(str);
            if (listB == null) {
                headersBuilder2.c(str, list);
            } else if (!listB.equals(list) && !str.equals("Cookie")) {
                map.remove(str);
                headersBuilder2.c(str, list);
                List list2 = (List) map.get(str);
                Set setO0 = list2 != null ? CollectionsKt.o0(list2) : EmptySet.f;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listB) {
                    if (!setO0.contains((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                headersBuilder2.c(str, arrayList);
            }
        }
        Url urlB = defaultRequestBuilder.b.b();
        URLProtocol uRLProtocol = urlB.n;
        AttributeKey attributeKey = DefaultRequest.b;
        URLBuilder uRLBuilder = httpRequestBuilder.a;
        if (uRLBuilder.d == null) {
            uRLBuilder.d = uRLProtocol;
        }
        if (uRLBuilder.a.length() <= 0) {
            URLBuilder uRLBuilder2 = new URLBuilder();
            uRLBuilder2.d = uRLProtocol;
            String str2 = urlB.f;
            str2.getClass();
            uRLBuilder2.a = str2;
            int i = urlB.g;
            Integer numValueOf = Integer.valueOf(i);
            if (i == 0) {
                numValueOf = null;
            }
            uRLBuilder2.e(numValueOf != null ? numValueOf.intValue() : urlB.o.g);
            URLBuilderKt.d(uRLBuilder2, (String) urlB.p.getValue());
            uRLBuilder2.e = (String) urlB.s.getValue();
            uRLBuilder2.f = (String) urlB.t.getValue();
            ParametersBuilderImpl parametersBuilderImpl = new ParametersBuilderImpl();
            parametersBuilderImpl.f(QueryKt.b((String) urlB.q.getValue()));
            uRLBuilder2.i = parametersBuilderImpl;
            uRLBuilder2.j = new UrlDecodedParametersBuilder(parametersBuilderImpl);
            String str3 = (String) urlB.u.getValue();
            str3.getClass();
            uRLBuilder2.g = str3;
            uRLBuilder2.b = urlB.k;
            uRLBuilder2.d = uRLBuilder.d;
            int i2 = uRLBuilder.c;
            if (i2 != 0) {
                uRLBuilder2.e(i2);
            }
            List listN = uRLBuilder2.h;
            List list3 = uRLBuilder.h;
            if (!list3.isEmpty()) {
                if (listN.isEmpty() || ((CharSequence) CollectionsKt.w(list3)).length() == 0) {
                    listN = list3;
                } else {
                    ListBuilder listBuilder = new ListBuilder((list3.size() + listN.size()) - 1);
                    int size = listN.size() - 1;
                    for (int i3 = 0; i3 < size; i3++) {
                        listBuilder.add(listN.get(i3));
                    }
                    listBuilder.addAll(list3);
                    listN = CollectionsKt.n(listBuilder);
                }
            }
            listN.getClass();
            uRLBuilder2.h = listN;
            if (uRLBuilder.g.length() > 0) {
                String str4 = uRLBuilder.g;
                str4.getClass();
                uRLBuilder2.g = str4;
            }
            ParametersBuilderImpl parametersBuilderImpl2 = new ParametersBuilderImpl();
            StringValuesKt.a(parametersBuilderImpl2, uRLBuilder2.i);
            ParametersBuilder parametersBuilder = uRLBuilder.i;
            parametersBuilder.getClass();
            uRLBuilder2.i = parametersBuilder;
            uRLBuilder2.j = new UrlDecodedParametersBuilder(parametersBuilder);
            for (Map.Entry entry2 : parametersBuilderImpl2.e()) {
                String str5 = (String) entry2.getKey();
                List list4 = (List) entry2.getValue();
                if (!uRLBuilder2.i.contains(str5)) {
                    uRLBuilder2.i.c(str5, list4);
                }
            }
            URLUtilsKt.c(uRLBuilder, uRLBuilder2);
        }
        Attributes attributes = defaultRequestBuilder.c;
        for (AttributeKey attributeKey2 : attributes.a()) {
            AttributeKey attributeKey3 = HttpClientEngineCapabilityKt.a;
            if (Intrinsics.a(attributeKey2, attributeKey3)) {
                Map map2 = (Map) httpRequestBuilder.f.f(attributeKey3, new t3(21));
                for (Map.Entry entry3 : ((Map) attributes.d(attributeKey3)).entrySet()) {
                    HttpClientEngineCapability httpClientEngineCapability = (HttpClientEngineCapability) entry3.getKey();
                    Object value = entry3.getValue();
                    if (!map2.containsKey(httpClientEngineCapability)) {
                        map2.put(httpClientEngineCapability, value);
                    }
                }
            } else if (!httpRequestBuilder.f.c(attributeKey2)) {
                httpRequestBuilder.f.g(attributeKey2, attributes.d(attributeKey2));
            }
        }
        httpRequestBuilder.c.clear();
        httpRequestBuilder.c.f(headersBuilder2.l());
        Logger logger = DefaultRequestKt.a;
        StringBuilder sbS = l.s("Applied DefaultRequest to ", string, ". New url: ");
        sbS.append(httpRequestBuilder.a);
        logger.j(sbS.toString());
        return Unit.a;
    }
}
