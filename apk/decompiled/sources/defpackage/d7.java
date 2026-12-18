package defpackage;

import android.os.RemoteException;
import android.util.Log;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.repository.GestureRepositoryImpl;
import com.motorola.motobuds.ui.activity.BudsDetailedInfoActivity;
import com.motorola.motobuds.ui.fragment.GestureControlsFragment;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d7 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ GestureControlsFragment g;

    public /* synthetic */ d7(GestureControlsFragment gestureControlsFragment, int i) {
        this.f = i;
        this.g = gestureControlsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        Unit unit = Unit.a;
        GestureControlsFragment gestureControlsFragment = this.g;
        switch (i) {
            case 0:
                String str = (String) gestureControlsFragment.w0().n1.g;
                return str == null ? "" : str;
            case 1:
                gestureControlsFragment.w0().a0(false);
                gestureControlsFragment.y0().y(0, 3, 15);
                gestureControlsFragment.n0();
                return unit;
            case 2:
                gestureControlsFragment.y0().y(0, 3, 0);
                gestureControlsFragment.n0();
                return unit;
            case 3:
                gestureControlsFragment.n0();
                return unit;
            case 4:
                return Boolean.valueOf(gestureControlsFragment.u0().f(gestureControlsFragment.v0(), BudsFeature.AI, null));
            case 5:
                return (BudsDetailedInfoActivity) gestureControlsFragment.b0();
            case 6:
                Iterator it = CollectionsKt.H(0, 1, 2, 3).iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    gestureControlsFragment.y0().q(Integer.valueOf(iIntValue), 0, gestureControlsFragment.w0().B().getAddress());
                    gestureControlsFragment.y0().q(Integer.valueOf(iIntValue), 1, gestureControlsFragment.w0().B().getAddress());
                }
                GestureControlsViewModel gestureControlsViewModelY0 = gestureControlsFragment.y0();
                Log.d(gestureControlsViewModelY0.j, "resetGestureSettings");
                String str2 = gestureControlsViewModelY0.p;
                if (str2 != null) {
                    GestureRepositoryImpl gestureRepositoryImpl = gestureControlsViewModelY0.g;
                    gestureRepositoryImpl.getClass();
                    String str3 = GestureRepositoryImpl.e;
                    Log.d(str3, "resetGestures: mac=".concat(str2));
                    try {
                        gestureRepositoryImpl.b.H(str2, new ToggleUnit(254, 1, 254));
                    } catch (RemoteException e) {
                        Log.e(str3, "resetGestures: Error", e);
                    }
                    break;
                }
                gestureControlsFragment.n0();
                return unit;
            case 7:
                gestureControlsFragment.n0();
                return unit;
            default:
                gestureControlsFragment.n0();
                return unit;
        }
    }
}
