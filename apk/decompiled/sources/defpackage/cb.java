package defpackage;

import androidx.databinding.ViewDataBinding;
import com.motorola.motobuds.databinding.FragmentPairDevicePageBinding;
import com.motorola.motobuds.ui.fragment.PairDevicePageFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cb implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ PairDevicePageFragment g;

    public /* synthetic */ cb(PairDevicePageFragment pairDevicePageFragment, int i) {
        this.f = i;
        this.g = pairDevicePageFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        PairDevicePageFragment pairDevicePageFragment = this.g;
        switch (i) {
            case 0:
                String str = PairDevicePageFragment.z0;
                pairDevicePageFragment.v0();
                break;
            case 1:
                String str2 = PairDevicePageFragment.z0;
                pairDevicePageFragment.v0();
                break;
            case 2:
                String str3 = PairDevicePageFragment.z0;
                PairDevicePageFragment.PAGE page = PairDevicePageFragment.PAGE.f;
                pairDevicePageFragment.s0 = 1;
                ViewDataBinding viewDataBinding = pairDevicePageFragment.l0;
                viewDataBinding.getClass();
                ((FragmentPairDevicePageBinding) viewDataBinding).z.setCurrentItem(1);
                break;
            default:
                String str4 = PairDevicePageFragment.z0;
                ViewDataBinding viewDataBinding2 = pairDevicePageFragment.l0;
                viewDataBinding2.getClass();
                ((FragmentPairDevicePageBinding) viewDataBinding2).z.d(pairDevicePageFragment.s0, false);
                break;
        }
    }
}
