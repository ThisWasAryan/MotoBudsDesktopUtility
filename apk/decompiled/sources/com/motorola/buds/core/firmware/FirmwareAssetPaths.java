package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import defpackage.v5;
import defpackage.wa;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareAssetPaths;", "", "Companion", "$serializer", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Serializable
public final /* data */ class FirmwareAssetPaths {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] i;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final List f;
    public final boolean g;
    public final String h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/motorola/buds/core/firmware/FirmwareAssetPaths$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lcom/motorola/buds/core/firmware/FirmwareAssetPaths;", "serializer", "()Lkotlinx/serialization/KSerializer;", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        @NotNull
        public final KSerializer<FirmwareAssetPaths> serializer() {
            return FirmwareAssetPaths$$serializer.a;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f;
        i = new Lazy[]{null, null, null, null, LazyKt.a(lazyThreadSafetyMode, new v5(5)), LazyKt.a(lazyThreadSafetyMode, new v5(6)), null, null};
    }

    public /* synthetic */ FirmwareAssetPaths(int i2, String str, String str2, String str3, String str4, List list, List list2, boolean z, String str5) {
        if (207 != (i2 & 207)) {
            PluginExceptionsKt.a(i2, 207, FirmwareAssetPaths$$serializer.a.getB());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = list;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = list2;
        }
        this.g = z;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FirmwareAssetPaths)) {
            return false;
        }
        FirmwareAssetPaths firmwareAssetPaths = (FirmwareAssetPaths) obj;
        return Intrinsics.a(this.a, firmwareAssetPaths.a) && Intrinsics.a(this.b, firmwareAssetPaths.b) && Intrinsics.a(this.c, firmwareAssetPaths.c) && Intrinsics.a(this.d, firmwareAssetPaths.d) && Intrinsics.a(this.e, firmwareAssetPaths.e) && Intrinsics.a(this.f, firmwareAssetPaths.f) && this.g == firmwareAssetPaths.g && Intrinsics.a(this.h, firmwareAssetPaths.h);
    }

    public final int hashCode() {
        int iE = l.e(this.d, l.e(this.c, l.e(this.b, this.a.hashCode() * 31, 31), 31), 31);
        List list = this.e;
        int iHashCode = (iE + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f;
        return this.h.hashCode() + l.c((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sbT = l.t("FirmwareAssetPaths(modelId=", this.a, ", name=", this.b, ", assetPath=");
        wa.o(sbT, this.c, ", cachePath=", this.d, ", colourIds=");
        sbT.append(this.e);
        sbT.append(", channelIds=");
        sbT.append(this.f);
        sbT.append(", isAssetAvailable=");
        sbT.append(this.g);
        sbT.append(", firmwareNotesKeyName=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }

    public FirmwareAssetPaths(String str, String str2, String str3, String str4, List list, List list2, boolean z, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = list2;
        this.g = z;
        this.h = str5;
    }
}
