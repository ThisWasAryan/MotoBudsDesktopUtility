package com.motorola.buds.core.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.p9;
import defpackage.wa;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lcom/motorola/buds/core/metrics/SiriStatsData;", "", "Companion", "$serializer", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
@SourceDebugExtension
public final /* data */ class SiriStatsData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] j;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;
    public final String g;
    public final Map h;
    public final Map i;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/buds/core/metrics/SiriStatsData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/buds/core/metrics/SiriStatsData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<SiriStatsData> serializer() {
            return SiriStatsData$$serializer.a;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f;
        j = new Lazy[]{null, null, null, null, null, null, null, LazyKt.a(lazyThreadSafetyMode, new p9(19)), LazyKt.a(lazyThreadSafetyMode, new p9(20))};
    }

    public /* synthetic */ SiriStatsData(int i, int i2, int i3, int i4, int i5, int i6, long j2, String str, Map map, Map map2) {
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i4;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i5;
        }
        if ((i & 16) == 0) {
            this.e = 0;
        } else {
            this.e = i6;
        }
        if ((i & 32) == 0) {
            this.f = 0L;
        } else {
            this.f = j2;
        }
        if ((i & 64) == 0) {
            this.g = "";
        } else {
            this.g = str;
        }
        if ((i & 128) == 0) {
            this.h = new LinkedHashMap();
        } else {
            this.h = map;
        }
        if ((i & 256) == 0) {
            this.i = new LinkedHashMap();
        } else {
            this.i = map2;
        }
    }

    public final String a(int i) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (Map.Entry entry : this.h.entrySet()) {
            JsonElementBuildersKt.b(jsonObjectBuilder, (String) entry.getKey(), Integer.valueOf(((Number) entry.getValue()).intValue()));
        }
        JsonObject jsonObjectA = jsonObjectBuilder.a();
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        for (Map.Entry entry2 : this.i.entrySet()) {
            JsonElementBuildersKt.b(jsonObjectBuilder2, (String) entry2.getKey(), Integer.valueOf(((Number) entry2.getValue()).intValue()));
        }
        JsonObject jsonObjectA2 = jsonObjectBuilder2.a();
        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
        JsonElementBuildersKt.c(jsonObjectBuilder3, "action", jsonObjectA.toString());
        JsonElementBuildersKt.b(jsonObjectBuilder3, "actv", Integer.valueOf(this.d));
        JsonElementBuildersKt.b(jsonObjectBuilder3, "comp", Integer.valueOf(this.c));
        String str = this.g;
        if (str.length() == 0) {
            str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
            str.getClass();
        }
        JsonElementBuildersKt.c(jsonObjectBuilder3, "ddate", str);
        JsonElementBuildersKt.b(jsonObjectBuilder3, "errc", Integer.valueOf(this.e));
        JsonElementBuildersKt.b(jsonObjectBuilder3, "init", Integer.valueOf(this.b));
        JsonElementBuildersKt.b(jsonObjectBuilder3, "is_onb", Integer.valueOf(i));
        JsonElementBuildersKt.b(jsonObjectBuilder3, "latc", Long.valueOf(this.f));
        JsonElementBuildersKt.c(jsonObjectBuilder3, "pltc", jsonObjectA2.toString());
        JsonElementBuildersKt.b(jsonObjectBuilder3, "trig", Integer.valueOf(this.a));
        return jsonObjectBuilder3.a().toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SiriStatsData)) {
            return false;
        }
        SiriStatsData siriStatsData = (SiriStatsData) obj;
        return this.a == siriStatsData.a && this.b == siriStatsData.b && this.c == siriStatsData.c && this.d == siriStatsData.d && this.e == siriStatsData.e && this.f == siriStatsData.f && Intrinsics.a(this.g, siriStatsData.g) && Intrinsics.a(this.h, siriStatsData.h) && Intrinsics.a(this.i, siriStatsData.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + ((this.h.hashCode() + l.e(this.g, l.b(l.a(this.e, l.a(this.d, l.a(this.c, l.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31, this.f), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbH = wa.h(this.a, this.b, "SiriStatsData(trig=", ", init=", ", comp=");
        wa.n(sbH, this.c, ", actv=", this.d, ", errc=");
        sbH.append(this.e);
        sbH.append(", latc=");
        sbH.append(this.f);
        sbH.append(", ddate=");
        sbH.append(this.g);
        sbH.append(", actionCounts=");
        sbH.append(this.h);
        sbH.append(", platformCounts=");
        sbH.append(this.i);
        sbH.append(")");
        return sbH.toString();
    }
}
