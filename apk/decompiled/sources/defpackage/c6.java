package defpackage;

import android.view.View;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.ui.fragment.FindMyBudsFragment;
import com.motorola.motobuds.viewmodel.BudsActivityViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c6 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ FindMyBudsFragment g;

    public /* synthetic */ c6(FindMyBudsFragment findMyBudsFragment, int i) {
        this.f = i;
        this.g = findMyBudsFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        InEarStatusConfig inEarStatusConfigW = null;
        boolean z = false;
        FindMyBudsFragment findMyBudsFragment = this.g;
        switch (i) {
            case 0:
                Integer num = (Integer) findMyBudsFragment.v0().G.d();
                boolean z2 = num != null && num.intValue() >= 0;
                InEarStatusConfig inEarStatusConfig = (InEarStatusConfig) CollectionsKt.y(findMyBudsFragment.v0().j0.a());
                if (inEarStatusConfig == null) {
                    BudsDetailedInfoViewModel budsDetailedInfoViewModelV0 = findMyBudsFragment.v0();
                    if (budsDetailedInfoViewModelV0.m1 != null) {
                        String address = budsDetailedInfoViewModelV0.B().getAddress();
                        DeviceClientImpl deviceClientImplE = budsDetailedInfoViewModelV0.E();
                        address.getClass();
                        inEarStatusConfigW = deviceClientImplE.w(address);
                    }
                    inEarStatusConfig = inEarStatusConfigW;
                }
                if (inEarStatusConfig != null && inEarStatusConfig.b == 1) {
                    z = true;
                }
                if (z2) {
                    if (!z) {
                        findMyBudsFragment.u0().o(1);
                    } else {
                        findMyBudsFragment.s0(BudsActivityViewModel.DialogType.o);
                    }
                }
                break;
            case 1:
                Integer num2 = (Integer) findMyBudsFragment.v0().H.d();
                boolean z3 = num2 != null && num2.intValue() >= 0;
                InEarStatusConfig inEarStatusConfig2 = (InEarStatusConfig) CollectionsKt.y(findMyBudsFragment.v0().j0.a());
                if (inEarStatusConfig2 == null) {
                    BudsDetailedInfoViewModel budsDetailedInfoViewModelV1 = findMyBudsFragment.v0();
                    if (budsDetailedInfoViewModelV1.m1 != null) {
                        String address2 = budsDetailedInfoViewModelV1.B().getAddress();
                        DeviceClientImpl deviceClientImplE2 = budsDetailedInfoViewModelV1.E();
                        address2.getClass();
                        inEarStatusConfigW = deviceClientImplE2.w(address2);
                    }
                    inEarStatusConfig2 = inEarStatusConfigW;
                }
                boolean z4 = inEarStatusConfig2 != null && inEarStatusConfig2.c == 1;
                if (z3) {
                    if (!z4) {
                        findMyBudsFragment.u0().o(2);
                    } else {
                        findMyBudsFragment.s0(BudsActivityViewModel.DialogType.o);
                    }
                }
                break;
            default:
                findMyBudsFragment.n0();
                break;
        }
    }
}
