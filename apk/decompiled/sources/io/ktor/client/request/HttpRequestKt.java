package io.ktor.client.request;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.util.AttributeKey;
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
public final class HttpRequestKt {
    public static final AttributeKey a;

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(ResponseAdapter.class);
        try {
            typeReferenceB = Reflection.b(ResponseAdapter.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        a = new AttributeKey("ResponseAdapterAttributeKey", new TypeInfo(classReferenceA, typeReferenceB));
    }
}
