package kotlinx.serialization.json.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArraySerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/serialization/json/internal/JsonTreeMapEncoder;", "Lkotlinx/serialization/json/internal/JsonTreeEncoder;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
final class JsonTreeMapEncoder extends JsonTreeEncoder {
    public String h;
    public boolean i;

    @Override // kotlinx.serialization.json.internal.JsonTreeEncoder, kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public final JsonElement Y() {
        return new JsonObject(this.g);
    }

    @Override // kotlinx.serialization.json.internal.JsonTreeEncoder, kotlinx.serialization.json.internal.AbstractJsonTreeEncoder
    public final void Z(String str, JsonElement jsonElement) {
        str.getClass();
        jsonElement.getClass();
        if (!this.i) {
            String str2 = this.h;
            if (str2 == null) {
                Intrinsics.f("tag");
                throw null;
            }
            this.g.put(str2, jsonElement);
            this.i = true;
            return;
        }
        if (jsonElement instanceof JsonPrimitive) {
            this.h = ((JsonPrimitive) jsonElement).getH();
            this.i = false;
        } else {
            if (jsonElement instanceof JsonObject) {
                throw JsonExceptionsKt.b(JsonObjectSerializer.b);
            }
            if (jsonElement instanceof JsonArray) {
                throw JsonExceptionsKt.b(JsonArraySerializer.b);
            }
            y5.d();
        }
    }
}
