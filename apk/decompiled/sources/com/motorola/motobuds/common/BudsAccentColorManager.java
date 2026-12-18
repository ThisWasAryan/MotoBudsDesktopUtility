package com.motorola.motobuds.common;

import android.graphics.Color;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.features.AccentColorConfig;
import com.motorola.motobuds.features.DeviceVariation;
import defpackage.wa;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/common/BudsAccentColorManager;", "", "ParsedAccentColor", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BudsAccentColorManager {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final int b = Color.parseColor("#0076DB");
    public static final int c = Color.parseColor("#A6C8FF");

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/BudsAccentColorManager$ParsedAccentColor;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ParsedAccentColor {
        public final int a;
        public final int b;

        public ParsedAccentColor(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedAccentColor)) {
                return false;
            }
            ParsedAccentColor parsedAccentColor = (ParsedAccentColor) obj;
            return this.a == parsedAccentColor.a && this.b == parsedAccentColor.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
        }

        public final String toString() {
            return wa.d(this.a, this.b, "ParsedAccentColor(light=", ", dark=", ")");
        }
    }

    public static int a(String str, String str2, boolean z) {
        int i = z ? c : b;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Map map = (Map) a.get(lowerCase);
            if (map != null) {
                if (str2 == null || str2.length() == 0) {
                    str2 = "0";
                }
                ParsedAccentColor parsedAccentColor = (ParsedAccentColor) map.get(str2);
                if (parsedAccentColor != null) {
                    return z ? parsedAccentColor.b : parsedAccentColor.a;
                }
            }
        }
        return i;
    }

    public static void b(List list) {
        ConcurrentHashMap concurrentHashMap = a;
        concurrentHashMap.clear();
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DeviceVariation deviceVariation = (DeviceVariation) it.next();
            String modelId = deviceVariation.getModelId();
            if (modelId != null) {
                String lowerCase = modelId.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Map<String, AccentColorConfig> vdlAccentColors = deviceVariation.getVdlAccentColors();
                if (vdlAccentColors != null) {
                    HashMap map = new HashMap(vdlAccentColors.size());
                    for (Map.Entry<String, AccentColorConfig> entry : vdlAccentColors.entrySet()) {
                        String key = entry.getKey();
                        AccentColorConfig value = entry.getValue();
                        try {
                            map.put(key, new ParsedAccentColor(Color.parseColor(value.getLight()), Color.parseColor(value.getDark())));
                        } catch (Exception unused) {
                        }
                    }
                    if (!map.isEmpty()) {
                        concurrentHashMap.put(lowerCase, map);
                    }
                }
            }
        }
    }
}
