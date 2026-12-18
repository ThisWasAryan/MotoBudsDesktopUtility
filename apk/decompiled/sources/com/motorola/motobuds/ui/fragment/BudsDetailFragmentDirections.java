package com.motorola.motobuds.ui.fragment;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.navigation.NavDirections;
import com.motorola.motobuds.R;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u000b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections;", "", "ActionsLaunchSoundsFragment", "ActionsLaunchOthersFragment", "ActionsLaunchGesturesFragment", "ActionsLaunchFirmwareUpdateFragment", "ActionFragmentBudsDetailsToSendBugFragment", "ActionFragmentBudsDetailsToFragmentGestureMenu", "ActionLaunchDashboardFragment", "ActionLaunchFmdFragment", "ActionsLaunchOobOtaFragment", "ActionFragmentBudsDetailsToFragmentDangerDetection", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsDetailFragmentDirections {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections$ActionFragmentBudsDetailsToFragmentDangerDetection;", "Landroidx/navigation/NavDirections;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ActionFragmentBudsDetailsToFragmentDangerDetection implements NavDirections {
        public final String a;

        public ActionFragmentBudsDetailsToFragmentDangerDetection(String str) {
            this.a = str;
        }

        @Override // androidx.navigation.NavDirections
        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("macAddress", this.a);
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public final int c() {
            return R.id.action_fragment_buds_details_to_fragment_danger_detection;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionFragmentBudsDetailsToFragmentDangerDetection) && this.a.equals(((ActionFragmentBudsDetailsToFragmentDangerDetection) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return l.k("ActionFragmentBudsDetailsToFragmentDangerDetection(macAddress=", this.a, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections$ActionFragmentBudsDetailsToFragmentGestureMenu;", "Landroidx/navigation/NavDirections;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ActionFragmentBudsDetailsToFragmentGestureMenu implements NavDirections {
        public final String a;

        public ActionFragmentBudsDetailsToFragmentGestureMenu(String str) {
            this.a = str;
        }

        @Override // androidx.navigation.NavDirections
        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("macAddress", this.a);
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public final int c() {
            return R.id.action_fragment_buds_details_to_fragment_gesture_menu;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionFragmentBudsDetailsToFragmentGestureMenu) && this.a.equals(((ActionFragmentBudsDetailsToFragmentGestureMenu) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return l.k("ActionFragmentBudsDetailsToFragmentGestureMenu(macAddress=", this.a, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections$ActionFragmentBudsDetailsToSendBugFragment;", "Landroidx/navigation/NavDirections;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ActionFragmentBudsDetailsToSendBugFragment implements NavDirections {
        public final String a;

        public ActionFragmentBudsDetailsToSendBugFragment(String str) {
            str.getClass();
            this.a = str;
        }

        @Override // androidx.navigation.NavDirections
        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("macAddress", this.a);
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public final int c() {
            return R.id.action_fragment_buds_details_to_sendBugFragment;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionFragmentBudsDetailsToSendBugFragment) && Intrinsics.a(this.a, ((ActionFragmentBudsDetailsToSendBugFragment) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return l.k("ActionFragmentBudsDetailsToSendBugFragment(macAddress=", this.a, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections$ActionLaunchDashboardFragment;", "Landroidx/navigation/NavDirections;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ActionLaunchDashboardFragment implements NavDirections {
        @Override // androidx.navigation.NavDirections
        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isNotFreshLaunch", true);
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public final int c() {
            return R.id.action_launch_dashboard_fragment;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ActionLaunchDashboardFragment);
        }

        public final int hashCode() {
            return Boolean.hashCode(true);
        }

        public final String toString() {
            return "ActionLaunchDashboardFragment(isNotFreshLaunch=true)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections$ActionLaunchFmdFragment;", "Landroidx/navigation/NavDirections;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ActionLaunchFmdFragment implements NavDirections {
        public final String a;

        public ActionLaunchFmdFragment(String str) {
            this.a = str;
        }

        @Override // androidx.navigation.NavDirections
        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("macAddress", this.a);
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public final int c() {
            return R.id.action_launch_fmd_fragment;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionLaunchFmdFragment) && this.a.equals(((ActionLaunchFmdFragment) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return l.k("ActionLaunchFmdFragment(macAddress=", this.a, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections$ActionsLaunchFirmwareUpdateFragment;", "Landroidx/navigation/NavDirections;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ActionsLaunchFirmwareUpdateFragment implements NavDirections {
        public final String a;

        public ActionsLaunchFirmwareUpdateFragment(String str) {
            str.getClass();
            this.a = str;
        }

        @Override // androidx.navigation.NavDirections
        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("macAddress", this.a);
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public final int c() {
            return R.id.actions_launch_firmware_update_fragment;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionsLaunchFirmwareUpdateFragment) && Intrinsics.a(this.a, ((ActionsLaunchFirmwareUpdateFragment) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return l.k("ActionsLaunchFirmwareUpdateFragment(macAddress=", this.a, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections$ActionsLaunchGesturesFragment;", "Landroidx/navigation/NavDirections;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ActionsLaunchGesturesFragment implements NavDirections {
        @Override // androidx.navigation.NavDirections
        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putInt("page_index", 2);
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public final int c() {
            return R.id.actions_launch_gestures_fragment;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ActionsLaunchGesturesFragment);
        }

        public final int hashCode() {
            return Integer.hashCode(2);
        }

        public final String toString() {
            return "ActionsLaunchGesturesFragment(pageIndex=2)";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections$ActionsLaunchOobOtaFragment;", "Landroidx/navigation/NavDirections;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ActionsLaunchOobOtaFragment implements NavDirections {
        public final String a;

        public ActionsLaunchOobOtaFragment(String str) {
            this.a = str;
        }

        @Override // androidx.navigation.NavDirections
        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("macAddress", this.a);
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public final int c() {
            return R.id.actions_launch_oob_ota_fragment;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionsLaunchOobOtaFragment) && this.a.equals(((ActionsLaunchOobOtaFragment) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return l.k("ActionsLaunchOobOtaFragment(macAddress=", this.a, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections$ActionsLaunchOthersFragment;", "Landroidx/navigation/NavDirections;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ActionsLaunchOthersFragment implements NavDirections {
        public final String a;

        public ActionsLaunchOthersFragment(String str) {
            this.a = str;
        }

        @Override // androidx.navigation.NavDirections
        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("macAddress", this.a);
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public final int c() {
            return R.id.actions_launch_others_fragment;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionsLaunchOthersFragment) && this.a.equals(((ActionsLaunchOthersFragment) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return l.k("ActionsLaunchOthersFragment(macAddress=", this.a, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections$ActionsLaunchSoundsFragment;", "Landroidx/navigation/NavDirections;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class ActionsLaunchSoundsFragment implements NavDirections {
        public final String a;

        public ActionsLaunchSoundsFragment(String str) {
            this.a = str;
        }

        @Override // androidx.navigation.NavDirections
        public final Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("macAddress", this.a);
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public final int c() {
            return R.id.actions_launch_sounds_fragment;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionsLaunchSoundsFragment) && this.a.equals(((ActionsLaunchSoundsFragment) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return l.k("ActionsLaunchSoundsFragment(macAddress=", this.a, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/fragment/BudsDetailFragmentDirections$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static NavDirections a(String str) {
            str.getClass();
            return new ActionFragmentBudsDetailsToSendBugFragment(str);
        }

        public static NavDirections b() {
            return new ActionLaunchDashboardFragment();
        }

        public static NavDirections c(String str) {
            return new ActionLaunchFmdFragment(str);
        }

        public static NavDirections d(String str) {
            str.getClass();
            return new ActionsLaunchFirmwareUpdateFragment(str);
        }

        public static NavDirections e() {
            return new ActionsLaunchGesturesFragment();
        }
    }
}
