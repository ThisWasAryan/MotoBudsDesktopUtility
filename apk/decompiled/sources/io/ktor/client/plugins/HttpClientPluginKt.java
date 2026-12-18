package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpClientPluginKt {
    public static final AttributeKey a;

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(Attributes.class);
        try {
            typeReferenceB = Reflection.b(Attributes.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        a = new AttributeKey("ApplicationPluginRegistry", new TypeInfo(classReferenceA, typeReferenceB));
    }

    public static final Object a(HttpClient httpClient, HttpClientPlugin httpClientPlugin) {
        httpClient.getClass();
        httpClientPlugin.getClass();
        Object objB = b(httpClient, httpClientPlugin);
        if (objB != null) {
            return objB;
        }
        StringBuilder sb = new StringBuilder("Plugin ");
        sb.append(httpClientPlugin);
        AttributeKey c = httpClientPlugin.getC();
        sb.append(" is not installed. Consider using `install(");
        sb.append(c);
        sb.append(")` in client config first.");
        throw new IllegalStateException(sb.toString());
    }

    public static final Object b(HttpClient httpClient, HttpClientPlugin httpClientPlugin) {
        httpClient.getClass();
        httpClientPlugin.getClass();
        Attributes attributes = (Attributes) httpClient.m.e(a);
        if (attributes != null) {
            return attributes.e(httpClientPlugin.getC());
        }
        return null;
    }
}
