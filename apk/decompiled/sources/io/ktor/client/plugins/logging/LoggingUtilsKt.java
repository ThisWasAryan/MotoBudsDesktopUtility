package io.ktor.client.plugins.logging;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.core.StringsKt;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.io.Source;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-logging"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LoggingUtilsKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(StringBuilder sb, ContentType contentType, ByteReadChannel byteReadChannel, ContinuationImpl continuationImpl) {
        LoggingUtilsKt$appendResponseBody$1 loggingUtilsKt$appendResponseBody$1;
        Charset charsetA;
        StringBuilder sb2;
        Charset charset;
        if (continuationImpl instanceof LoggingUtilsKt$appendResponseBody$1) {
            loggingUtilsKt$appendResponseBody$1 = (LoggingUtilsKt$appendResponseBody$1) continuationImpl;
            int i = loggingUtilsKt$appendResponseBody$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                loggingUtilsKt$appendResponseBody$1.l = i - Integer.MIN_VALUE;
            } else {
                loggingUtilsKt$appendResponseBody$1 = new LoggingUtilsKt$appendResponseBody$1(continuationImpl);
            }
        } else {
            loggingUtilsKt$appendResponseBody$1 = new LoggingUtilsKt$appendResponseBody$1(continuationImpl);
        }
        Object objY = loggingUtilsKt$appendResponseBody$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = loggingUtilsKt$appendResponseBody$1.l;
        String strA = null;
        if (i2 == 0) {
            ResultKt.b(objY);
            sb.append("BODY Content-Type: " + contentType);
            sb.append('\n');
            sb.append("BODY START");
            sb.append('\n');
            if (contentType == null || (charsetA = ContentTypesKt.a(contentType)) == null) {
                charsetA = Charsets.a;
            }
            try {
                loggingUtilsKt$appendResponseBody$1.i = sb;
                loggingUtilsKt$appendResponseBody$1.j = charsetA;
                loggingUtilsKt$appendResponseBody$1.l = 1;
                objY = ByteReadChannelOperationsKt.y(byteReadChannel, loggingUtilsKt$appendResponseBody$1);
                if (objY == coroutineSingletons) {
                    return coroutineSingletons;
                }
                Charset charset2 = charsetA;
                sb2 = sb;
                charset = charset2;
            } catch (Throwable unused) {
                sb2 = sb;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charset = loggingUtilsKt$appendResponseBody$1.j;
            sb2 = loggingUtilsKt$appendResponseBody$1.i;
            try {
                ResultKt.b(objY);
            } catch (Throwable unused2) {
                sb = sb2;
                sb2 = sb;
            }
        }
        strA = StringsKt.a((Source) objY, charset, 2);
        if (strA == null) {
            strA = "[response body omitted]";
        }
        sb2.append(strA);
        sb2.append("\nBODY END");
        return Unit.a;
    }

    public static final void b(StringBuilder sb, String str, String str2) throws IOException {
        str.getClass();
        str2.getClass();
        sb.append((CharSequence) ("-> " + str + ": " + str2)).append('\n');
    }

    public static final void c(StringBuilder sb, Set set, List list) throws IOException {
        set.getClass();
        list.getClass();
        for (Map.Entry entry : CollectionsKt.b0(CollectionsKt.k0(set), new LoggingUtilsKt$logHeaders$$inlined$sortedBy$1())) {
            String str = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            Iterator it = list.iterator();
            if (it.hasNext()) {
                ((SanitizedHeader) it.next()).getClass();
                throw null;
            }
            b(sb, str, CollectionsKt.D(list2, "; ", null, null, null, 62));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007b, code lost:
    
        if (r7.d(r8, r0) == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0094, code lost:
    
        if (r7.d(r8, r0) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(io.ktor.client.plugins.logging.HttpClientCallLogger r7, io.ktor.client.statement.HttpResponse r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.client.plugins.logging.LoggingUtilsKt$logResponseBody$1
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.client.plugins.logging.LoggingUtilsKt$logResponseBody$1 r0 = (io.ktor.client.plugins.logging.LoggingUtilsKt$logResponseBody$1) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            io.ktor.client.plugins.logging.LoggingUtilsKt$logResponseBody$1 r0 = new io.ktor.client.plugins.logging.LoggingUtilsKt$logResponseBody$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.k
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.l
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L48
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L37
            if (r2 == r3) goto L37
            r7 = 4
            if (r2 == r7) goto L33
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r7)
            return r6
        L33:
            kotlin.ResultKt.b(r9)
            throw r6
        L37:
            kotlin.ResultKt.b(r9)
            goto L97
        L3b:
            java.lang.StringBuilder r7 = r0.j
            io.ktor.client.plugins.logging.HttpClientCallLogger r8 = r0.i
            kotlin.ResultKt.b(r9)     // Catch: java.lang.Throwable -> L45
            r9 = r7
            r7 = r8
            goto L65
        L45:
            r9 = r7
            r7 = r8
            goto L7e
        L48:
            kotlin.ResultKt.b(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            io.ktor.http.ContentType r2 = io.ktor.http.HttpMessagePropertiesKt.c(r8)     // Catch: java.lang.Throwable -> L7e
            io.ktor.utils.io.ByteReadChannel r8 = r8.getL()     // Catch: java.lang.Throwable -> L7e
            r0.i = r7     // Catch: java.lang.Throwable -> L7e
            r0.j = r9     // Catch: java.lang.Throwable -> L7e
            r0.l = r5     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r8 = a(r9, r2, r8, r0)     // Catch: java.lang.Throwable -> L7e
            if (r8 != r1) goto L65
            goto L96
        L65:
            java.lang.String r8 = r9.toString()
            java.lang.CharSequence r8 = kotlin.text.StringsKt.f0(r8)
            java.lang.String r8 = r8.toString()
            r0.i = r6
            r0.j = r6
            r0.l = r4
            java.lang.Object r7 = r7.d(r8, r0)
            if (r7 != r1) goto L97
            goto L96
        L7e:
            java.lang.String r8 = r9.toString()
            java.lang.CharSequence r8 = kotlin.text.StringsKt.f0(r8)
            java.lang.String r8 = r8.toString()
            r0.i = r6
            r0.j = r6
            r0.l = r3
            java.lang.Object r7 = r7.d(r8, r0)
            if (r7 != r1) goto L97
        L96:
            return r1
        L97:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.logging.LoggingUtilsKt.d(io.ktor.client.plugins.logging.HttpClientCallLogger, io.ktor.client.statement.HttpResponse, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void e(StringBuilder sb, HttpResponse httpResponse, LogLevel logLevel, List list) throws IOException {
        logLevel.getClass();
        list.getClass();
        if (logLevel.f) {
            sb.append("RESPONSE: " + httpResponse.getH());
            sb.append('\n');
            sb.append("METHOD: " + httpResponse.getF().d().getG());
            sb.append('\n');
            sb.append("FROM: " + httpResponse.getF().d().getH());
            sb.append('\n');
        }
        if (logLevel.g) {
            sb.append("COMMON HEADERS");
            sb.append('\n');
            c(sb, httpResponse.getM().e(), list);
        }
    }
}
