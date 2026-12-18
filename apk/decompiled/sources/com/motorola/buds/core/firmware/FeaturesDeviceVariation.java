package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0083\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lcom/motorola/buds/core/firmware/FeaturesDeviceVariation;", "", "Companion", "$serializer", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
final /* data */ class FeaturesDeviceVariation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] d = {null, null, LazyKt.a(LazyThreadSafetyMode.f, new a(0))};
    public final String a;
    public final String b;
    public final List c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/buds/core/firmware/FeaturesDeviceVariation$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/buds/core/firmware/FeaturesDeviceVariation;", "serializer", "()Lkotlinx/serialization/KSerializer;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<FeaturesDeviceVariation> serializer() {
            return FeaturesDeviceVariation$$serializer.a;
        }
    }

    public /* synthetic */ FeaturesDeviceVariation(int i, String str, String str2, List list) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.a(i, 3, FeaturesDeviceVariation$$serializer.a.getB());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeaturesDeviceVariation)) {
            return false;
        }
        FeaturesDeviceVariation featuresDeviceVariation = (FeaturesDeviceVariation) obj;
        return Intrinsics.a(this.a, featuresDeviceVariation.a) && Intrinsics.a(this.b, featuresDeviceVariation.b) && Intrinsics.a(this.c, featuresDeviceVariation.c);
    }

    public final int hashCode() {
        int iE = l.e(this.b, this.a.hashCode() * 31, 31);
        List list = this.c;
        return iE + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = l.t("FeaturesDeviceVariation(modelId=", this.a, ", internalName=", this.b, ", firmware=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
