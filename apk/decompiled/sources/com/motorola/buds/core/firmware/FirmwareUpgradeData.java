package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.v5;
import defpackage.wa;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareUpgradeData;", "", "Companion", "$serializer", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class FirmwareUpgradeData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] i = {null, null, null, null, null, null, LazyKt.a(LazyThreadSafetyMode.f, new v5(7)), null};
    public String a;
    public double b;
    public String c;
    public String d;
    public String e;
    public boolean f;
    public Map g;
    public String h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareUpgradeData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/buds/core/firmware/FirmwareUpgradeData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<FirmwareUpgradeData> serializer() {
            return FirmwareUpgradeData$$serializer.a;
        }
    }

    public FirmwareUpgradeData(String str, double d, String str2, String str3, String str4, boolean z, Map map, String str5) {
        this.a = str;
        this.b = d;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = map;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FirmwareUpgradeData)) {
            return false;
        }
        FirmwareUpgradeData firmwareUpgradeData = (FirmwareUpgradeData) obj;
        return Intrinsics.a(this.a, firmwareUpgradeData.a) && Double.compare(this.b, firmwareUpgradeData.b) == 0 && Intrinsics.a(this.c, firmwareUpgradeData.c) && Intrinsics.a(this.d, firmwareUpgradeData.d) && Intrinsics.a(this.e, firmwareUpgradeData.e) && this.f == firmwareUpgradeData.f && Intrinsics.a(this.g, firmwareUpgradeData.g) && Intrinsics.a(this.h, firmwareUpgradeData.h);
    }

    public final int hashCode() {
        int iHashCode = (Double.hashCode(this.b) + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iC = l.c(l.e(this.e, l.e(this.d, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31, this.f);
        Map map = this.g;
        int iHashCode2 = (iC + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.h;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        double d = this.b;
        String str2 = this.c;
        String str3 = this.d;
        String str4 = this.e;
        boolean z = this.f;
        Map map = this.g;
        String str5 = this.h;
        StringBuilder sb = new StringBuilder("FirmwareUpgradeData(version=");
        sb.append(str);
        sb.append(", size=");
        sb.append(d);
        wa.o(sb, ", about=", str2, ", sha256=", str3);
        sb.append(", details=");
        sb.append(str4);
        sb.append(", isForceOTA=");
        sb.append(z);
        sb.append(", localizedAboutMap=");
        sb.append(map);
        sb.append(", versionName=");
        sb.append(str5);
        sb.append(")");
        return sb.toString();
    }
}
