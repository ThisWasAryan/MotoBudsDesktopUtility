package defpackage;

import androidx.fragment.app.Fragment;
import com.motorola.motobuds.ui.fragment.GestureSettingsDialog;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n7 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ GestureSettingsDialog g;

    public /* synthetic */ n7(GestureSettingsDialog gestureSettingsDialog, int i) {
        this.f = i;
        this.g = gestureSettingsDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        Unit unit = Unit.a;
        GestureSettingsDialog gestureSettingsDialog = this.g;
        switch (i) {
            case 0:
                Fragment fragment = gestureSettingsDialog.C;
                return fragment != null ? fragment : gestureSettingsDialog;
            case 1:
                ((BudsDetailedInfoViewModel) gestureSettingsDialog.I0.getValue()).a0(false);
                gestureSettingsDialog.x0();
                gestureSettingsDialog.m0();
                return unit;
            default:
                Iterator it = CollectionsKt.H(0, 1).iterator();
                while (it.hasNext()) {
                    gestureSettingsDialog.u0().y(Integer.valueOf(((Number) it.next()).intValue()), 3, 5);
                }
                gestureSettingsDialog.m0();
                return unit;
        }
    }
}
