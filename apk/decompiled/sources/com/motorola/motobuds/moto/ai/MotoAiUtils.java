package com.motorola.motobuds.moto.ai;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.uxcore.sdk.model.JsonConstants;
import com.motorola.uxcore.sdk.model.QueryRequest;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/moto/ai/MotoAiUtils;", "", "MotoAiFeature", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MotoAiUtils {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/moto/ai/MotoAiUtils$MotoAiFeature;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class MotoAiFeature {
        public static final /* synthetic */ MotoAiFeature[] f;
        public static final /* synthetic */ EnumEntries g;

        /* JADX INFO: Fake field, exist only in values array */
        MotoAiFeature EF5;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/moto/ai/MotoAiUtils$MotoAiFeature$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        @SourceDebugExtension
        public static final class Companion {
        }

        static {
            MotoAiFeature[] motoAiFeatureArr = {new MotoAiFeature("REQUEST_MOTO_AI_PROMPT", 0), new MotoAiFeature("MOTO_AI_PROMPT_DISMISS", 1)};
            f = motoAiFeatureArr;
            g = EnumEntriesKt.a(motoAiFeatureArr);
        }

        public static MotoAiFeature valueOf(String str) {
            return (MotoAiFeature) Enum.valueOf(MotoAiFeature.class, str);
        }

        public static MotoAiFeature[] values() {
            return (MotoAiFeature[]) f.clone();
        }
    }

    public static QueryRequest a(String str) throws JSONException {
        String str2;
        if (str != null) {
            MotoAiFeature[] motoAiFeatureArr = MotoAiFeature.f;
            str2 = "REQUEST_MOTO_AI_PROMPT";
        } else {
            str2 = "REQUEST_MOTO_AI_FEATURE_LIST";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(JsonConstants.KEY_FEATURE, str2);
        if (str != null) {
            jSONObject.put(JsonConstants.KEY_DEVICE_EVENT, str);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(JsonConstants.KEY_REQUEST, new JSONArray().put(jSONObject));
        String string = jSONObject2.toString();
        string.getClass();
        return new QueryRequest("BUD", CollectionsKt.H("MIC", "SPEAKER"), UUID.randomUUID().toString(), string);
    }
}
