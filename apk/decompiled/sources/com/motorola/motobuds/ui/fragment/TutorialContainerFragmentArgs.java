package com.motorola.motobuds.ui.fragment;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.navigation.NavArgs;
import com.motorola.motobuds.data.BTDeviceDetails;
import defpackage.j;
import defpackage.y5;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/TutorialContainerFragmentArgs;", "Landroidx/navigation/NavArgs;", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class TutorialContainerFragmentArgs implements NavArgs {
    public final BTDeviceDetails a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/TutorialContainerFragmentArgs$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public TutorialContainerFragmentArgs(BTDeviceDetails bTDeviceDetails) {
        this.a = bTDeviceDetails;
    }

    @JvmStatic
    @NotNull
    public static final TutorialContainerFragmentArgs fromBundle(@NotNull Bundle bundle) {
        bundle.getClass();
        bundle.setClassLoader(TutorialContainerFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("device_details")) {
            j.x("Required argument \"device_details\" is missing and does not have an android:defaultValue");
            return null;
        }
        if (!Parcelable.class.isAssignableFrom(BTDeviceDetails.class) && !Serializable.class.isAssignableFrom(BTDeviceDetails.class)) {
            y5.s(BTDeviceDetails.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
            return null;
        }
        BTDeviceDetails bTDeviceDetails = (BTDeviceDetails) bundle.get("device_details");
        if (bTDeviceDetails != null) {
            return new TutorialContainerFragmentArgs(bTDeviceDetails);
        }
        j.x("Argument \"device_details\" is marked as non-null but was passed a null value.");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TutorialContainerFragmentArgs) && this.a.equals(((TutorialContainerFragmentArgs) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "TutorialContainerFragmentArgs(deviceDetails=" + this.a + ")";
    }
}
