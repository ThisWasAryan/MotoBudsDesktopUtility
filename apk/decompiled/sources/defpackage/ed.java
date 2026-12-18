package defpackage;

import android.view.View;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ed implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ TwsGestureTutorialFragment g;

    public /* synthetic */ ed(TwsGestureTutorialFragment twsGestureTutorialFragment, int i) {
        this.f = i;
        this.g = twsGestureTutorialFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        TwsGestureTutorialFragment twsGestureTutorialFragment = this.g;
        switch (i) {
            case 0:
                String str = TwsGestureTutorialFragment.v0;
                MotoBudsPreferencesManager motoBudsPreferencesManager = twsGestureTutorialFragment.t0;
                if (motoBudsPreferencesManager == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                String address = twsGestureTutorialFragment.u0().B().getAddress();
                address.getClass();
                motoBudsPreferencesManager.r(address);
                twsGestureTutorialFragment.v().X();
                return;
            case 1:
                String str2 = TwsGestureTutorialFragment.v0;
                MotoBudsPreferencesManager motoBudsPreferencesManager2 = twsGestureTutorialFragment.t0;
                if (motoBudsPreferencesManager2 == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                String address2 = twsGestureTutorialFragment.u0().B().getAddress();
                address2.getClass();
                motoBudsPreferencesManager2.r(address2);
                twsGestureTutorialFragment.v().X();
                return;
            default:
                String str3 = TwsGestureTutorialFragment.v0;
                FragmentKt.a(twsGestureTutorialFragment).f(R.id.fragment_buds_details, false);
                FragmentKt.a(twsGestureTutorialFragment).c(R.id.fragment_gesture, null, null);
                return;
        }
    }
}
