package com.motorola.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.TypeConverter;
import kotlin.Metadata;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/motorola/metrics/MetricsEntityConverter;", "", "Lkotlinx/serialization/json/JsonObject;", "jsonObject", "", "fromJSONObject", "(Lkotlinx/serialization/json/JsonObject;)Ljava/lang/String;", "jsonString", "toJSONObject", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonObject;", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class MetricsEntityConverter {
    @TypeConverter
    @Nullable
    public final String fromJSONObject(@Nullable JsonObject jsonObject) {
        if (jsonObject != null) {
            return jsonObject.toString();
        }
        return null;
    }

    @TypeConverter
    @Nullable
    public final JsonObject toJSONObject(@Nullable String jsonString) {
        if (jsonString == null || jsonString.length() == 0) {
            return null;
        }
        JsonElement jsonElementC = Json.d.c(jsonString);
        jsonElementC.getClass();
        return (JsonObject) jsonElementC;
    }
}
