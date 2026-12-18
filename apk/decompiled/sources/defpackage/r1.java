package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelLazy;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.model.BudSide;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.viewmodel.GestureControlsViewModel;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r1 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    public /* synthetic */ r1(int i, Object obj, boolean z) {
        this.f = i;
        this.h = obj;
        this.g = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zK;
        int i = this.f;
        Unit unit = Unit.a;
        boolean z = this.g;
        Object obj = this.h;
        switch (i) {
            case 0:
                ((Function1) obj).i(Boolean.valueOf(!z));
                return unit;
            default:
                AudioSharerFragment audioSharerFragment = (AudioSharerFragment) obj;
                int i2 = AudioSharerFragment.x0;
                ((GestureControlsViewModel) audioSharerFragment.s0.getValue()).p = audioSharerFragment.w0().B().getAddress();
                ViewModelLazy viewModelLazy = audioSharerFragment.s0;
                GestureControlsViewModel gestureControlsViewModel = (GestureControlsViewModel) viewModelLazy.getValue();
                BudSide.Companion companion = BudSide.g;
                gestureControlsViewModel.s(2, (String) audioSharerFragment.w0().n1.g, Boolean.valueOf(z));
                GestureControlsViewModel.t((GestureControlsViewModel) viewModelLazy.getValue(), GestureType.BothLongTap.b, true, true, 8);
                String strX = audioSharerFragment.x(R.string.long_tap_title_both);
                Context contextS = audioSharerFragment.s();
                if (contextS != null) {
                    Set set = Utils.a;
                    String address = audioSharerFragment.w0().B().getAddress();
                    address.getClass();
                    zK = Utils.k(contextS, address);
                } else {
                    zK = false;
                }
                Bundle bundle = new Bundle();
                bundle.putString("title", strX);
                bundle.putString("subTitle", null);
                bundle.putString("modelId", String.valueOf(audioSharerFragment.w0().n1.g));
                MotoBudsPreferencesManager motoBudsPreferencesManager = audioSharerFragment.w0().m;
                if (motoBudsPreferencesManager == null) {
                    Intrinsics.f("mMotoBudsPreferencesManager");
                    throw null;
                }
                bundle.putBoolean("isMotoAiSupported", motoBudsPreferencesManager.l());
                bundle.putBoolean("isDeviceCDMAssociated", zK);
                bundle.putString("macAddress", audioSharerFragment.w0().B().getAddress());
                Integer num = (Integer) ((GestureControlsViewModel) viewModelLazy.getValue()).s.d();
                if (num != null) {
                    bundle.putInt("budsUnit", num.intValue());
                }
                Integer num2 = (Integer) ((GestureControlsViewModel) viewModelLazy.getValue()).t.d();
                if (num2 != null) {
                    bundle.putInt("configIndex", num2.intValue());
                }
                int i3 = TransparentActivity.d0;
                audioSharerFragment.l0(TransparentActivity.Companion.a(audioSharerFragment.d0(), "SHEET_TYPE_GESTURE_SETTINGS", bundle));
                return unit;
        }
    }
}
