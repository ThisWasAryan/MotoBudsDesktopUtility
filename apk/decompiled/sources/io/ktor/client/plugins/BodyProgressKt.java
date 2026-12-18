package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import io.ktor.client.content.ProgressListener;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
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
public final class BodyProgressKt {
    public static final AttributeKey a;
    public static final AttributeKey b;
    public static final ClientPlugin c;

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(ProgressListener.class);
        TypeReference typeReferenceB2 = null;
        try {
            typeReferenceB = Reflection.b(ProgressListener.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        a = new AttributeKey("UploadProgressListenerAttributeKey", new TypeInfo(classReferenceA, typeReferenceB));
        ClassReference classReferenceA2 = Reflection.a(ProgressListener.class);
        try {
            typeReferenceB2 = Reflection.b(ProgressListener.class);
        } catch (Throwable unused2) {
        }
        b = new AttributeKey("DownloadProgressListenerAttributeKey", new TypeInfo(classReferenceA2, typeReferenceB2));
        c = CreatePluginUtilsKt.b("BodyProgress", new a(0));
    }
}
