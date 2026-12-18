package defpackage;

import android.view.View;
import androidx.navigation.fragment.FragmentKt;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.ui.fragment.gesturetutorial.OwsGestureTutorialFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ab implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ OwsGestureTutorialFragment g;

    public /* synthetic */ ab(OwsGestureTutorialFragment owsGestureTutorialFragment, int i) {
        this.f = i;
        this.g = owsGestureTutorialFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        OwsGestureTutorialFragment owsGestureTutorialFragment = this.g;
        switch (i) {
            case 0:
                MotoBudsPreferencesManager motoBudsPreferencesManager = owsGestureTutorialFragment.t0;
                if (motoBudsPreferencesManager == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                String address = owsGestureTutorialFragment.u0().B().getAddress();
                address.getClass();
                motoBudsPreferencesManager.r(address);
                owsGestureTutorialFragment.v().X();
                return;
            case 1:
                MotoBudsPreferencesManager motoBudsPreferencesManager2 = owsGestureTutorialFragment.t0;
                if (motoBudsPreferencesManager2 == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                String address2 = owsGestureTutorialFragment.u0().B().getAddress();
                address2.getClass();
                motoBudsPreferencesManager2.r(address2);
                owsGestureTutorialFragment.v().X();
                return;
            case 2:
                owsGestureTutorialFragment.v().X();
                return;
            default:
                FragmentKt.a(owsGestureTutorialFragment).f(R.id.fragment_buds_details, false);
                FragmentKt.a(owsGestureTutorialFragment).c(R.id.fragment_gesture, null, null);
                return;
        }
    }
}
