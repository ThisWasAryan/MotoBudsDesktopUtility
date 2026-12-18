package defpackage;

import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.ui.fragment.GestureSettingsDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o7 implements Function1 {
    public final /* synthetic */ Ref.BooleanRef f;
    public final /* synthetic */ GestureSettingsDialog g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean i;

    public /* synthetic */ o7(Ref.BooleanRef booleanRef, GestureSettingsDialog gestureSettingsDialog, boolean z, boolean z2) {
        this.f = booleanRef;
        this.g = gestureSettingsDialog;
        this.h = z;
        this.i = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        Integer num = (Integer) obj;
        Ref.BooleanRef booleanRef = this.f;
        if (!booleanRef.f && num != null) {
            GestureSettingsDialog gestureSettingsDialog = this.g;
            BudsFeatureManager budsFeatureManager = gestureSettingsDialog.J0;
            if (budsFeatureManager == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            boolean zI = budsFeatureManager.i(gestureSettingsDialog.E0);
            BudsFeatureManager budsFeatureManager2 = gestureSettingsDialog.J0;
            if (budsFeatureManager2 == null) {
                Intrinsics.f("budsFeatureManager");
                throw null;
            }
            String str = gestureSettingsDialog.E0;
            str.getClass();
            boolean zF = budsFeatureManager2.f(str, BudsFeature.AUDIO_SHARING, null);
            gestureSettingsDialog.u0().A(num, gestureSettingsDialog.E0, this.h, this.i, gestureSettingsDialog.F0, zI, zF);
            booleanRef.f = true;
        }
        return Unit.a;
    }
}
