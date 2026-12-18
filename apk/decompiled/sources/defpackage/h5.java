package defpackage;

import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.ui.activity.TutorialActivity;
import com.motorola.motobuds.ui.fragment.DevicesListFragment;
import com.motorola.motobuds.viewmodel.HomeActivityViewModel;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h5 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ DevicesListFragment g;

    public /* synthetic */ h5(DevicesListFragment devicesListFragment, int i) {
        this.f = i;
        this.g = devicesListFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        DevicesListFragment devicesListFragment = this.g;
        switch (i) {
            case 0:
                String str = DevicesListFragment.E0;
                HomeActivityViewModel homeActivityViewModelX0 = devicesListFragment.x0();
                HashSet hashSet = devicesListFragment.t0;
                devicesListFragment.z0(CollectionsKt.k0(homeActivityViewModelX0.n));
                int i2 = devicesListFragment.s0;
                if (i2 > 1) {
                    devicesListFragment.C0();
                } else if (i2 == 1) {
                    if (devicesListFragment.p0().r && !devicesListFragment.p0().q) {
                        MotoBudsPreferencesManager motoBudsPreferencesManagerW0 = devicesListFragment.w0();
                        String str2 = ((BTDeviceDetails) CollectionsKt.v(hashSet)).h;
                        str2.getClass();
                        Set<String> stringSet = motoBudsPreferencesManagerW0.f().getStringSet("device_is_paired_from_in_app", new LinkedHashSet());
                        if (stringSet == null) {
                            stringSet = new LinkedHashSet<>();
                        }
                        if (!stringSet.contains(str2) && !devicesListFragment.p0().s) {
                            if (devicesListFragment.w0().j(((BTDeviceDetails) CollectionsKt.v(hashSet)).h)) {
                                devicesListFragment.y0((BTDeviceDetails) CollectionsKt.v(hashSet));
                            } else {
                                Log.d(DevicesListFragment.E0, "launching tutorial ");
                                Intent intent = new Intent(devicesListFragment.d0(), (Class<?>) TutorialActivity.class);
                                intent.putExtra("paired_device_details", (Parcelable) CollectionsKt.v(hashSet));
                                devicesListFragment.B0.a(intent);
                            }
                            devicesListFragment.p0().o = ((BTDeviceDetails) CollectionsKt.v(hashSet)).h;
                            devicesListFragment.v0().x(devicesListFragment.p0().o);
                            devicesListFragment.p0().q = true;
                        }
                    }
                    devicesListFragment.C0();
                }
                break;
            case 1:
                DevicesListFragment.u0(devicesListFragment);
                break;
            default:
                DevicesListFragment.u0(devicesListFragment);
                break;
        }
    }
}
