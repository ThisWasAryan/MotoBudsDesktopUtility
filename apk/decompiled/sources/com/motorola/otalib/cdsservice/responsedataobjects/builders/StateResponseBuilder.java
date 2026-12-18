package com.motorola.otalib.cdsservice.responsedataobjects.builders;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.cdsservice.responsedataobjects.StateResponse;
import com.motorola.otalib.platform.OTALogger;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/cdsservice/responsedataobjects/builders/StateResponseBuilder;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class StateResponseBuilder {
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a4  */
    public static StateResponse a(JsonObject jsonObject) {
        String h;
        String h2;
        long jLongValue;
        String h3;
        String h4;
        Integer numE;
        Long lValueOf;
        Long lValueOf2;
        try {
            JsonElement jsonElement = (JsonElement) jsonObject.get("proceed");
            boolean zD = jsonElement != null ? JsonElementKt.d(JsonElementKt.g(jsonElement)) : false;
            JsonElement jsonElement2 = (JsonElement) jsonObject.get("context");
            if (jsonElement2 != null) {
                JsonPrimitive jsonPrimitiveG = JsonElementKt.g(jsonElement2);
                h = jsonPrimitiveG instanceof JsonNull ? null : jsonPrimitiveG.getH();
            }
            JsonElement jsonElement3 = (JsonElement) jsonObject.get("contextKey");
            if (jsonElement3 != null) {
                JsonPrimitive jsonPrimitiveG2 = JsonElementKt.g(jsonElement3);
                h2 = jsonPrimitiveG2 instanceof JsonNull ? null : jsonPrimitiveG2.getH();
            }
            JsonElement jsonElement4 = (JsonElement) jsonObject.get("contentTimestamp");
            long jLongValue2 = 0;
            if (jsonElement4 != null) {
                try {
                    lValueOf2 = Long.valueOf(JsonElementKt.h(JsonElementKt.g(jsonElement4)));
                } catch (JsonDecodingException unused) {
                    lValueOf2 = null;
                }
                if (lValueOf2 != null) {
                    jLongValue = lValueOf2.longValue();
                } else {
                    jLongValue = 0;
                }
            } else {
                jLongValue = 0;
            }
            JsonElement jsonElement5 = (JsonElement) jsonObject.get("reportingTags");
            if (jsonElement5 != null) {
                JsonPrimitive jsonPrimitiveG3 = JsonElementKt.g(jsonElement5);
                h3 = jsonPrimitiveG3 instanceof JsonNull ? null : jsonPrimitiveG3.getH();
            }
            JsonElement jsonElement6 = (JsonElement) jsonObject.get("trackingId");
            if (jsonElement6 != null) {
                JsonPrimitive jsonPrimitiveG4 = JsonElementKt.g(jsonElement6);
                h4 = jsonPrimitiveG4 instanceof JsonNull ? null : jsonPrimitiveG4.getH();
                if (h4 == null) {
                    h4 = "unknown";
                }
            } else {
                h4 = "unknown";
            }
            JsonElement jsonElement7 = (JsonElement) jsonObject.get("pollAfterSeconds");
            if (jsonElement7 != null) {
                try {
                    lValueOf = Long.valueOf(JsonElementKt.h(JsonElementKt.g(jsonElement7)));
                } catch (JsonDecodingException unused2) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    jLongValue2 = lValueOf.longValue();
                }
            }
            JsonElement jsonElement8 = (JsonElement) jsonObject.get("smartUpdateBitmap");
            int iIntValue = (jsonElement8 == null || (numE = JsonElementKt.e(JsonElementKt.g(jsonElement8))) == null) ? -1 : numE.intValue();
            JsonElement jsonElement9 = (JsonElement) jsonObject.get("content");
            JsonObject jsonObject2 = (jsonElement9 != null && (jsonElement9 instanceof JsonObject)) ? (JsonObject) jsonElement9 : null;
            JsonElement jsonElement10 = (JsonElement) jsonObject.get("uploadFailureLogs");
            return new StateResponse(zD, h, h2, jLongValue, h3, h4, jLongValue2, iIntValue, jsonObject2, jsonElement10 != null ? JsonElementKt.d(JsonElementKt.g(jsonElement10)) : false);
        } catch (Exception e) {
            OTALogger.b(com.motorola.otalib.cdsservice.utils.OTALogger.b("StateResponseBuilder"), "from(object) caught exception :" + e);
            return null;
        }
    }
}
