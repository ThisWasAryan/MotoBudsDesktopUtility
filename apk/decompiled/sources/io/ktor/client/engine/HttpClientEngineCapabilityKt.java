package io.ktor.client.engine;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.plugins.HttpTimeoutCapability;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ReflectionFactory;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HttpClientEngineCapabilityKt {
    public static final AttributeKey a;
    public static final Set b;

    static {
        TypeReference typeReference;
        ClassReference classReferenceA = Reflection.a(Map.class);
        try {
            KTypeProjection kTypeProjectionA = KTypeProjection.Companion.a(Reflection.c(HttpClientEngineCapability.class, KTypeProjection.c));
            KTypeProjection kTypeProjectionA2 = KTypeProjection.Companion.a(Reflection.b(Object.class));
            ReflectionFactory reflectionFactory = Reflection.a;
            ClassReference classReferenceA2 = Reflection.a(Map.class);
            List listAsList = Arrays.asList(kTypeProjectionA, kTypeProjectionA2);
            reflectionFactory.getClass();
            listAsList.getClass();
            new TypeReference(classReferenceA2, listAsList, 0);
            reflectionFactory.getClass();
            typeReference = new TypeReference(classReferenceA2, listAsList, 2);
        } catch (Throwable unused) {
            typeReference = null;
        }
        a = new AttributeKey("EngineCapabilities", new TypeInfo(classReferenceA, typeReference));
        b = SetsKt.d(HttpTimeoutCapability.a);
    }
}
