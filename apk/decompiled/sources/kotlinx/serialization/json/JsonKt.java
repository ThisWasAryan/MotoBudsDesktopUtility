package kotlinx.serialization.json;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.JsonSerializersModuleValidator;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class JsonKt {
    public static Json a(Function1 function1) {
        Json.Default r0 = Json.d;
        r0.getClass();
        JsonBuilder jsonBuilder = new JsonBuilder();
        JsonConfiguration jsonConfiguration = r0.a;
        jsonBuilder.a = jsonConfiguration.a;
        boolean z = jsonConfiguration.e;
        jsonBuilder.b = jsonConfiguration.b;
        jsonBuilder.c = jsonConfiguration.c;
        String str = jsonConfiguration.f;
        jsonBuilder.d = jsonConfiguration.g;
        String str2 = jsonConfiguration.h;
        ClassDiscriminatorMode classDiscriminatorMode = jsonConfiguration.k;
        boolean z2 = jsonConfiguration.j;
        jsonBuilder.e = jsonConfiguration.i;
        jsonBuilder.f = jsonConfiguration.d;
        SerializersModule serializersModule = r0.b;
        boolean z3 = jsonConfiguration.l;
        function1.i(jsonBuilder);
        if (!Intrinsics.a(str, "    ")) {
            j.x("Indent should not be specified when default printing mode is used");
            return null;
        }
        JsonConfiguration jsonConfiguration2 = new JsonConfiguration(jsonBuilder.a, jsonBuilder.b, jsonBuilder.c, jsonBuilder.f, z, str, jsonBuilder.d, str2, jsonBuilder.e, z2, classDiscriminatorMode, z3);
        serializersModule.getClass();
        JsonImpl jsonImpl = new JsonImpl(jsonConfiguration2, serializersModule);
        if (serializersModule.equals(SerializersModuleKt.a)) {
            return jsonImpl;
        }
        serializersModule.a(new JsonSerializersModuleValidator(jsonConfiguration2));
        return jsonImpl;
    }
}
