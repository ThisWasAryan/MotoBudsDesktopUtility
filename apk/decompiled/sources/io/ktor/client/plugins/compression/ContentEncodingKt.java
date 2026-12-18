package io.ktor.client.plugins.compression;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KTypeProjection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-encoding"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ContentEncodingKt {
    public static final Logger a = LoggerFactory.b("io.ktor.client.plugins.compression.ContentEncoding");
    public static final ClientPlugin b = CreatePluginUtilsKt.a("HttpEncoding", ContentEncodingKt$ContentEncoding$1.n, new a());
    public static final AttributeKey c;
    public static final AttributeKey d;

    static {
        TypeReference typeReferenceC;
        ClassReference classReferenceA = Reflection.a(List.class);
        TypeReference typeReferenceC2 = null;
        try {
            KTypeProjection kTypeProjection = KTypeProjection.c;
            typeReferenceC = Reflection.c(List.class, KTypeProjection.Companion.a(Reflection.b(String.class)));
        } catch (Throwable unused) {
            typeReferenceC = null;
        }
        c = new AttributeKey("CompressionListAttribute", new TypeInfo(classReferenceA, typeReferenceC));
        ClassReference classReferenceA2 = Reflection.a(List.class);
        try {
            KTypeProjection kTypeProjection2 = KTypeProjection.c;
            typeReferenceC2 = Reflection.c(List.class, KTypeProjection.Companion.a(Reflection.b(String.class)));
        } catch (Throwable unused2) {
        }
        d = new AttributeKey("DecompressionListAttribute", new TypeInfo(classReferenceA2, typeReferenceC2));
    }
}
