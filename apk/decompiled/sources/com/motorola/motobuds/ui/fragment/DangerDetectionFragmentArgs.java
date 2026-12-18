package com.motorola.motobuds.ui.fragment;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.navigation.NavArgs;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DangerDetectionFragmentArgs;", "Landroidx/navigation/NavArgs;", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class DangerDetectionFragmentArgs implements NavArgs {
    public final String a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/DangerDetectionFragmentArgs$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public DangerDetectionFragmentArgs(String str) {
        this.a = str;
    }

    @JvmStatic
    @NotNull
    public static final DangerDetectionFragmentArgs fromBundle(@NotNull Bundle bundle) {
        bundle.getClass();
        bundle.setClassLoader(DangerDetectionFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("macAddress")) {
            j.x("Required argument \"macAddress\" is missing and does not have an android:defaultValue");
            return null;
        }
        String string = bundle.getString("macAddress");
        if (string != null) {
            return new DangerDetectionFragmentArgs(string);
        }
        j.x("Argument \"macAddress\" is marked as non-null but was passed a null value.");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DangerDetectionFragmentArgs) && this.a.equals(((DangerDetectionFragmentArgs) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return l.k("DangerDetectionFragmentArgs(macAddress=", this.a, ")");
    }
}
