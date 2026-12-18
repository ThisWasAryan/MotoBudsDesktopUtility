package io.ktor.client.plugins;

import defpackage.f1;
import defpackage.j;
import defpackage.o4;
import defpackage.z;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.RequestHook;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.plugins.api.SetupRequest;
import io.ktor.client.plugins.api.TransformResponseBodyHook;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.util.AttributeKey;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.Charsets;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function1 {
    public final /* synthetic */ int f;

    public /* synthetic */ a(HttpClientConfig httpClientConfig) {
        this.f = 1;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x024f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[LOOP:4: B:60:0x01a2->B:119:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00de  */
    /* JADX WARN: Code duplicated, block: B:59:0x019e  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:76:0x0206  */
    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        List listG;
        Set setKeySet;
        Iterator it;
        String string;
        StringBuilder sb;
        double d;
        int i = this.f;
        RequestHook requestHook = RequestHook.a;
        Send send = Send.a;
        Unit unit = Unit.a;
        switch (i) {
            case 0:
                ClientPluginBuilder clientPluginBuilder = (ClientPluginBuilder) obj;
                AttributeKey attributeKey = BodyProgressKt.a;
                clientPluginBuilder.getClass();
                clientPluginBuilder.a(AfterRenderHook.a, new BodyProgressKt$BodyProgress$1$1(3, null));
                clientPluginBuilder.a(AfterReceiveHook.a, new BodyProgressKt$BodyProgress$1$2(2, null));
                return unit;
            case 1:
                HttpCallValidatorConfig httpCallValidatorConfig = (HttpCallValidatorConfig) obj;
                AttributeKey attributeKey2 = DefaultResponseValidationKt.a;
                httpCallValidatorConfig.getClass();
                httpCallValidatorConfig.c = false;
                httpCallValidatorConfig.a.add(new DefaultResponseValidationKt$addDefaultResponseValidation$1$1(2, null));
                return unit;
            case 2:
                ClientPluginBuilder clientPluginBuilder2 = (ClientPluginBuilder) obj;
                AttributeKey attributeKey3 = DoubleReceivePluginKt.a;
                clientPluginBuilder2.getClass();
                clientPluginBuilder2.a.l.g(HttpReceivePipeline.g, new DoubleReceivePluginKt$SaveBody$1$1(3, null));
                return unit;
            case 3:
                ClientPluginBuilder clientPluginBuilder3 = (ClientPluginBuilder) obj;
                Logger logger = HttpCallValidatorKt.a;
                clientPluginBuilder3.getClass();
                HttpCallValidatorConfig httpCallValidatorConfig2 = (HttpCallValidatorConfig) clientPluginBuilder3.b;
                List listV = CollectionsKt.V(httpCallValidatorConfig2.a);
                List listV2 = CollectionsKt.V(httpCallValidatorConfig2.b);
                clientPluginBuilder3.a(SetupRequest.a, new HttpCallValidatorKt$HttpCallValidator$2$1(httpCallValidatorConfig2.c, null));
                clientPluginBuilder3.a(send, new HttpCallValidatorKt$HttpCallValidator$2$2(listV, null));
                clientPluginBuilder3.a(RequestError.a, new HttpCallValidatorKt$HttpCallValidator$2$3(listV2, null));
                clientPluginBuilder3.a(ReceiveError.a, new HttpCallValidatorKt$HttpCallValidator$2$4(listV2, null));
                return unit;
            case 4:
                ClientPluginBuilder clientPluginBuilder4 = (ClientPluginBuilder) obj;
                Logger logger2 = HttpPlainTextKt.a;
                clientPluginBuilder4.getClass();
                HttpPlainTextConfig httpPlainTextConfig = (HttpPlainTextConfig) clientPluginBuilder4.b;
                LinkedHashMap linkedHashMap = httpPlainTextConfig.b;
                LinkedHashSet linkedHashSet = httpPlainTextConfig.a;
                linkedHashMap.getClass();
                if (linkedHashMap.size() == 0) {
                    listG = EmptyList.f;
                } else {
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    if (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        if (it2.hasNext()) {
                            ArrayList arrayList = new ArrayList(linkedHashMap.size());
                            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
                            do {
                                Map.Entry entry2 = (Map.Entry) it2.next();
                                arrayList.add(new Pair(entry2.getKey(), entry2.getValue()));
                            } while (it2.hasNext());
                            listG = arrayList;
                        } else {
                            listG = CollectionsKt.G(new Pair(entry.getKey(), entry.getValue()));
                        }
                    } else {
                        listG = EmptyList.f;
                    }
                }
                List<Pair> listB0 = CollectionsKt.b0(listG, new HttpPlainTextKt$HttpPlainText$lambda$0$$inlined$sortedByDescending$1());
                Charset charset = httpPlainTextConfig.c;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : linkedHashSet) {
                    if (!linkedHashMap.containsKey((Charset) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                List<Charset> listB1 = CollectionsKt.b0(arrayList2, new HttpPlainTextKt$HttpPlainText$lambda$0$$inlined$sortedBy$1());
                if (linkedHashSet.isEmpty()) {
                    setKeySet = linkedHashMap.keySet();
                    if ((setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                        it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!Intrinsics.a((Charset) it.next(), Charsets.a)) {
                                    sb = new StringBuilder();
                                    for (Charset charset2 : listB1) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        charset2.getClass();
                                        String strName = charset2.name();
                                        strName.getClass();
                                        sb.append(strName);
                                    }
                                    for (Pair pair : listB0) {
                                        Charset charset3 = (Charset) pair.f;
                                        float fFloatValue = ((Number) pair.g).floatValue();
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        d = fFloatValue;
                                        if (0.0d <= d || d > 1.0d) {
                                            j.m("Check failed.");
                                            return null;
                                        }
                                        double dB = ((double) MathKt.b(100.0f * fFloatValue)) / 100.0d;
                                        StringBuilder sb2 = new StringBuilder();
                                        charset3.getClass();
                                        String strName2 = charset3.name();
                                        strName2.getClass();
                                        sb2.append(strName2);
                                        sb2.append(";q=");
                                        sb2.append(dB);
                                        sb.append(sb2.toString());
                                    }
                                    string = sb.toString();
                                }
                            }
                        }
                    }
                    string = null;
                } else {
                    Iterator it3 = linkedHashSet.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            setKeySet = linkedHashMap.keySet();
                            if (setKeySet instanceof Collection) {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!Intrinsics.a((Charset) it.next(), Charsets.a)) {
                                        }
                                    }
                                }
                            } else {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!Intrinsics.a((Charset) it.next(), Charsets.a)) {
                                        }
                                    }
                                }
                            }
                            string = null;
                        } else if (!Intrinsics.a((Charset) it3.next(), Charsets.a)) {
                        }
                        sb = new StringBuilder();
                        while (r3.hasNext()) {
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            charset2.getClass();
                            String strName3 = charset2.name();
                            strName3.getClass();
                            sb.append(strName3);
                        }
                        while (r3.hasNext()) {
                            Charset charset4 = (Charset) pair.f;
                            float fFloatValue2 = ((Number) pair.g).floatValue();
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            d = fFloatValue2;
                            if (0.0d <= d) {
                            }
                            j.m("Check failed.");
                            return null;
                        }
                        string = sb.toString();
                    }
                }
                Charset charset5 = (Charset) CollectionsKt.y(listB1);
                if (charset5 == null) {
                    Pair pair2 = (Pair) CollectionsKt.y(listB0);
                    charset5 = pair2 != null ? (Charset) pair2.f : null;
                    if (charset5 == null) {
                        charset5 = Charsets.a;
                    }
                }
                clientPluginBuilder4.a(RenderRequestHook.a, new HttpPlainTextKt$HttpPlainText$2$1(string, charset5, null));
                clientPluginBuilder4.a(TransformResponseBodyHook.a, new HttpPlainTextKt$HttpPlainText$2$2(charset, null));
                return unit;
            case 5:
                ClientPluginBuilder clientPluginBuilder5 = (ClientPluginBuilder) obj;
                Set set = HttpRedirectKt.a;
                clientPluginBuilder5.getClass();
                ((HttpRedirectConfig) clientPluginBuilder5.b).getClass();
                clientPluginBuilder5.a(send, new HttpRedirectKt$HttpRedirect$2$1(clientPluginBuilder5, null));
                return unit;
            case 6:
                ClientPluginBuilder clientPluginBuilder6 = (ClientPluginBuilder) obj;
                Logger logger3 = HttpRequestLifecycleKt.a;
                clientPluginBuilder6.getClass();
                clientPluginBuilder6.a(SetupRequestContext.a, new HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(clientPluginBuilder6, null));
                return unit;
            case 7:
                ClientPluginBuilder clientPluginBuilder7 = (ClientPluginBuilder) obj;
                Logger logger4 = HttpRequestRetryKt.a;
                clientPluginBuilder7.getClass();
                HttpRequestRetryConfig httpRequestRetryConfig = (HttpRequestRetryConfig) clientPluginBuilder7.b;
                Function3 function3 = httpRequestRetryConfig.a;
                if (function3 == null) {
                    Intrinsics.f("shouldRetry");
                    throw null;
                }
                o4 o4Var = httpRequestRetryConfig.b;
                if (o4Var == null) {
                    Intrinsics.f("shouldRetryOnException");
                    throw null;
                }
                z zVar = httpRequestRetryConfig.c;
                if (zVar == null) {
                    Intrinsics.f("delayMillis");
                    throw null;
                }
                Function2 function2 = httpRequestRetryConfig.d;
                int i2 = httpRequestRetryConfig.f;
                f1 f1Var = httpRequestRetryConfig.e;
                clientPluginBuilder7.a(requestHook, new HttpRequestRetryKt$HttpRequestRetry$2$1(i2, null));
                clientPluginBuilder7.a(send, new HttpRequestRetryKt$HttpRequestRetry$2$2(function3, o4Var, i2, zVar, f1Var, clientPluginBuilder7, function2, null));
                return unit;
            case 8:
                ClientPluginBuilder clientPluginBuilder8 = (ClientPluginBuilder) obj;
                Logger logger5 = HttpTimeoutKt.a;
                clientPluginBuilder8.getClass();
                HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) clientPluginBuilder8.b;
                clientPluginBuilder8.a(send, new HttpTimeoutKt$HttpTimeout$3$1(httpTimeoutConfig.a, httpTimeoutConfig.b, httpTimeoutConfig.c, null));
                return unit;
            default:
                ClientPluginBuilder clientPluginBuilder9 = (ClientPluginBuilder) obj;
                Logger logger6 = UserAgentKt.a;
                clientPluginBuilder9.getClass();
                clientPluginBuilder9.a(requestHook, new UserAgentKt$UserAgent$3$1(((UserAgentConfig) clientPluginBuilder9.b).a, null));
                return unit;
        }
    }

    public /* synthetic */ a(int i) {
        this.f = i;
    }
}
