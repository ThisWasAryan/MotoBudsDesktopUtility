package kotlinx.serialization.json;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.internal.InlineClassDescriptor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class JsonElementBuildersKt {
    public static final void a(JsonObjectBuilder jsonObjectBuilder, String str, Boolean bool) {
        jsonObjectBuilder.getClass();
        str.getClass();
        InlineClassDescriptor inlineClassDescriptor = JsonElementKt.a;
        jsonObjectBuilder.b(str, new JsonLiteral(bool, false, null));
    }

    public static final void b(JsonObjectBuilder jsonObjectBuilder, String str, Number number) {
        jsonObjectBuilder.getClass();
        str.getClass();
        jsonObjectBuilder.b(str, JsonElementKt.a(number));
    }

    public static final void c(JsonObjectBuilder jsonObjectBuilder, String str, String str2) {
        jsonObjectBuilder.getClass();
        str.getClass();
        jsonObjectBuilder.b(str, JsonElementKt.b(str2));
    }
}
