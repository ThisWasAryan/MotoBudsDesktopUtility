package io.ktor.client.engine;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.HttpClientConfig;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KTypeProjection;
import kotlinx.coroutines.CoroutineName;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpClientEngineKt {
    public static final CoroutineName a = new CoroutineName("call-context");
    public static final AttributeKey b;

    static {
        TypeReference typeReferenceC;
        ClassReference classReferenceA = Reflection.a(HttpClientConfig.class);
        try {
            typeReferenceC = Reflection.c(HttpClientConfig.class, KTypeProjection.c);
        } catch (Throwable unused) {
            typeReferenceC = null;
        }
        b = new AttributeKey("client-config", new TypeInfo(classReferenceA, typeReferenceC));
    }
}
