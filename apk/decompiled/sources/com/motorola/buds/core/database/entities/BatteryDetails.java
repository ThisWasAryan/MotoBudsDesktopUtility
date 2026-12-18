package com.motorola.buds.core.database.entities;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lcom/motorola/buds/core/database/entities/BatteryDetails;", "", "Companion", "$serializer", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class BatteryDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public int a;
    public int b;
    public int c;
    public boolean d = false;
    public boolean e = false;
    public boolean f = false;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/buds/core/database/entities/BatteryDetails$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/buds/core/database/entities/BatteryDetails;", "serializer", "()Lkotlinx/serialization/KSerializer;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<BatteryDetails> serializer() {
            return BatteryDetails$$serializer.a;
        }
    }

    public BatteryDetails(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean a() {
        return (this.c == -1 && this.a == -1 && this.b == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatteryDetails)) {
            return false;
        }
        BatteryDetails batteryDetails = (BatteryDetails) obj;
        return this.a == batteryDetails.a && this.b == batteryDetails.b && this.c == batteryDetails.c && this.d == batteryDetails.d && this.e == batteryDetails.e && this.f == batteryDetails.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + l.c(l.c(l.a(this.c, l.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        boolean z = this.d;
        boolean z2 = this.e;
        boolean z3 = this.f;
        StringBuilder sbH = wa.h(i, i2, "BatteryDetails(leftBudsBattery=", ", rightBudsBattery=", ", caseBattery=");
        sbH.append(i3);
        sbH.append(", leftCharging=");
        sbH.append(z);
        sbH.append(", rightCharging=");
        sbH.append(z2);
        sbH.append(", caseCharging=");
        sbH.append(z3);
        sbH.append(")");
        return sbH.toString();
    }
}
