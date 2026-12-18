package com.motorola.motobuds.ui.fragment;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.navigation.NavArgs;
import defpackage.j;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DevicesListFragmentArgs;", "Landroidx/navigation/NavArgs;", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class DevicesListFragmentArgs implements NavArgs {
    public final boolean a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DevicesListFragmentArgs$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public DevicesListFragmentArgs(boolean z) {
        this.a = z;
    }

    @JvmStatic
    @NotNull
    public static final DevicesListFragmentArgs fromBundle(@NotNull Bundle bundle) {
        bundle.getClass();
        bundle.setClassLoader(DevicesListFragmentArgs.class.getClassLoader());
        if (bundle.containsKey("extra_auto_launch_details_activity")) {
            return new DevicesListFragmentArgs(bundle.getBoolean("extra_auto_launch_details_activity"));
        }
        j.x("Required argument \"extra_auto_launch_details_activity\" is missing and does not have an android:defaultValue");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DevicesListFragmentArgs) && this.a == ((DevicesListFragmentArgs) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "DevicesListFragmentArgs(extraAutoLaunchDetailsActivity=" + this.a + ")";
    }
}
