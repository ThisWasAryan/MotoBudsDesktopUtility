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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0083\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lcom/motorola/buds/core/firmware/FeaturesFirmwareConfig;", "", "Companion", "$serializer", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
final /* data */ class FeaturesFirmwareConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] g;
    public final String a;
    public final boolean b;
    public final String c;
    public final List d;
    public final List e;
    public final String f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/buds/core/firmware/FeaturesFirmwareConfig$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/buds/core/firmware/FeaturesFirmwareConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<FeaturesFirmwareConfig> serializer() {
            return FeaturesFirmwareConfig$$serializer.a;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f;
        g = new Lazy[]{null, null, null, LazyKt.a(lazyThreadSafetyMode, new a(2)), LazyKt.a(lazyThreadSafetyMode, new a(3)), null};
    }

    public /* synthetic */ FeaturesFirmwareConfig(int i, String str, boolean z, String str2, List list, List list2, String str3) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.a(i, 7, FeaturesFirmwareConfig$$serializer.a.getB());
            throw null;
        }
        this.a = str;
        this.b = z;
        this.c = str2;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeaturesFirmwareConfig)) {
            return false;
        }
        FeaturesFirmwareConfig featuresFirmwareConfig = (FeaturesFirmwareConfig) obj;
        return Intrinsics.a(this.a, featuresFirmwareConfig.a) && this.b == featuresFirmwareConfig.b && Intrinsics.a(this.c, featuresFirmwareConfig.c) && Intrinsics.a(this.d, featuresFirmwareConfig.d) && Intrinsics.a(this.e, featuresFirmwareConfig.e) && Intrinsics.a(this.f, featuresFirmwareConfig.f);
    }

    public final int hashCode() {
        int iE = l.e(this.c, l.c(this.a.hashCode() * 31, 31, this.b), 31);
        List list = this.d;
        int iHashCode = (iE + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.e;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.f;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "FeaturesFirmwareConfig(assetPath=" + this.a + ", isAssetAvailable=" + this.b + ", firmwareNotesKeyName=" + this.c + ", channelIds=" + this.d + ", colourIds=" + this.e + ", cachePath=" + this.f + ")";
    }
}
