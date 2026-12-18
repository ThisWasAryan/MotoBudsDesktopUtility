package com.motorola.otalib.main.checkUpdate.builders;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.k;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.StringOpsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/main/checkUpdate/builders/CheckResponseBuilder;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CheckResponseBuilder {
    public static final Json a = JsonKt.a(new k(24));

    public static Boolean a(JsonElement jsonElement) {
        Integer numD0;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            InlineClassDescriptor inlineClassDescriptor = JsonElementKt.a;
            Boolean boolB = StringOpsKt.b(jsonPrimitive.getH());
            if (boolB != null) {
                return boolB;
            }
            boolean z = jsonPrimitive instanceof JsonNull;
            String h = z ? null : jsonPrimitive.getH();
            Boolean boolValueOf = h != null ? Boolean.valueOf(h.equalsIgnoreCase("true")) : null;
            if (boolValueOf != null) {
                return boolValueOf;
            }
            String h2 = z ? null : jsonPrimitive.getH();
            if (h2 != null && (numD0 = StringsKt.d0(h2)) != null) {
                return Boolean.valueOf(numD0.intValue() != 0);
            }
        }
        return null;
    }

    public static String b(JsonElement jsonElement) {
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null) {
            return null;
        }
        return jsonPrimitive.getF() ? jsonPrimitive.getH() : StringsKt.g0(jsonPrimitive.toString(), '\"');
    }

    public static JsonElement c(JsonElement jsonElement) {
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject == null) {
            return jsonElement;
        }
        if (jsonObject.get(JsonConstants.KEY_RESPONSE) != null) {
            Object obj = jsonObject.get(JsonConstants.KEY_RESPONSE);
            obj.getClass();
            return (JsonElement) obj;
        }
        if (jsonObject.get("contentResponse") != null) {
            Object obj2 = jsonObject.get("contentResponse");
            obj2.getClass();
            return (JsonElement) obj2;
        }
        if (jsonObject.get("payload") == null) {
            return jsonElement;
        }
        Object obj3 = jsonObject.get("payload");
        obj3.getClass();
        return (JsonElement) obj3;
    }
}
