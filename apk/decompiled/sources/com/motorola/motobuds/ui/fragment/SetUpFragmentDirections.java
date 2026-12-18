package com.motorola.motobuds.ui.fragment;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.navigation.NavDirections;
import com.motorola.motobuds.R;
import com.motorola.motobuds.data.BTDeviceDetails;
import defpackage.y5;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/SetUpFragmentDirections;", "", "ActionSetupToTutorialContainer", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SetUpFragmentDirections {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/SetUpFragmentDirections$ActionSetupToTutorialContainer;", "Landroidx/navigation/NavDirections;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ActionSetupToTutorialContainer implements NavDirections {
        public final BTDeviceDetails a;

        public ActionSetupToTutorialContainer(BTDeviceDetails bTDeviceDetails) {
            this.a = bTDeviceDetails;
        }

        @Override // androidx.navigation.NavDirections
        public final Bundle b() {
            Bundle bundle = new Bundle();
            boolean zIsAssignableFrom = Parcelable.class.isAssignableFrom(BTDeviceDetails.class);
            Parcelable parcelable = this.a;
            if (zIsAssignableFrom) {
                bundle.putParcelable("device_details", parcelable);
                return bundle;
            }
            if (Serializable.class.isAssignableFrom(BTDeviceDetails.class)) {
                bundle.putSerializable("device_details", (Serializable) parcelable);
                return bundle;
            }
            y5.s(BTDeviceDetails.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
            return null;
        }

        @Override // androidx.navigation.NavDirections
        public final int c() {
            return R.id.action_setup_to_tutorialContainer;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionSetupToTutorialContainer) && this.a.equals(((ActionSetupToTutorialContainer) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return "ActionSetupToTutorialContainer(deviceDetails=" + this.a + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/SetUpFragmentDirections$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }
}
