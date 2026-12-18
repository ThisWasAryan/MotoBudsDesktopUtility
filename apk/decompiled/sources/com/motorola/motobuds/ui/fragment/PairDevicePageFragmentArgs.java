package com.motorola.motobuds.ui.fragment;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.navigation.NavArgs;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/PairDevicePageFragmentArgs;", "Landroidx/navigation/NavArgs;", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class PairDevicePageFragmentArgs implements NavArgs {
    public final String a;
    public final String b;
    public final int c;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/PairDevicePageFragmentArgs$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public PairDevicePageFragmentArgs(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    @JvmStatic
    @NotNull
    public static final PairDevicePageFragmentArgs fromBundle(@NotNull Bundle bundle) {
        bundle.getClass();
        bundle.setClassLoader(PairDevicePageFragmentArgs.class.getClassLoader());
        return new PairDevicePageFragmentArgs(bundle.containsKey("extra_model") ? bundle.getString("extra_model") : null, bundle.containsKey("page_number") ? bundle.getInt("page_number") : 0, bundle.containsKey("extra_color") ? bundle.getString("extra_color") : "0");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PairDevicePageFragmentArgs)) {
            return false;
        }
        PairDevicePageFragmentArgs pairDevicePageFragmentArgs = (PairDevicePageFragmentArgs) obj;
        return Intrinsics.a(this.a, pairDevicePageFragmentArgs.a) && Intrinsics.a(this.b, pairDevicePageFragmentArgs.b) && this.c == pairDevicePageFragmentArgs.c;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return wa.g(l.t("PairDevicePageFragmentArgs(extraModel=", this.a, ", extraColor=", this.b, ", pageNumber="), this.c, ")");
    }
}
