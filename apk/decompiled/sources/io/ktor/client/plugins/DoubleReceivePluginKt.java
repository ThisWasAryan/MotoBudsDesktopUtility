package io.ktor.client.plugins;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.t3;
import defpackage.u4;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeReference;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@JvmName
@SourceDebugExtension
public final class DoubleReceivePluginKt {
    public static final AttributeKey a;
    public static final AttributeKey b;
    public static final Lazy c;
    public static final ClientPlugin d;
    public static final ClientPlugin e;

    static {
        TypeReference typeReferenceB;
        ClassReference classReferenceA = Reflection.a(Unit.class);
        TypeReference typeReferenceB2 = null;
        try {
            typeReferenceB = Reflection.b(Unit.class);
        } catch (Throwable unused) {
            typeReferenceB = null;
        }
        a = new AttributeKey("SkipSaveBody", new TypeInfo(classReferenceA, typeReferenceB));
        ClassReference classReferenceA2 = Reflection.a(Unit.class);
        try {
            typeReferenceB2 = Reflection.b(Unit.class);
        } catch (Throwable unused2) {
        }
        b = new AttributeKey("ResponseBodySaved", new TypeInfo(classReferenceA2, typeReferenceB2));
        c = LazyKt.b(new t3(28));
        d = CreatePluginUtilsKt.b("SaveBody", new a(2));
        e = CreatePluginUtilsKt.a("DoubleReceivePlugin", DoubleReceivePluginKt$SaveBodyPlugin$1.n, new u4(8));
    }

    public static final Logger a() {
        return (Logger) c.getValue();
    }

    public static final boolean b(HttpResponse httpResponse) {
        httpResponse.getClass();
        return httpResponse.getF().getAttributes().c(b);
    }
}
