package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import defpackage.l;
import defpackage.w3;
import defpackage.wa;
import defpackage.y5;
import io.ktor.client.call.DelegatedCallKt;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.content.ObservableContent;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.forms.MultiPartFormDataContent;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.ByteChannelsKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.SourceByteReadChannel;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.slf4j.MDCContext;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-logging"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LoggingKt {
    public static final AttributeKey a;
    public static final AttributeKey b;
    public static final ClientPlugin c;

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(HttpClientCallLogger.class);
        TypeReference typeReferenceB2 = null;
        try {
            typeReferenceB = Reflection.b(HttpClientCallLogger.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        a = new AttributeKey("CallLogger", new TypeInfo(classReferenceA, typeReferenceB));
        ClassReference classReferenceA2 = Reflection.a(Unit.class);
        try {
            typeReferenceB2 = Reflection.b(Unit.class);
        } catch (Throwable unused2) {
        }
        b = new AttributeKey("DisableLogging", new TypeInfo(classReferenceA2, typeReferenceB2));
        c = CreatePluginUtilsKt.a("Logging", LoggingKt$Logging$1.n, new b());
    }

    public static final boolean a(LogLevel logLevel) {
        return logLevel == LogLevel.BODY || logLevel == LogLevel.ALL;
    }

    public static final boolean b(LogLevel logLevel) {
        return logLevel == LogLevel.HEADERS;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object c(ClientPluginBuilder clientPluginBuilder, LogBodyFilter logBodyFilter, Url url, OutgoingContent outgoingContent, HttpMethod httpMethod, Headers headers, List list, ContinuationImpl continuationImpl) {
        LoggingKt$Logging$2$logOutgoingContent$1 loggingKt$Logging$2$logOutgoingContent$1;
        ByteReadChannel byteReadChannel;
        ByteReadChannel byteReadChannel2;
        if (continuationImpl instanceof LoggingKt$Logging$2$logOutgoingContent$1) {
            loggingKt$Logging$2$logOutgoingContent$1 = (LoggingKt$Logging$2$logOutgoingContent$1) continuationImpl;
            int i = loggingKt$Logging$2$logOutgoingContent$1.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                loggingKt$Logging$2$logOutgoingContent$1.m = i - Integer.MIN_VALUE;
            } else {
                loggingKt$Logging$2$logOutgoingContent$1 = new LoggingKt$Logging$2$logOutgoingContent$1(continuationImpl);
            }
        } else {
            loggingKt$Logging$2$logOutgoingContent$1 = new LoggingKt$Logging$2$logOutgoingContent$1(continuationImpl);
        }
        LoggingKt$Logging$2$logOutgoingContent$1 loggingKt$Logging$2$logOutgoingContent$2 = loggingKt$Logging$2$logOutgoingContent$1;
        Object obj = loggingKt$Logging$2$logOutgoingContent$2.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = loggingKt$Logging$2$logOutgoingContent$2.m;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.b(obj);
                return obj;
            }
            if (i2 == 2) {
                ResultKt.b(obj);
                return null;
            }
            if (i2 == 3) {
                ResultKt.b(obj);
                return obj;
            }
            if (i2 == 4) {
                byteReadChannel2 = loggingKt$Logging$2$logOutgoingContent$2.j;
                outgoingContent = loggingKt$Logging$2$logOutgoingContent$2.i;
                ResultKt.b(obj);
                return new LoggedContent(outgoingContent, byteReadChannel2);
            }
            if (i2 != 5) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = loggingKt$Logging$2$logOutgoingContent$2.k;
            outgoingContent = loggingKt$Logging$2$logOutgoingContent$2.i;
            ResultKt.b(obj);
            return new LoggedContent(outgoingContent, byteReadChannel);
        }
        ResultKt.b(obj);
        if (outgoingContent instanceof ObservableContent) {
            OutgoingContent outgoingContent2 = ((ObservableContent) outgoingContent).a;
            loggingKt$Logging$2$logOutgoingContent$2.i = null;
            loggingKt$Logging$2$logOutgoingContent$2.m = 1;
            Object objC = c(clientPluginBuilder, logBodyFilter, url, outgoingContent2, httpMethod, headers, list, loggingKt$Logging$2$logOutgoingContent$2);
            if (objC != coroutineSingletons) {
                return objC;
            }
        } else {
            if (outgoingContent instanceof MultiPartFormDataContent) {
                throw null;
            }
            if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
                byte[] c2 = ((OutgoingContent.ByteArrayContent) outgoingContent).getC();
                Long l = new Long(c2.length);
                SourceByteReadChannel sourceByteReadChannelA = ByteChannelCtorKt.a(c2);
                loggingKt$Logging$2$logOutgoingContent$2.i = null;
                loggingKt$Logging$2$logOutgoingContent$2.j = null;
                loggingKt$Logging$2$logOutgoingContent$2.m = 2;
                if (d(logBodyFilter, url, outgoingContent, l, headers, httpMethod, list, sourceByteReadChannelA, loggingKt$Logging$2$logOutgoingContent$2) != coroutineSingletons) {
                    return null;
                }
            } else if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
                OutgoingContent outgoingContent3 = ((OutgoingContent.ContentWrapper) outgoingContent).a;
                loggingKt$Logging$2$logOutgoingContent$2.i = null;
                loggingKt$Logging$2$logOutgoingContent$2.m = 3;
                Object objC2 = c(clientPluginBuilder, logBodyFilter, url, outgoingContent3, httpMethod, headers, list, loggingKt$Logging$2$logOutgoingContent$2);
                if (objC2 != coroutineSingletons) {
                    return objC2;
                }
            } else {
                if (outgoingContent instanceof OutgoingContent.NoContent) {
                    list.add("--> END " + httpMethod.a);
                    return null;
                }
                if (outgoingContent instanceof OutgoingContent.ProtocolUpgrade) {
                    list.add("--> END " + httpMethod.a);
                    return null;
                }
                if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
                    Pair pairB = ByteChannelsKt.b(((OutgoingContent.ReadChannelContent) outgoingContent).getA(), clientPluginBuilder.a);
                    ByteReadChannel byteReadChannel3 = (ByteReadChannel) pairB.f;
                    ByteReadChannel byteReadChannel4 = (ByteReadChannel) pairB.g;
                    Long c3 = outgoingContent.getC();
                    loggingKt$Logging$2$logOutgoingContent$2.i = outgoingContent;
                    loggingKt$Logging$2$logOutgoingContent$2.j = byteReadChannel3;
                    loggingKt$Logging$2$logOutgoingContent$2.k = null;
                    loggingKt$Logging$2$logOutgoingContent$2.m = 4;
                    if (d(logBodyFilter, url, outgoingContent, c3, headers, httpMethod, list, byteReadChannel4, loggingKt$Logging$2$logOutgoingContent$2) != coroutineSingletons) {
                        byteReadChannel2 = byteReadChannel3;
                        return new LoggedContent(outgoingContent, byteReadChannel2);
                    }
                } else {
                    if (!(outgoingContent instanceof OutgoingContent.WriteChannelContent)) {
                        y5.d();
                        return null;
                    }
                    ByteChannel byteChannel = new ByteChannel(false);
                    BuildersKt.c(clientPluginBuilder.a, null, null, new LoggingKt$Logging$2$logOutgoingContent$3(outgoingContent, byteChannel, null), 3);
                    Pair pairB2 = ByteChannelsKt.b(byteChannel, clientPluginBuilder.a);
                    ByteReadChannel byteReadChannel5 = (ByteReadChannel) pairB2.f;
                    ByteReadChannel byteReadChannel6 = (ByteReadChannel) pairB2.g;
                    Long c4 = outgoingContent.getC();
                    loggingKt$Logging$2$logOutgoingContent$2.i = outgoingContent;
                    loggingKt$Logging$2$logOutgoingContent$2.j = null;
                    loggingKt$Logging$2$logOutgoingContent$2.k = byteReadChannel5;
                    loggingKt$Logging$2$logOutgoingContent$2.m = 5;
                    if (d(logBodyFilter, url, outgoingContent, c4, headers, httpMethod, list, byteReadChannel6, loggingKt$Logging$2$logOutgoingContent$2) != coroutineSingletons) {
                        byteReadChannel = byteReadChannel5;
                        return new LoggedContent(outgoingContent, byteReadChannel);
                    }
                }
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object d(LogBodyFilter logBodyFilter, Url url, OutgoingContent outgoingContent, Long l, Headers headers, HttpMethod httpMethod, List list, ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        LoggingKt$Logging$2$logRequestBody$1 loggingKt$Logging$2$logRequestBody$1;
        if (continuationImpl instanceof LoggingKt$Logging$2$logRequestBody$1) {
            loggingKt$Logging$2$logRequestBody$1 = (LoggingKt$Logging$2$logRequestBody$1) continuationImpl;
            int i = loggingKt$Logging$2$logRequestBody$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                loggingKt$Logging$2$logRequestBody$1.l = i - Integer.MIN_VALUE;
            } else {
                loggingKt$Logging$2$logRequestBody$1 = new LoggingKt$Logging$2$logRequestBody$1(continuationImpl);
            }
        } else {
            loggingKt$Logging$2$logRequestBody$1 = new LoggingKt$Logging$2$logRequestBody$1(continuationImpl);
        }
        LoggingKt$Logging$2$logRequestBody$1 loggingKt$Logging$2$logRequestBody$2 = loggingKt$Logging$2$logRequestBody$1;
        Object objB = loggingKt$Logging$2$logRequestBody$2.k;
        Object obj = CoroutineSingletons.f;
        int i2 = loggingKt$Logging$2$logRequestBody$2.l;
        if (i2 == 0) {
            ResultKt.b(objB);
            ContentType b2 = outgoingContent.getB();
            loggingKt$Logging$2$logRequestBody$2.i = httpMethod;
            loggingKt$Logging$2$logRequestBody$2.j = list;
            loggingKt$Logging$2$logRequestBody$2.l = 1;
            objB = logBodyFilter.b(l, b2, headers, byteReadChannel, loggingKt$Logging$2$logRequestBody$2);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = loggingKt$Logging$2$logRequestBody$2.j;
            httpMethod = loggingKt$Logging$2$logRequestBody$2.i;
            ResultKt.b(objB);
        }
        BodyFilterResult bodyFilterResult = (BodyFilterResult) objB;
        if (bodyFilterResult instanceof BodyFilterResult.Empty) {
            list.add("--> END " + httpMethod.a + " (0-byte body)");
        } else if (bodyFilterResult instanceof BodyFilterResult.Skip) {
            StringBuilder sb = new StringBuilder();
            sb.append("--> END " + httpMethod.a + " (");
            BodyFilterResult.Skip skip = (BodyFilterResult.Skip) bodyFilterResult;
            sb.append(skip.a.concat(" "));
            Long l2 = skip.b;
            if (l2 != null) {
                sb.append(l2.longValue() + "-byte ");
            }
            sb.append("body omitted)");
            list.add(sb.toString());
        } else {
            if (!(bodyFilterResult instanceof BodyFilterResult.Content)) {
                y5.d();
                return null;
            }
            list.add(((BodyFilterResult.Content) bodyFilterResult).read());
            list.add("--> END " + httpMethod.a + " (" + bodyFilterResult.a() + "-byte body)");
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object e(LogBodyFilter logBodyFilter, HttpResponse httpResponse, ByteReadChannel byteReadChannel, List list, ContinuationImpl continuationImpl) {
        LoggingKt$Logging$2$logResponseBody$1 loggingKt$Logging$2$logResponseBody$1;
        if (continuationImpl instanceof LoggingKt$Logging$2$logResponseBody$1) {
            loggingKt$Logging$2$logResponseBody$1 = (LoggingKt$Logging$2$logResponseBody$1) continuationImpl;
            int i = loggingKt$Logging$2$logResponseBody$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                loggingKt$Logging$2$logResponseBody$1.l = i - Integer.MIN_VALUE;
            } else {
                loggingKt$Logging$2$logResponseBody$1 = new LoggingKt$Logging$2$logResponseBody$1(continuationImpl);
            }
        } else {
            loggingKt$Logging$2$logResponseBody$1 = new LoggingKt$Logging$2$logResponseBody$1(continuationImpl);
        }
        LoggingKt$Logging$2$logResponseBody$1 loggingKt$Logging$2$logResponseBody$2 = loggingKt$Logging$2$logResponseBody$1;
        Object objA = loggingKt$Logging$2$logResponseBody$2.k;
        Object obj = CoroutineSingletons.f;
        int i2 = loggingKt$Logging$2$logResponseBody$2.l;
        if (i2 == 0) {
            ResultKt.b(objA);
            list.add("");
            httpResponse.getF().d().getG();
            Long lB = HttpMessagePropertiesKt.b(httpResponse);
            ContentType contentTypeC = HttpMessagePropertiesKt.c(httpResponse);
            Headers m = httpResponse.getL();
            loggingKt$Logging$2$logResponseBody$2.i = httpResponse;
            loggingKt$Logging$2$logResponseBody$2.j = list;
            loggingKt$Logging$2$logResponseBody$2.l = 1;
            objA = logBodyFilter.a(lB, contentTypeC, m, byteReadChannel, loggingKt$Logging$2$logResponseBody$2);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = loggingKt$Logging$2$logResponseBody$2.j;
            httpResponse = loggingKt$Logging$2$logResponseBody$2.i;
            ResultKt.b(objA);
        }
        BodyFilterResult bodyFilterResult = (BodyFilterResult) objA;
        long j = httpResponse.getK().n - httpResponse.getJ().n;
        if (bodyFilterResult instanceof BodyFilterResult.Empty) {
            list.add("<-- END HTTP (" + j + "ms, 0-byte body)");
        } else if (bodyFilterResult instanceof BodyFilterResult.Skip) {
            StringBuilder sbI = wa.i(j, "<-- END HTTP (", "ms, ");
            BodyFilterResult.Skip skip = (BodyFilterResult.Skip) bodyFilterResult;
            sbI.append(skip.a.concat(" "));
            Long l = skip.b;
            if (l != null) {
                sbI.append(l.longValue() + "-byte ");
            }
            sbI.append("body omitted)");
            list.add(sbI.toString());
        } else {
            if (!(bodyFilterResult instanceof BodyFilterResult.Content)) {
                y5.d();
                return null;
            }
            list.add(((BodyFilterResult.Content) bodyFilterResult).read());
            list.add("<-- END HTTP (" + j + "ms, " + bodyFilterResult.a() + "-byte body)");
        }
        return Unit.a;
    }

    public static final Object f(LoggerJvmKt$DEFAULT$1 loggerJvmKt$DEFAULT$1, LogLevel logLevel, List list, HttpRequestBuilder httpRequestBuilder, Continuation continuation) throws IOException {
        Charset charsetA;
        Object obj = httpRequestBuilder.d;
        obj.getClass();
        OutgoingContent outgoingContent = (OutgoingContent) obj;
        HttpClientCallLogger httpClientCallLogger = new HttpClientCallLogger(loggerJvmKt$DEFAULT$1);
        httpRequestBuilder.f.g(a, httpClientCallLogger);
        StringBuilder sb = new StringBuilder();
        if (logLevel.f) {
            sb.append("REQUEST: " + URLUtilsKt.b(httpRequestBuilder.a));
            sb.append('\n');
            sb.append("METHOD: " + httpRequestBuilder.b);
            sb.append('\n');
        }
        if (logLevel.g) {
            sb.append("COMMON HEADERS\n");
            LoggingUtilsKt.c(sb, httpRequestBuilder.c.e(), list);
            sb.append("CONTENT HEADERS");
            sb.append('\n');
            Iterator it = list.iterator();
            if (it.hasNext()) {
                ((SanitizedHeader) it.next()).getClass();
                throw null;
            }
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                ((SanitizedHeader) it2.next()).getClass();
                throw null;
            }
            Long c2 = outgoingContent.getC();
            if (c2 != null) {
                LoggingUtilsKt.b(sb, "Content-Length", String.valueOf(c2.longValue()));
            }
            ContentType b2 = outgoingContent.getB();
            if (b2 != null) {
                LoggingUtilsKt.b(sb, "Content-Type", b2.toString());
            }
            LoggingUtilsKt.c(sb, outgoingContent.getE().e(), list);
        }
        String string = sb.toString();
        if (string.length() > 0) {
            httpClientCallLogger.c(string);
        }
        if (string.length() == 0 || !logLevel.h) {
            httpClientCallLogger.a();
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("BODY Content-Type: " + outgoingContent.getB());
        sb2.append('\n');
        ContentType b3 = outgoingContent.getB();
        if (b3 == null || (charsetA = ContentTypesKt.a(b3)) == null) {
            charsetA = Charsets.a;
        }
        Charset charset = charsetA;
        ByteChannel byteChannel = new ByteChannel(false);
        DefaultScheduler defaultScheduler = Dispatchers.a;
        MDCContext mDCContext = new MDCContext();
        defaultScheduler.getClass();
        BuildersKt.c(GlobalScope.f, CoroutineContext.Element.DefaultImpls.c(defaultScheduler, mDCContext), null, new LoggingKt$Logging$2$logRequestBody$4(byteChannel, charset, sb2, httpClientCallLogger, null), 2);
        return ObservingUtilsKt.a(outgoingContent, byteChannel, (ContinuationImpl) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0284, code lost:
    
        if (r2 == r8) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0266, code lost:
    
        if (r2 == r8) goto L105;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g(java.util.List r24, io.ktor.client.plugins.logging.LogLevel r25, io.ktor.client.plugins.api.ClientPluginBuilder r26, io.ktor.client.plugins.logging.LogBodyFilter r27, io.ktor.client.request.HttpRequestBuilder r28, java.util.ArrayList r29, kotlin.coroutines.jvm.internal.ContinuationImpl r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.LoggingKt.g(java.util.List, io.ktor.client.plugins.logging.LogLevel, io.ktor.client.plugins.api.ClientPluginBuilder, io.ktor.client.plugins.logging.LogBodyFilter, io.ktor.client.request.HttpRequestBuilder, java.util.ArrayList, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void h(LogLevel logLevel, StringBuilder sb, HttpRequest httpRequest, Throwable th) {
        if (logLevel.f) {
            sb.append("RESPONSE " + httpRequest.getG() + " failed with exception: " + th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public static final Object i(List list, LogLevel logLevel, LogBodyFilter logBodyFilter, HttpResponse httpResponse, ArrayList arrayList, ContinuationImpl continuationImpl) {
        LoggingKt$Logging$2$logResponseOkHttpFormat$1 loggingKt$Logging$2$logResponseOkHttpFormat$1;
        String strI;
        HttpResponse httpResponse2;
        ByteReadChannel byteReadChannel;
        if (continuationImpl instanceof LoggingKt$Logging$2$logResponseOkHttpFormat$1) {
            loggingKt$Logging$2$logResponseOkHttpFormat$1 = (LoggingKt$Logging$2$logResponseOkHttpFormat$1) continuationImpl;
            int i = loggingKt$Logging$2$logResponseOkHttpFormat$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                loggingKt$Logging$2$logResponseOkHttpFormat$1.l = i - Integer.MIN_VALUE;
            } else {
                loggingKt$Logging$2$logResponseOkHttpFormat$1 = new LoggingKt$Logging$2$logResponseOkHttpFormat$1(continuationImpl);
            }
        } else {
            loggingKt$Logging$2$logResponseOkHttpFormat$1 = new LoggingKt$Logging$2$logResponseOkHttpFormat$1(continuationImpl);
        }
        Object obj = loggingKt$Logging$2$logResponseOkHttpFormat$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = loggingKt$Logging$2$logResponseOkHttpFormat$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (logLevel == LogLevel.NONE) {
                return httpResponse;
            }
            String strC = httpResponse.getL().c("Content-Length");
            Long lE0 = strC != null ? StringsKt.e0(strC) : null;
            HttpRequest httpRequestD = httpResponse.getF().d();
            long j = httpResponse.getK().n - httpResponse.getJ().n;
            if (Intrinsics.a(httpResponse.getL().c("Transfer-Encoding"), "chunked") && (logLevel == LogLevel.INFO || b(logLevel))) {
                StringBuilder sb = new StringBuilder("<-- ");
                sb.append(httpResponse.getH());
                sb.append(' ');
                sb.append(httpRequestD.getG());
                sb.append(" (");
                strI = l.i(j, "ms, unknown-byte body)", sb);
            } else {
                LogLevel logLevel2 = LogLevel.INFO;
                if (logLevel == logLevel2 && lE0 != null) {
                    strI = "<-- " + httpResponse.getH() + ' ' + httpRequestD.getG() + " (" + j + "ms, " + lE0.longValue() + "-byte body)";
                } else if (a(logLevel) || ((logLevel == logLevel2 && lE0 == null) || ((b(logLevel) && lE0 != null) || Intrinsics.a(httpResponse.getL().c("Content-Encoding"), "gzip")))) {
                    StringBuilder sb2 = new StringBuilder("<-- ");
                    sb2.append(httpResponse.getH());
                    sb2.append(' ');
                    sb2.append(httpRequestD.getG());
                    sb2.append(" (");
                    strI = l.i(j, "ms)", sb2);
                } else {
                    StringBuilder sb3 = new StringBuilder("<-- ");
                    sb3.append(httpResponse.getH());
                    sb3.append(' ');
                    sb3.append(httpRequestD.getG());
                    sb3.append(" (");
                    strI = l.i(j, "ms, unknown-byte body)", sb3);
                }
            }
            arrayList.add(strI);
            if (b(logLevel) || a(logLevel)) {
                for (Map.Entry entry : httpResponse.getL().e()) {
                    String str = (String) entry.getKey();
                    List list2 = (List) entry.getValue();
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        ((SanitizedHeader) it.next()).getClass();
                        throw null;
                    }
                    StringBuilder sbR = l.r(str, ": ");
                    sbR.append(CollectionsKt.D(list2, ", ", null, null, null, 62));
                    arrayList.add(sbR.toString());
                }
                if (!a(logLevel)) {
                    arrayList.add("<-- END HTTP");
                    return httpResponse;
                }
                if (lE0 != null && lE0.longValue() == 0) {
                    StringBuilder sbI = wa.i(j, "<-- END HTTP (", "ms, ");
                    sbI.append(lE0.longValue());
                    sbI.append("-byte body)");
                    arrayList.add(sbI.toString());
                    return httpResponse;
                }
                if (Intrinsics.a(HttpMessagePropertiesKt.c(httpResponse), ContentType.Text.b)) {
                    arrayList.add("<-- END HTTP (streaming)");
                    return httpResponse;
                }
                if (DoubleReceivePluginKt.b(httpResponse)) {
                    ByteReadChannel l = httpResponse.getL();
                    loggingKt$Logging$2$logResponseOkHttpFormat$1.i = httpResponse;
                    loggingKt$Logging$2$logResponseOkHttpFormat$1.l = 1;
                    if (e(logBodyFilter, httpResponse, l, arrayList, loggingKt$Logging$2$logResponseOkHttpFormat$1) == coroutineSingletons) {
                    }
                } else {
                    Pair pairB = ByteChannelsKt.b(httpResponse.getL(), httpResponse);
                    ByteReadChannel byteReadChannel2 = (ByteReadChannel) pairB.f;
                    ByteReadChannel byteReadChannel3 = (ByteReadChannel) pairB.g;
                    loggingKt$Logging$2$logResponseOkHttpFormat$1.i = httpResponse;
                    loggingKt$Logging$2$logResponseOkHttpFormat$1.j = byteReadChannel2;
                    loggingKt$Logging$2$logResponseOkHttpFormat$1.l = 2;
                    if (e(logBodyFilter, httpResponse, byteReadChannel3, arrayList, loggingKt$Logging$2$logResponseOkHttpFormat$1) != coroutineSingletons) {
                        httpResponse2 = httpResponse;
                        byteReadChannel = byteReadChannel2;
                    }
                }
                return coroutineSingletons;
            }
            return httpResponse;
        }
        if (i2 == 1) {
            HttpResponse httpResponse3 = loggingKt$Logging$2$logResponseOkHttpFormat$1.i;
            ResultKt.b(obj);
            return httpResponse3;
        }
        if (i2 != 2) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        byteReadChannel = loggingKt$Logging$2$logResponseOkHttpFormat$1.j;
        httpResponse2 = loggingKt$Logging$2$logResponseOkHttpFormat$1.i;
        ResultKt.b(obj);
        HttpClientCall f = httpResponse2.getF();
        return DelegatedCallKt.a(f, f.e().getL(), new w3(byteReadChannel, 1)).e();
    }

    public static final long j(Object obj) {
        if (!(obj instanceof OutgoingContent)) {
            j.m("Check failed.");
            return 0L;
        }
        OutgoingContent outgoingContent = (OutgoingContent) obj;
        if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
            return ((OutgoingContent.ByteArrayContent) obj).getC().length;
        }
        if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
            return j(((OutgoingContent.ContentWrapper) obj).a);
        }
        if ((outgoingContent instanceof OutgoingContent.NoContent) || (outgoingContent instanceof OutgoingContent.ProtocolUpgrade)) {
            return 0L;
        }
        j.w(Reflection.a(obj.getClass()).j(), "Unable to calculate the size for type ");
        return 0L;
    }
}
