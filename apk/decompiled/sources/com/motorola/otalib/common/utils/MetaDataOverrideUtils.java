package com.motorola.otalib.common.utils;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.metaData.CheckForUpgradeTriggeredBy;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.platform.OTALogger;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.internal.StringOpsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/common/utils/MetaDataOverrideUtils;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MetaDataOverrideUtils {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[CheckForUpgradeTriggeredBy.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                CheckForUpgradeTriggeredBy checkForUpgradeTriggeredBy = CheckForUpgradeTriggeredBy.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                CheckForUpgradeTriggeredBy checkForUpgradeTriggeredBy2 = CheckForUpgradeTriggeredBy.f;
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                CheckForUpgradeTriggeredBy checkForUpgradeTriggeredBy3 = CheckForUpgradeTriggeredBy.f;
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void a(MetaData metaData, String str) {
        CheckForUpgradeTriggeredBy checkForUpgradeTriggeredByValueOf;
        JsonElement jsonElement;
        if (metaData.get_uiWorkflowControl() == null || str.length() == 0) {
            return;
        }
        try {
            JsonObject jsonObject = metaData.get_uiWorkflowControl();
            jsonObject.getClass();
            try {
                checkForUpgradeTriggeredByValueOf = CheckForUpgradeTriggeredBy.valueOf(str);
            } catch (Exception unused) {
                checkForUpgradeTriggeredByValueOf = CheckForUpgradeTriggeredBy.f;
            }
            int iOrdinal = checkForUpgradeTriggeredByValueOf.ordinal();
            JsonObject jsonObjectF = null;
            if (iOrdinal == 0) {
                JsonElement jsonElement2 = (JsonElement) jsonObject.get("user");
                if (jsonElement2 != null) {
                    jsonObjectF = JsonElementKt.f(jsonElement2);
                }
            } else if (iOrdinal == 1) {
                JsonElement jsonElement3 = (JsonElement) jsonObject.get("setup");
                if (jsonElement3 != null) {
                    jsonObjectF = JsonElementKt.f(jsonElement3);
                }
            } else if (iOrdinal == 2) {
                JsonElement jsonElement4 = (JsonElement) jsonObject.get("polling");
                if (jsonElement4 != null) {
                    jsonObjectF = JsonElementKt.f(jsonElement4);
                }
            } else if (iOrdinal == 3 && (jsonElement = (JsonElement) jsonObject.get("notification")) != null) {
                jsonObjectF = JsonElementKt.f(jsonElement);
            }
            if (jsonObjectF != null) {
                b(jsonObjectF, metaData, str);
            }
        } catch (Exception e) {
            OTALogger.a(com.motorola.otalib.cdsservice.utils.OTALogger.b("MetaDataOverrideUtils"), l.j("Exception in from: ", e.getMessage()));
        }
    }

    public static void b(JsonObject jsonObject, MetaData metaData, String str) {
        Boolean boolB;
        Boolean boolB2;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElement jsonElement = (JsonElement) jsonObject.get("forced");
        JsonElementBuildersKt.a(jsonObjectBuilder, "forced", Boolean.valueOf((jsonElement == null || (boolB2 = StringOpsKt.b(JsonElementKt.g(jsonElement).getH())) == null) ? metaData.t() : boolB2.booleanValue()));
        JsonElement jsonElement2 = (JsonElement) jsonObject.get("wifionly");
        JsonElementBuildersKt.a(jsonObjectBuilder, "wifionly", Boolean.valueOf((jsonElement2 == null || (boolB = StringOpsKt.b(JsonElementKt.g(jsonElement2).getH())) == null) ? metaData.v() : boolB.booleanValue()));
        JsonElementBuildersKt.c(jsonObjectBuilder, "updateReqTriggeredBy", str);
        jsonObjectBuilder.a();
    }
}
