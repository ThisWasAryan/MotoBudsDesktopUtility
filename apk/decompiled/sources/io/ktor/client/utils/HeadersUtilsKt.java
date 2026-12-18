package io.ktor.client.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class HeadersUtilsKt {
    static {
        TypeReference typeReference;
        ClassReference classReferenceA = Reflection.a(List.class);
        try {
            KTypeProjection kTypeProjection = KTypeProjection.c;
            TypeReference typeReferenceC = Reflection.c(List.class, KTypeProjection.Companion.a(Reflection.b(String.class)));
            Reflection.a.getClass();
            typeReference = new TypeReference(typeReferenceC.f, typeReferenceC.g, typeReferenceC.h | 2);
        } catch (Throwable unused) {
            typeReference = null;
        }
        new AttributeKey("DecompressionListAttribute", new TypeInfo(classReferenceA, typeReference));
    }
}
